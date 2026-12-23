# Plandalf for XWiki

Setup guide with screenshots: https://plandalf.com/docs/websites/xwiki

Sellers need a [Plandalf account](https://plandalf.com). Free for your first $2k in sales.

The visitor's browser loads a script from Plandalf at `https://<host>/js/plandalf-sdk.js` asynchronously once on pages with elements, or everywhere if Load on every page is on. It can request Checkout and timer data. No server credentials or server requests to Plandalf are needed. Remove duplicate script tags. See https://plandalf.com/docs/help/troubleshooting#csp for content security policy settings.

## Options

Set Plandalf host to admin.plandalf.dev (default) or your subdomain of plandalf.dev. Deadline timers need your shop's own host. Default mode starts at Live and Load on every page starts off.

- Checkout link (link) accepts a pasted URL with the slug last or just the slug. Timer slug (timer) identifies a Deadline timer or applies one to a button. Use letters, digits, underscores and hyphens.
- Button text (label) defaults to Buy now. CSS class (className) defaults to btn btn-primary. Alignment (align) can be left, center or right.
- Opens as (frame) supports modal (Centred box), slideout (Panel from the side), bottom (Sheet from the bottom) or fullscreen (Full screen).
- Checkout size (size) can be standard, compact, wide or fullscreen.
- Shows as (timer frame) supports inline (In the page), bar (Floating bar) or banner (Strip at the top of the page).
- Mode (mode) can be live or test. Leave it out for the site default. Add your site's address in Plandalf under Settings > Advanced > Test domains and connect a Stripe test account. Without both the checkout is live even when you choose Test.

MIT licence. See LICENSE.

## Install in XWiki Standard

For XWiki 18.10.1, have a server administrator stop the application, put [the Java module](https://github.com/plandalf/plandalf-commerce/releases/download/v1.0.0/application-plandalf-api-1.0.0.jar) in the xwiki webapp's WEB-INF/lib, remove any older copy and restart. As a wiki administrator [import](https://www.xwiki.org/xwiki/bin/view/documentation/xs/admin/imports/extensions/) [the settings archive](https://github.com/plandalf/plandalf-commerce/releases/download/v1.0.0/application-plandalf-ui-1.0.0.xar) in Wiki Administration under Content, Import. Import XWiki.PlandalfSettings as yourself. On upgrades replace only the module: importing the archive again resets the settings. Under Other, Plandalf, enter the host, select the mode and save. The last author of the settings must be a wiki administrator. Restrict editing that page to administrators.

Use the macro picker or put a macro on its own line in XWiki 2.1 source. Save and view the page. The first opens a Checkout, the second takes payment on the page and the third shows time remaining.

```
{{plandalfBuy link="course" label="Enrol" size="standard" frame="modal" align="left" timer="spring"/}}

{{plandalfInline link="course"/}}

{{plandalfTimer timer="spring" frame="inline"/}}
```

No Script right is required to use a macro on a saved page. The Java module checks the rendering context before returning HTML. Restricted comments get literal text. Invalid links and hosts hide the element. Use the normal view action on the page containing the macro. Previews and transcluded pages are outside this integration.

To remove, delete calls from pages and remove XWiki.PlandalfSettings, stop XWiki, remove the JAR, restart and purge any proxy or page caches. Remaining calls can show an unknown macro message.

Ran ./test.sh with Java 21.0.6 and tested XWiki 18.10.1 Jetty with embedded HSQLDB. Checked public page HTML, a guest comment, multiple elements, changed settings, reinstallation and removal. Tested 23 December 2026 in Chrome on XWiki Standard 18.10.1: importing the settings, a refused host, inserting a Buy button from the macro picker, all three macros, an empty link, and the pages at 1280 and 390 wide. No test payment. To build outside the local sandbox point XWIKI_LIB at the matching WEB-INF/lib and run ./build.sh.
