package com.plandalf.xwiki;

import javax.inject.Named;
import javax.inject.Singleton;
import org.xwiki.component.annotation.Component;
import org.xwiki.properties.annotation.PropertyDescription;
import org.xwiki.properties.annotation.PropertyDisplayType;
import org.xwiki.properties.annotation.PropertyName;
import org.xwiki.properties.annotation.PropertyOrder;
import org.xwiki.rendering.macro.Macro;

@Component(roles = Macro.class)
@Named("plandalfInline")
@Singleton
public class Inline extends Element<Inline.Options>
{
    public Inline()
    {
        super("plandalfInline", "Inline Checkout", "Take payment in the page with a Plandalf checkout.", Options.class);
    }

    public static class Options
    {
        private String link;

        public String getLink()
        {
            return this.link;
        }

        @PropertyOrder(1)
        @PropertyName("Checkout link")
        @PropertyDescription("Paste your checkout's link or enter its slug.")
        public void setLink(String value)
        {
            this.link = value;
        }

        private String mode;

        public String getMode()
        {
            return this.mode;
        }

        @PropertyOrder(2)
        @PropertyName("Mode")
        @PropertyDescription("Leave blank for the site default, live or test. Add your site's address in Plandalf under Settings > Advanced > Test domains and connect a Stripe test account. Without both the checkout is live even when you choose Test.")
        @PropertyDisplayType(Choices.Mode.class)
        public void setMode(String value)
        {
            this.mode = value;
        }
    }
}
