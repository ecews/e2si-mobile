package org.ecews.e2si.features.e2si_forms.presentation.sidebar.events

sealed class SideDrawerEvent{
    data object Logout: SideDrawerEvent()
}
