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
@Named("plandalfBuy")
@Singleton
public class Buy extends Element<Buy.Options>
{
    public Buy()
    {
        super("plandalfBuy", "Buy button", "Open a Plandalf checkout from a button.", Options.class);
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

        private String label;

        public String getLabel()
        {
            return this.label;
        }

        @PropertyOrder(2)
        @PropertyName("Button text")
        @PropertyDescription("Shows Buy now when left blank.")
        public void setLabel(String value)
        {
            this.label = value;
        }

        private String frame;

        public String getFrame()
        {
            return this.frame;
        }

        @PropertyOrder(3)
        @PropertyName("Opens as")
        @PropertyDescription("A centred box, a panel from the side, a sheet from the bottom, or the full screen.")
        @PropertyDisplayType(Choices.Opens.class)
        public void setFrame(String value)
        {
            this.frame = value;
        }

        private String size;

        public String getSize()
        {
            return this.size;
        }

        @PropertyOrder(4)
        @PropertyName("Checkout size")
        @PropertyDescription("How wide the checkout is.")
        @PropertyDisplayType(Choices.Size.class)
        public void setSize(String value)
        {
            this.size = value;
        }

        private String align;

        public String getAlign()
        {
            return this.align;
        }

        @PropertyOrder(5)
        @PropertyName("Alignment")
        @PropertyDescription("Where the button sits.")
        @PropertyDisplayType(Choices.Align.class)
        public void setAlign(String value)
        {
            this.align = value;
        }

        private String className;

        public String getClassName()
        {
            return this.className;
        }

        @PropertyOrder(6)
        @PropertyName("CSS class")
        @PropertyDescription("Your own class for the button, such as btn btn-primary.")
        public void setClassName(String value)
        {
            this.className = value;
        }

        private String timer;

        public String getTimer()
        {
            return this.timer;
        }

        @PropertyOrder(7)
        @PropertyName("Timer slug")
        @PropertyDescription("Deadline timers need your shop's own host.")
        public void setTimer(String value)
        {
            this.timer = value;
        }

        private String mode;

        public String getMode()
        {
            return this.mode;
        }

        @PropertyOrder(8)
        @PropertyName("Mode")
        @PropertyDescription("Leave blank for the site default, live or test. Add your site's address in Plandalf under Settings > Advanced > Test domains and connect a Stripe test account. Without both the checkout is live even when you choose Test.")
        @PropertyDisplayType(Choices.Mode.class)
        public void setMode(String value)
        {
            this.mode = value;
        }
    }
}
