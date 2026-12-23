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
@Named("plandalfTimer")
@Singleton
public class Timer extends Element<Timer.Options>
{
    public Timer()
    {
        super("plandalfTimer", "Deadline timer", "Show a Plandalf deadline timer.", Options.class);
    }

    public static class Options
    {
        private String timer;

        public String getTimer()
        {
            return this.timer;
        }

        @PropertyOrder(1)
        @PropertyName("Timer slug")
        @PropertyDescription("Deadline timers need your shop's own host.")
        public void setTimer(String value)
        {
            this.timer = value;
        }

        private String frame;

        public String getFrame()
        {
            return this.frame;
        }

        @PropertyOrder(2)
        @PropertyName("Shows as")
        @PropertyDescription("In the page, a floating bar, or a strip at the top of the page.")
        @PropertyDisplayType(Choices.Shows.class)
        public void setFrame(String value)
        {
            this.frame = value;
        }
    }
}
