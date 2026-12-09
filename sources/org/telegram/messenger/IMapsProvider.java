package org.telegram.messenger;

import android.content.Context;
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    jp5 loadRawResourceStyle(Context context, int i);

    fp5 newCameraUpdateLatLng(np5 np5Var);

    fp5 newCameraUpdateLatLngBounds(hp5 hp5Var, int i);

    fp5 newCameraUpdateLatLngZoom(np5 np5Var, float f);

    gp5 onCreateCircleOptions();

    ip5 onCreateLatLngBoundsBuilder();

    kp5 onCreateMapView(Context context);

    lp5 onCreateMarkerOptions();
}
