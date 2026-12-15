package org.telegram.messenger;

import android.content.Context;
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    gq5 loadRawResourceStyle(Context context, int i);

    cq5 newCameraUpdateLatLng(kq5 kq5Var);

    cq5 newCameraUpdateLatLngBounds(eq5 eq5Var, int i);

    cq5 newCameraUpdateLatLngZoom(kq5 kq5Var, float f);

    dq5 onCreateCircleOptions();

    fq5 onCreateLatLngBoundsBuilder();

    hq5 onCreateMapView(Context context);

    iq5 onCreateMarkerOptions();
}
