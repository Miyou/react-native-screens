package com.swmansion.rnscreens.gamma.tabs.container

internal sealed class TabsContainerOp

internal data class TabSelectJSOp(
    val navState: TabsNavState,
) : TabsContainerOp()
