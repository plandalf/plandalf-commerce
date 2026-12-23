package com.plandalf.xwiki;

import java.util.List;
import javax.inject.Named;
import javax.inject.Singleton;
import com.xpn.xwiki.doc.XWikiDocument;
import com.xpn.xwiki.objects.BaseObject;
import org.xwiki.bridge.event.DocumentCreatingEvent;
import org.xwiki.bridge.event.DocumentUpdatingEvent;
import org.xwiki.component.annotation.Component;
import org.xwiki.model.reference.LocalDocumentReference;
import org.xwiki.observation.event.CancelableEvent;
import org.xwiki.observation.event.Event;
import org.xwiki.observation.AbstractEventListener;

/** Refuses a host outside plandalf.dev, which would hide every checkout. */
@Component
@Named(SettingsCheck.NAME)
@Singleton
public class SettingsCheck extends AbstractEventListener
{
    static final String NAME = "plandalf-settings";

    private static final LocalDocumentReference SETTINGS = new LocalDocumentReference("XWiki", "PlandalfSettings");

    public SettingsCheck()
    {
        super(NAME, List.of(new DocumentCreatingEvent(), new DocumentUpdatingEvent()));
    }

    @Override
    public void onEvent(Event event, Object source, Object data)
    {
        XWikiDocument doc = (XWikiDocument) source;
        if (!SETTINGS.equals(doc.getDocumentReference().getLocalDocumentReference())) {
            return;
        }
        BaseObject shop = doc.getXObject(doc.getDocumentReference());
        if (shop != null && Markup.host(shop.getStringValue("host")).isEmpty()) {
            ((CancelableEvent) event).cancel("Plandalf host must be your shop's address, such as shop.plandalf.dev");
        }
    }
}
