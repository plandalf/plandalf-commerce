package com.plandalf.xwiki;

import java.util.List;
import javax.inject.Inject;
import javax.inject.Provider;
import com.xpn.xwiki.XWikiContext;
import com.xpn.xwiki.objects.BaseObject;
import org.xwiki.rendering.block.Block;
import org.xwiki.rendering.block.MacroBlock;
import org.xwiki.rendering.block.RawBlock;
import org.xwiki.rendering.block.VerbatimBlock;
import org.xwiki.rendering.macro.AbstractMacro;
import org.xwiki.rendering.syntax.Syntax;
import org.xwiki.rendering.transformation.MacroTransformationContext;
import org.xwiki.security.authorization.AuthorizationManager;

abstract class Element<P> extends AbstractMacro<P>
{
    @Inject
    private Provider<XWikiContext> contexts;

    @Inject
    private AuthorizationManager rights;

    private final String kind;

    Element(String kind, String label, String description, Class<P> parameters)
    {
        super(label, description, parameters);
        this.kind = kind;
        setDefaultCategories(java.util.Set.of("Plandalf"));
    }

    @Override
    public boolean supportsInlineMode()
    {
        return true;
    }

    @Override
    public List<Block> execute(P parameters, String content, MacroTransformationContext context)
    {
        MacroBlock block = context.getCurrentMacroBlock();
        if (context.getTransformationContext().isRestricted()) {
            StringBuilder literal = new StringBuilder("{{").append(kind);
            block.getParameters().forEach((key, value) ->
                literal.append(' ').append(key).append("=\"").append(value).append('"'));
            return List.of(new VerbatimBlock(literal.append("/}}").toString(), context.isInline()));
        }
        XWikiContext ctx = contexts.get();
        if (!"view".equals(ctx.getAction()) || ctx.getDoc() == null || ctx.getDoc().isNew()) {
            return List.of();
        }
        // Only a macro present in the saved page is eligible, never a request parameter or search excerpt.
        if (ctx.getDoc().getXDOM().getBlocks(candidate -> candidate instanceof MacroBlock source
            && kind.equals(source.getId()) && block.getParameters().equals(source.getParameters()),
            Block.Axes.DESCENDANT).isEmpty()) {
            return List.of();
        }
        BaseObject shop = Shop.settings(ctx, rights);
        if (shop == null) {
            return List.of();
        }
        String host = Markup.host(shop.getStringValue("host"));
        String html = Markup.render(kind, block.getParameters(), shop.getStringValue("mode"));
        if (host.isEmpty() || html.isEmpty()) {
            return List.of();
        }
        return List.of(new RawBlock(html + Shop.script(ctx, host), Syntax.HTML_5_0));
    }
}
