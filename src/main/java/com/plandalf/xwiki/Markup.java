package com.plandalf.xwiki;

import java.net.URI;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

final class Markup
{
    private Markup()
    {
    }

    static String host(String value)
    {
        String name = value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
        return name.length() <= 253 && name.matches("([a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?\\.)+plandalf\\.dev")
            ? name : "";
    }

    private static String escape(String text)
    {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
            .replace("\"", "&quot;").replace("'", "&#39;");
    }

    private static String slug(String value, boolean link)
    {
        String s = value.replace("&nbsp;", " ").replace('\u00a0', ' ').strip();
        if (link && s.matches("(?i)https?://.*")) {
            try {
                URI uri = URI.create(s);
                if (uri.getHost() == null || uri.getUserInfo() != null) {
                    return "";
                }
                String path = uri.getRawPath().replaceFirst("/+$", "");
                s = path.substring(path.lastIndexOf('/') + 1);
            } catch (IllegalArgumentException ex) {
                return "";
            }
        }
        return s.matches("[a-zA-Z0-9_-]+") ? s : "";
    }

    static String render(String kind, Map<String, String> p, String defaultMode)
    {
        boolean timer = kind.equals("plandalfTimer");
        String id = slug(p.getOrDefault(timer ? "timer" : "link", ""), !timer);
        String deadline = slug(p.getOrDefault("timer", ""), false);
        if (id.isEmpty() || (!p.getOrDefault("timer", "").isBlank() && deadline.isEmpty())) {
            return "";
        }
        if (timer) {
            String frame = p.getOrDefault("frame", "inline");
            return Set.of("inline", "bar", "banner").contains(frame)
                ? "<div data-plandalf-promo=\"" + id + "\" data-plandalf-frame=\"" + frame + "\"></div>" : "";
        }
        String mode = p.getOrDefault("mode", defaultMode);
        if (!Set.of("live", "test").contains(mode)) {
            return "";
        }
        String data = id + "\" data-plandalf-mode=\"" + mode + "\"";
        if (kind.equals("plandalfInline")) {
            return "<div data-plandalf-mount=\"" + data + " style=\"margin:1em 0;isolation:isolate;width:100%\"></div>";
        }
        String frame = p.getOrDefault("frame", "modal");
        String size = p.getOrDefault("size", "standard");
        String align = p.getOrDefault("align", "left");
        String css = p.getOrDefault("className", "btn btn-primary").strip();
        if (!Set.of("modal", "slideout", "bottom", "fullscreen").contains(frame)
            || !Set.of("standard", "compact", "wide", "fullscreen").contains(size)
            || !Set.of("left", "center", "right").contains(align)) {
            return "";
        }
        return "<div style=\"margin:1em 0;text-align:" + align + "\"><button type=\"button\""
            + (css.isEmpty() ? "" : " class=\"" + escape(css) + "\"")
            + " style=\"float:none;width:auto\" data-plandalf-present=\"" + data
            + " data-plandalf-frame=\"" + frame + "\" data-plandalf-size=\"" + size + "\""
            + (deadline.isEmpty() ? "" : " data-plandalf-apply-promo=\"" + deadline + "\"")
            + ">" + escape(p.getOrDefault("label", "Buy now")) + "</button></div>";
    }
}
