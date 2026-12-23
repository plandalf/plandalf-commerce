package com.plandalf.xwiki;

import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import java.util.Map;
import com.xpn.xwiki.XWikiContext;
import com.xpn.xwiki.XWikiException;
import com.xpn.xwiki.doc.XWikiDocument;
import com.xpn.xwiki.objects.BaseObject;
import org.xwiki.component.annotation.Component;
import org.xwiki.model.reference.DocumentReference;
import org.xwiki.rendering.block.Block;
import org.xwiki.rendering.block.RawBlock;
import org.xwiki.rendering.syntax.Syntax;
import org.xwiki.security.authorization.AuthorizationManager;
import org.xwiki.security.authorization.Right;
import org.xwiki.uiextension.UIExtension;

@Component
@Named("plandalf")
@Singleton
public class Shop implements UIExtension
{
    @Inject
    private Provider<XWikiContext> contexts;

    @Inject
    private AuthorizationManager rights;

    static BaseObject settings(XWikiContext ctx, AuthorizationManager auth)
    {
        try {
            DocumentReference ref = new DocumentReference(ctx.getWikiId(), "XWiki", "PlandalfSettings");
            XWikiDocument doc = ctx.getWiki().getDocument(ref, ctx);
            if (!doc.isNew() && auth.hasAccess(Right.ADMIN, doc.getAuthorReference(), ctx.getWikiReference())) {
                return doc.getXObject(ref);
            }
        } catch (XWikiException ex) {
            return null;
        }
        return null;
    }

    static String script(XWikiContext ctx, String host)
    {
        if (host.isEmpty() || ctx.getRequest() == null || ctx.getRequest().getAttribute("plandalf.sdk") != null) {
            return "";
        }
        ctx.getRequest().setAttribute("plandalf.sdk", true);
        return """
            <script>
            (function(){
              function guard(e){
                if(e.composedPath().some(n=>n.id==='plandalf-checkout-frame'||n.hasAttribute?.('data-plandalf-mount')))
                  e.stopPropagation();
              }
              function start(){
                for(const name of ['keydown','keyup','keypress','wheel','scroll','touchstart','touchmove','touchend',
                  'pointerdown','pointerup','pointermove']) document.body.addEventListener(name,guard,{passive:true});
              }
              if(document.body)start();else document.addEventListener('DOMContentLoaded',start,{once:true});
            })();
            </script>
            """ + "<script async=\"async\" src=\"https://" + host + "/js/plandalf-sdk.js\"></script>";
    }

    @Override
    public String getId()
    {
        return "plandalf";
    }

    @Override
    public String getExtensionPointId()
    {
        return "org.xwiki.platform.html.head";
    }

    @Override
    public Map<String, String> getParameters()
    {
        return Map.of("order", "900");
    }

    @Override
    public Block execute()
    {
        XWikiContext ctx = contexts.get();
        BaseObject shop = settings(ctx, rights);
        String html = shop != null && "yes".equals(shop.getStringValue("everywhere"))
            ? script(ctx, Markup.host(shop.getStringValue("host"))) : "";
        return new RawBlock(html, Syntax.HTML_5_0);
    }
}
