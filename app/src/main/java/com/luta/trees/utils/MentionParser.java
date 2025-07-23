package com.luta.trees.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.ArrayList;
import java.util.List;

public class MentionParser {

    public static class Mention {
        public String attributeName;  // "userId" or "username"
        public String attributeValue; // value of attribute
        public String innerText;      // text inside <u>...</u>
        public String afterText;      // text after </u> until next <u> or end

        public Mention(String attrName, String attrValue, String innerText, String afterText) {
            this.attributeName = attrName;
            this.attributeValue = attrValue;
            this.innerText = innerText;
            this.afterText = afterText;
        }

        @Override
        public String toString() {
            return "Mention{" +
                    "attributeName='" + attributeName + '\'' +
                    ", attributeValue='" + attributeValue + '\'' +
                    ", innerText='" + innerText + '\'' +
                    ", afterText='" + afterText + '\'' +
                    '}';
        }
    }

    public static List<Mention> parseMentions(String input) {
        List<Mention> mentions = new ArrayList<>();

        // Regex to match <u userId="..." or username="...">inner text</u>
        Pattern pattern = Pattern.compile("<u\\s+(userId|username)=\"([^\"]+)\">([^<]+)</u>");
        Matcher matcher = pattern.matcher(input);

        // Track end of last match to find afterText
        int lastEnd = 0;

        List<int[]> positions = new ArrayList<>();  // to store start/end of each match

        // First collect all matches with positions
        while (matcher.find()) {
            positions.add(new int[]{matcher.start(), matcher.end()});
        }

        for (int i = 0; i < positions.size(); i++) {
            matcher.region(positions.get(i)[0], positions.get(i)[1]);
            if (matcher.lookingAt()) {
                String attrName = matcher.group(1);
                String attrValue = matcher.group(2);
                String innerText = matcher.group(3);

                // Calculate afterText: from end of current match to start of next match or end of input
                int afterStart = positions.get(i)[1];
                int afterEnd = (i + 1 < positions.size()) ? positions.get(i + 1)[0] : input.length();

                String afterText = input.substring(afterStart, afterEnd).trim();

                mentions.add(new Mention(attrName, attrValue, innerText, afterText));
            }
        }

        return mentions;
    }

}
