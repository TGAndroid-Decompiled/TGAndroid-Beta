package org.telegram.messenger;

import android.content.Context;
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    ip5 loadRawResourceStyle(Context context, int i);

    ep5 newCameraUpdateLatLng(mp5 mp5Var);

    ep5 newCameraUpdateLatLngBounds(gp5 gp5Var, int i);

    ep5 newCameraUpdateLatLngZoom(mp5 mp5Var, float f);

    fp5 onCreateCircleOptions();

    hp5 onCreateLatLngBoundsBuilder();

    jp5 onCreateMapView(Context context);

    kp5 onCreateMarkerOptions();
}
