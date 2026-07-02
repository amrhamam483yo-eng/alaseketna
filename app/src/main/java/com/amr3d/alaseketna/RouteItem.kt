package com.amr3d.alaseketna

/**
 * A single posted route shown in the Home dual feed.
 * isPackage = false -> People Ride-share, true -> Package Delivery.
 */
data class RouteItem(
    val providerName: String,
    val routeText: String,
    val capacityText: String,
    val costShareText: String,
    val isPackage: Boolean
)
