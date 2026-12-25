package org.telegram.messenger;

import android.content.Context;
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    dw5 loadRawResourceStyle(Context context, int i);

    zv5 newCameraUpdateLatLng(hw5 hw5Var);

    zv5 newCameraUpdateLatLngBounds(bw5 bw5Var, int i);

    zv5 newCameraUpdateLatLngZoom(hw5 hw5Var, float f);

    aw5 onCreateCircleOptions();

    cw5 onCreateLatLngBoundsBuilder();

    ew5 onCreateMapView(Context context);

    fw5 onCreateMarkerOptions();
}
