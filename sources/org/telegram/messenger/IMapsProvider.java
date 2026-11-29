package org.telegram.messenger;

import android.content.Context;
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    ql5 loadRawResourceStyle(Context context, int i);

    ml5 newCameraUpdateLatLng(ul5 ul5Var);

    ml5 newCameraUpdateLatLngBounds(ol5 ol5Var, int i);

    ml5 newCameraUpdateLatLngZoom(ul5 ul5Var, float f);

    nl5 onCreateCircleOptions();

    pl5 onCreateLatLngBoundsBuilder();

    rl5 onCreateMapView(Context context);

    sl5 onCreateMarkerOptions();
}
