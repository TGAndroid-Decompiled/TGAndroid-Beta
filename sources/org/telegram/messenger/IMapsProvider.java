package org.telegram.messenger;

import android.content.Context;
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    fo5 loadRawResourceStyle(Context context, int i);

    bo5 newCameraUpdateLatLng(jo5 jo5Var);

    bo5 newCameraUpdateLatLngBounds(do5 do5Var, int i);

    bo5 newCameraUpdateLatLngZoom(jo5 jo5Var, float f);

    co5 onCreateCircleOptions();

    eo5 onCreateLatLngBoundsBuilder();

    go5 onCreateMapView(Context context);

    ho5 onCreateMarkerOptions();
}
