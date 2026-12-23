package com.plandalf.xwiki;

import java.util.Map;
import org.xwiki.rendering.block.MacroBlock;
import org.xwiki.rendering.block.VerbatimBlock;
import org.xwiki.rendering.transformation.MacroTransformationContext;
import org.xwiki.rendering.transformation.TransformationContext;

public class Test
{
    public static void main(String[] args)
    {
        for (String host : new String[] {"plandalf.dev", "x.plandalf.dev:80", "a.plandalf.dev.bad", "-a.plandalf.dev"}) {
            assert Markup.host(host).isEmpty();
        }
        assert Markup.host("A.plandalf.dev").equals("a.plandalf.dev");
        for (String link : new String[] {"", "https://shop/", "a b", "<b>", "https://x:y@shop/abc"}) {
            assert Markup.render("plandalfBuy", Map.of("link", link), "live").isEmpty();
        }
        String button = Markup.render("plandalfBuy", Map.of("link", "&nbsp;\nhttps://shop/c/course/?x=t ",
            "label", "<img>", "className", "\"", "timer", "spring"), "test");
        for (String part : new String[] {"&lt;img&gt;", "&quot;", "present=\"course\"", "mode=\"test\"", "spring"}) {
            assert button.contains(part);
        }
        assert Markup.render("plandalfTimer", Map.of("timer", "a\""), "live").isEmpty();
        assert Markup.render("plandalfInline", Map.of("link", "a", "mode", "test"), "live").contains("isolation");
        assert !Markup.render("plandalfTimer", Map.of("timer", "a", "frame", "bar"), "live").contains("margin");
        TransformationContext restricted = new TransformationContext();
        restricted.setRestricted(true);
        MacroTransformationContext ctx = new MacroTransformationContext(restricted);
        ctx.setCurrentMacroBlock(new MacroBlock("plandalfBuy", Map.of("link", "comment"), false));
        assert new Buy().execute(new Buy.Options(), "", ctx).getFirst() instanceof VerbatimBlock;
        System.out.println("Markup and restricted macro checks passed");
    }
}
