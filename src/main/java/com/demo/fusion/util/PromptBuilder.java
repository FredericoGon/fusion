package com.demo.fusion.util;

public class PromptBuilder {

    private final StringBuilder builder = new StringBuilder();

    public PromptBuilder withBase(String base) {
        builder.append(base).append(" ");
        return this;
    }

    public PromptBuilder addDescription(String desc) {
        builder.append(desc).append(" ");
        return this;
    }

    public PromptBuilder addStyle(String style) {
        builder.append(style).append(" ");
        return this;
    }

    public String build() {
        return builder.toString().trim();
    }
}
