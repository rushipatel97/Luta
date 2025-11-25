package com.luta.trees.utils;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatViewInflater;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.CompoundButtonCompat;
import androidx.core.widget.ImageViewCompat;

import com.luta.trees.R;

import java.lang.reflect.Field;

public class DynamicColorFactory implements LayoutInflater.Factory2 {

    private final LayoutInflater.Factory2 mOriginalFactory;
    private final int mmTextnBackgroundColor;
    private final AppCompatViewInflater mInflater;

    public DynamicColorFactory(LayoutInflater.Factory2 originalFactory, int textColor) {
        this.mOriginalFactory = originalFactory;
        this.mmTextnBackgroundColor = textColor;
        this.mInflater = new AppCompatViewInflater();
    }

    @Override
    public View onCreateView(View parent, @NonNull String name, @NonNull Context context, @NonNull AttributeSet attrs) {
        View view = null;

        /*Try the original factory first*/
        if (mOriginalFactory != null) {
            view = mOriginalFactory.onCreateView(parent, name, context, attrs);
        }

        /*If original didn't handle it, create using AppCompat inflater*/
        if (view == null) {
            try {
                view = mInflater.createView(parent, name, context, attrs, false, true, true, false);
            } catch (Exception ignored) {
            }
        }

        /*Apply your dynamic colors*/
        if (view != null) {
            applyDynamicColors(view);
        }

        return view;
    }

    @Override
    public View onCreateView(@NonNull String name, @NonNull Context context, @NonNull AttributeSet attrs) {
        return onCreateView(null, name, context, attrs);
    }

    private void applyDynamicColors(View view) {
        int defaultBlack = Color.parseColor("#FF000000");
        int appColor = ContextCompat.getColor(view.getContext(), R.color.appColor);

        //  TEXTVIEW (and subclasses like EditText, Button, etc.)
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            int currentTextColor = textView.getCurrentTextColor();

            //  Update text color only if matches appColor
            if (currentTextColor == appColor) {
                textView.setTextColor(mmTextnBackgroundColor);
            }

            //  If background color == appColor → update background tint
            Drawable bg = textView.getBackground();
            if (bg instanceof ColorDrawable) {
                int bgColor = ((ColorDrawable) bg).getColor();
                if (bgColor == appColor) {
                    ((ColorDrawable) bg).setColor(mmTextnBackgroundColor);
                }
            } else if (ViewCompat.getBackgroundTintList(textView) != null &&
                    ViewCompat.getBackgroundTintList(textView).getDefaultColor() == appColor) {
                ViewCompat.setBackgroundTintList(textView, ColorStateList.valueOf(mmTextnBackgroundColor));
            }

            // 🟡 If both background & text color == mmTextnBackgroundColor → reset to default
            if (currentTextColor == mmTextnBackgroundColor) {
                Drawable bg2 = textView.getBackground();
                if (bg2 instanceof ColorDrawable) {
                    int bgColor = ((ColorDrawable) bg2).getColor();
                    if (bgColor == mmTextnBackgroundColor) {
                        textView.setTextColor(defaultBlack);
                    }
                }
            }
        }

        //  EDITTEXT special case (inherits TextView)
        if (view instanceof EditText) {
            EditText editText = (EditText) view;
            Drawable background = editText.getBackground();

            // If edittext_background (GradientDrawable)
            if (background instanceof GradientDrawable) {
                GradientDrawable gd = (GradientDrawable) background.mutate();
                try {
                    Field strokeColorField = GradientDrawable.class.getDeclaredField("mStrokeColor");
                    strokeColorField.setAccessible(true);
                    Object strokeColorObj = strokeColorField.get(gd);

                    if (strokeColorObj != null && strokeColorObj.toString().contains(String.valueOf(appColor))) {
                        gd.setStroke(2, mmTextnBackgroundColor);
                    }
                } catch (Exception ignored) {
                }
            }

            // Cursor color
            try {
                Field fCursorDrawableRes = TextView.class.getDeclaredField("mCursorDrawableRes");
                fCursorDrawableRes.setAccessible(true);
                int cursorDrawableRes = fCursorDrawableRes.getInt(editText);

                Field fEditor = TextView.class.getDeclaredField("mEditor");
                fEditor.setAccessible(true);
                Object editor = fEditor.get(editText);

                Field fCursorDrawable = editor.getClass().getDeclaredField("mCursorDrawable");
                fCursorDrawable.setAccessible(true);

                Drawable[] drawables = new Drawable[2];
                Drawable cursorDrawable = editText.getContext().getDrawable(cursorDrawableRes).mutate();
                cursorDrawable.setTint(mmTextnBackgroundColor);
                drawables[0] = cursorDrawable;
                drawables[1] = cursorDrawable;
                fCursorDrawable.set(editor, drawables);
            } catch (Exception ignored) {
            }
        }

        //  BUTTON
        if (view instanceof AppCompatButton) {
            AppCompatButton button = (AppCompatButton) view;
            int currentTextColor = button.getCurrentTextColor();
            if (currentTextColor == appColor) {
                button.setTextColor(mmTextnBackgroundColor);
            }

            Drawable bg = button.getBackground();
            if (bg instanceof ColorDrawable && ((ColorDrawable) bg).getColor() == appColor) {
                DrawableCompat.setTint(bg.mutate(), mmTextnBackgroundColor);
            } else if (ViewCompat.getBackgroundTintList(button) != null &&
                    ViewCompat.getBackgroundTintList(button).getDefaultColor() == appColor) {
                ViewCompat.setBackgroundTintList(button, ColorStateList.valueOf(mmTextnBackgroundColor));
            }
        }

        //  RADIOBUTTON
        if (view instanceof RadioButton) {
            RadioButton rb = (RadioButton) view;
            if (rb.getCurrentTextColor() == appColor) rb.setTextColor(mmTextnBackgroundColor);

            ColorStateList colorStateList = new ColorStateList(
                    new int[][]{
                            new int[]{-android.R.attr.state_enabled},
                            new int[]{-android.R.attr.state_checked},
                            new int[]{android.R.attr.state_checked}
                    },
                    new int[]{
                            Color.GRAY,       // disabled
                            Color.DKGRAY,     // unchecked
                            mmTextnBackgroundColor  // checked
                    }
            );
            CompoundButtonCompat.setButtonTintList(rb, colorStateList);
        }

        //  IMAGEVIEW
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            ColorStateList tintList = ImageViewCompat.getImageTintList(imageView);

            if (tintList != null && tintList.getDefaultColor() == appColor) {
                ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(mmTextnBackgroundColor));
            }
        }

        //  CARDVIEW
        if (view instanceof androidx.cardview.widget.CardView) {
            androidx.cardview.widget.CardView cardView = (androidx.cardview.widget.CardView) view;
            try {
                ColorStateList cardTint = cardView.getCardBackgroundColor();
                if (cardTint != null && cardTint.getDefaultColor() == appColor) {
                    cardView.setCardBackgroundColor(mmTextnBackgroundColor);
                }
            } catch (Exception ignored) {
            }
        }
        // CHECKBOX
        if (view instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) view;

            //  Update text color if matches appColor
            if (checkBox.getCurrentTextColor() == appColor) {
                checkBox.setTextColor(mmTextnBackgroundColor);
            }

            //  Update button tint if matches appColor
            try {
                ColorStateList currentTint = CompoundButtonCompat.getButtonTintList(checkBox);
                if (currentTint != null && currentTint.getDefaultColor() == appColor) {
                    ColorStateList colorStateList = new ColorStateList(
                            new int[][]{
                                    new int[]{-android.R.attr.state_enabled}, // disabled
                                    new int[]{-android.R.attr.state_checked}, // unchecked
                                    new int[]{android.R.attr.state_checked}   // checked
                            },
                            new int[]{
                                    Color.GRAY,        // disabled
                                    Color.DKGRAY,      // unchecked
                                    mmTextnBackgroundColor   // checked → dynamic color
                            }
                    );
                    CompoundButtonCompat.setButtonTintList(checkBox, colorStateList);
                }
            } catch (Exception ignored) {
            }
        }

        //  GENERIC LAYOUT BACKGROUND (only if color/tint == appColor)
        if (view.getBackground() != null) {
            Drawable bg = view.getBackground().mutate();
            if (bg instanceof ColorDrawable) {
                int bgColor = ((ColorDrawable) bg).getColor();
                if (bgColor == appColor) {
                    ((ColorDrawable) bg).setColor(mmTextnBackgroundColor);
                }
            } else if (ViewCompat.getBackgroundTintList(view) != null &&
                    ViewCompat.getBackgroundTintList(view).getDefaultColor() == appColor) {
                ViewCompat.setBackgroundTintList(view, ColorStateList.valueOf(mmTextnBackgroundColor));
            }
        }
    }

    private void applyDynamicColors2(View view) {
        int defaultBlack = Color.parseColor("#FF000000");
        int appColor = ContextCompat.getColor(view.getContext(), R.color.appColor);

        // TextView
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            int currentTextColor = textView.getCurrentTextColor();

            if (currentTextColor == appColor) {
                textView.setTextColor(mmTextnBackgroundColor);
            }

            if (textView.getBackground() instanceof ColorDrawable) {
                int bgColor = ((ColorDrawable) textView.getBackground()).getColor();

                if (bgColor == appColor) {
                    textView.setTextColor(mmTextnBackgroundColor);
                } else if (bgColor == mmTextnBackgroundColor) {
                    textView.setTextColor(defaultBlack);
                }
            }
        }
        // EditText
        if (view instanceof EditText) {
            EditText editText = (EditText) view;

            //  Get the background drawable
            Drawable background = editText.getBackground();

            if (background instanceof ColorDrawable) {
                //  Direct background color check
                int bgColor = ((ColorDrawable) background).getColor();

                if (bgColor == appColor) {
                    //Background matches appColor → update to mmTextnBackgroundColor
                    try {
                        Drawable bgMutate = background.mutate();
                        androidx.core.graphics.drawable.DrawableCompat.setTint(bgMutate, mmTextnBackgroundColor);
                    } catch (Exception ignored) {
                    }
                }
            } else if (background instanceof GradientDrawable) {
                //  Shape drawable (like edittext_background.xml)
                GradientDrawable gd = (GradientDrawable) background.mutate();

                // Extract the stroke color using reflection (since it's private)
                try {
                    java.lang.reflect.Field strokeColorField = GradientDrawable.class.getDeclaredField("mStrokeColor");
                    strokeColorField.setAccessible(true);
                    Object strokeColorObj = strokeColorField.get(gd);

                    if (strokeColorObj != null && strokeColorObj.toString().contains(String.valueOf(appColor))) {
                        // Stroke color matches appColor → change to mmTextnBackgroundColor
                        gd.setStroke(2, mmTextnBackgroundColor);
                    }
                } catch (Exception ignored) {
                }
            }

            // Text color: only update if text was appColor
            int currentTextColor = editText.getCurrentTextColor();
            if (currentTextColor == appColor) {
                editText.setTextColor(mmTextnBackgroundColor);
            }

            // If background is mmTextnBackgroundColor, set text color to black
            if (background instanceof ColorDrawable) {
                int bgColor = ((ColorDrawable) background).getColor();
                if (bgColor == mmTextnBackgroundColor) {
                    editText.setTextColor(defaultBlack);
                }
            }

            //  Cursor color: change only if original matches appColor
            try {
                java.lang.reflect.Field fCursorDrawableRes = TextView.class.getDeclaredField("mCursorDrawableRes");
                fCursorDrawableRes.setAccessible(true);
                int cursorDrawableRes = fCursorDrawableRes.getInt(editText);

                java.lang.reflect.Field fEditor = TextView.class.getDeclaredField("mEditor");
                fEditor.setAccessible(true);
                Object editor = fEditor.get(editText);

                java.lang.reflect.Field fCursorDrawable = editor.getClass().getDeclaredField("mCursorDrawable");
                fCursorDrawable.setAccessible(true);

                Drawable[] drawables = new Drawable[2];
                Drawable cursorDrawable = editText.getContext().getDrawable(cursorDrawableRes).mutate();
                cursorDrawable.setTint(mmTextnBackgroundColor);
                drawables[0] = cursorDrawable;
                drawables[1] = cursorDrawable;

                fCursorDrawable.set(editor, drawables);
            } catch (Exception ignored) {
            }
        }
        //  Button
        if (view instanceof AppCompatButton) {
            AppCompatButton button = (AppCompatButton) view;

            // Update text color
            if (button.getCurrentTextColor() == appColor) {
                button.setTextColor(mmTextnBackgroundColor);
            }

            // Update background (handles XML drawables)
            Drawable background = button.getBackground();
            if (background != null) {
                background = background.mutate();

                // Try to tint state list or shape drawable properly
                try {
                    DrawableCompat.setTintList(background, ColorStateList.valueOf(mmTextnBackgroundColor));
                } catch (Exception e) {
                    // fallback if DrawableCompat fails
                    ViewCompat.setBackgroundTintList(button, ColorStateList.valueOf(mmTextnBackgroundColor));
                }

                // Ensure it applies
                button.invalidate();
            }
        }
        //  RadioButton tint + text color handling
        if (view instanceof RadioButton) {
            RadioButton radioButton = (RadioButton) view;

            //Update text color if needed
            if (radioButton.getCurrentTextColor() == appColor) {
                radioButton.setTextColor(mmTextnBackgroundColor);
            }

            // Update the circle (button) tint
            try {
                ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{-android.R.attr.state_enabled}, // disabled
                        new int[]{-android.R.attr.state_checked}, // unchecked
                        new int[]{android.R.attr.state_checked}   // checked
                }, new int[]{Color.GRAY,        // disabled
                        Color.DKGRAY,      // unchecked
                        mmTextnBackgroundColor   // checked → your dynamic color
                });

                CompoundButtonCompat.setButtonTintList(radioButton, colorStateList);
            } catch (Exception ignored) {
            }
        }
        //ImageView
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            ColorStateList tintList = ImageViewCompat.getImageTintList(imageView);
            if (tintList != null && tintList.getDefaultColor() == appColor) {
                ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(mmTextnBackgroundColor));
            }
        }
        // CardView
        if (view instanceof androidx.cardview.widget.CardView) {
            androidx.cardview.widget.CardView cardView = (androidx.cardview.widget.CardView) view;
            int cardBg = ((ColorDrawable) cardView.getBackground()).getColor();

            if (cardBg == appColor) {
                cardView.setCardBackgroundColor(mmTextnBackgroundColor);
            } else {
                // or always set if you want dynamic theme everywhere
                cardView.setCardBackgroundColor(mmTextnBackgroundColor);
            }
        }

        // Generic layout background (RelativeLayout, LinearLayout, etc.)
        /*    if (view.getBackground() != null) {
            Drawable bg = view.getBackground().mutate();

            if (bg instanceof ColorDrawable) {
                ColorDrawable colorDrawable = (ColorDrawable) bg;
                int bgColor = colorDrawable.getColor();
                if (bgColor == appColor) {
                    colorDrawable.setColor(mmTextnBackgroundColor);
                }
            } else {
                try {
                    DrawableCompat.setTint(bg, mmTextnBackgroundColor);
                } catch (Exception ignored) {
                }
            }

            try {
                ViewCompat.setBackgroundTintList(view, ColorStateList.valueOf(mmTextnBackgroundColor));
            } catch (Exception ignored) {
            }
        }*/
        if (view.getBackground() != null) {
            try {
                Drawable bg = view.getBackground().mutate();
                androidx.core.graphics.drawable.DrawableCompat.setTint(bg, mmTextnBackgroundColor);
            } catch (Exception ignored) {
            }
        }
    }

    private void applyDynamicColors1(View view) {
        int defaultBlack = Color.parseColor("#FF000000");
        int appColor = ContextCompat.getColor(view.getContext(), R.color.appColor);
        /*Can also do in this manner*/
        //TextView & EditText logic
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            int currentTextColor = textView.getCurrentTextColor();

            // 1️⃣ If text color matches appColor → mmTextnBackgroundColor
            if (currentTextColor == appColor) {
                textView.setTextColor(mmTextnBackgroundColor);
            }/*else if (currentTextColor == defaultBlack) {
                textView.setTextColor(mmTextnBackgroundColor);
            }*/

            // 2️⃣ Check background color
            if (textView.getBackground() instanceof ColorDrawable) {
                int bgColor = ((ColorDrawable) textView.getBackground()).getColor();

                if (bgColor == appColor) {
                    textView.setTextColor(mmTextnBackgroundColor);
                } else if (bgColor == mmTextnBackgroundColor) {
                    textView.setTextColor(defaultBlack);
                }
            }
        }

        //  Button logic
        if (view instanceof Button) {
            Button button = (Button) view;
            int currentTextColor = button.getCurrentTextColor();

            if (currentTextColor == appColor) {
                button.setTextColor(mmTextnBackgroundColor);
            }

            if (button.getBackground() instanceof ColorDrawable) {
                int bgColor = ((ColorDrawable) button.getBackground()).getColor();

                if (bgColor == appColor) {
                    button.setTextColor(mmTextnBackgroundColor);
                } else if (bgColor == mmTextnBackgroundColor) {
                    button.setTextColor(defaultBlack);
                }
            }

            // Optional: tint background
            try {
                ViewCompat.setBackgroundTintList(button, ColorStateList.valueOf(mmTextnBackgroundColor));
            } catch (Exception ignored) {
            }
        }

        // EditText logic (redundant as EditText extends TextView, but kept for clarity)
        if (view instanceof EditText) {
            EditText editText = (EditText) view;
            int currentTextColor = editText.getCurrentTextColor();

            // Text color logic
            if (currentTextColor == appColor) {
                editText.setTextColor(mmTextnBackgroundColor);
            }

            // Background color logic
            if (editText.getBackground() instanceof android.graphics.drawable.ColorDrawable) {
                int bgColor = ((android.graphics.drawable.ColorDrawable) editText.getBackground()).getColor();

                if (bgColor == appColor) {
                    editText.setTextColor(mmTextnBackgroundColor);
                } else if (bgColor == mmTextnBackgroundColor) {
                    editText.setTextColor(Color.parseColor("#FF000000"));
                }
            }

            // Cursor color change
            try {
                java.lang.reflect.Field fCursorDrawableRes = TextView.class.getDeclaredField("mCursorDrawableRes");
                fCursorDrawableRes.setAccessible(true);
                int cursorDrawableRes = fCursorDrawableRes.getInt(editText);

                java.lang.reflect.Field fEditor = TextView.class.getDeclaredField("mEditor");
                fEditor.setAccessible(true);
                Object editor = fEditor.get(editText);

                java.lang.reflect.Field fCursorDrawable = editor.getClass().getDeclaredField("mCursorDrawable");
                fCursorDrawable.setAccessible(true);

                Drawable[] drawables = new Drawable[2];
                Drawable cursorDrawable = editText.getContext().getDrawable(cursorDrawableRes).mutate();
                cursorDrawable.setTint(mmTextnBackgroundColor); // Set to mmTextnBackgroundColor
                drawables[0] = cursorDrawable;
                drawables[1] = cursorDrawable;

                fCursorDrawable.set(editor, drawables);
            } catch (Exception ignored) {
            }
        }


        //  ImageView tint
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            ColorStateList tintList = androidx.core.widget.ImageViewCompat.getImageTintList(imageView);

            if (tintList != null && tintList.getDefaultColor() == appColor) {
                androidx.core.widget.ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(mmTextnBackgroundColor));
            }
        }
        if (view.getBackground() != null) {
            Drawable bg = view.getBackground().mutate();

            if (bg instanceof ColorDrawable) {
                // Plain color background
                ColorDrawable colorDrawable = (ColorDrawable) bg;
                int bgColor = colorDrawable.getColor();

                if (bgColor == appColor) {
                    colorDrawable.setColor(mmTextnBackgroundColor); // directly change color
                }
            } else {
                // Shape/vector drawable
                try {
                    androidx.core.graphics.drawable.DrawableCompat.setTint(bg, mmTextnBackgroundColor);
                } catch (Exception ignored) {
                }
            }

            // Fallback: apply tint via ViewCompat (works for most views)
            try {
                ViewCompat.setBackgroundTintList(view, ColorStateList.valueOf(mmTextnBackgroundColor));
            } catch (Exception ignored) {
            }
        }

    }
}