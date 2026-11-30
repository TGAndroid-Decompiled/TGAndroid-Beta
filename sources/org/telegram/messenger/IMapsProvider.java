package org.telegram.messenger;

import android.content.Context;
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    zl5 loadRawResourceStyle(Context context, int i);

    vl5 newCameraUpdateLatLng(dm5 dm5Var);

    vl5 newCameraUpdateLatLngBounds(xl5 xl5Var, int i);

    vl5 newCameraUpdateLatLngZoom(dm5 dm5Var, float f);

    wl5 onCreateCircleOptions();

    yl5 onCreateLatLngBoundsBuilder();

    am5 onCreateMapView(Context context);

    bm5 onCreateMarkerOptions();
}
