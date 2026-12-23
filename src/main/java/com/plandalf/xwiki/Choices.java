package com.plandalf.xwiki;

/** The fixed values the macro form offers as lists. */
interface Choices
{
    enum Opens { modal, slideout, bottom, fullscreen }

    enum Size { standard, compact, wide, fullscreen }

    enum Align { left, center, right }

    enum Shows { inline, bar, banner }

    enum Mode { live, test }
}
