package org.telegram.messenger;

import android.content.Context;
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    dq5 loadRawResourceStyle(Context context, int i);

    zp5 newCameraUpdateLatLng(hq5 hq5Var);

    zp5 newCameraUpdateLatLngBounds(bq5 bq5Var, int i);

    zp5 newCameraUpdateLatLngZoom(hq5 hq5Var, float f);

    aq5 onCreateCircleOptions();

    cq5 onCreateLatLngBoundsBuilder();

    eq5 onCreateMapView(Context context);

    fq5 onCreateMarkerOptions();
}
