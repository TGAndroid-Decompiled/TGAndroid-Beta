package org.telegram.messenger;

import android.content.Context;
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    yv5 loadRawResourceStyle(Context context, int i);

    uv5 newCameraUpdateLatLng(cw5 cw5Var);

    uv5 newCameraUpdateLatLngBounds(wv5 wv5Var, int i);

    uv5 newCameraUpdateLatLngZoom(cw5 cw5Var, float f);

    vv5 onCreateCircleOptions();

    xv5 onCreateLatLngBoundsBuilder();

    zv5 onCreateMapView(Context context);

    aw5 onCreateMarkerOptions();
}
