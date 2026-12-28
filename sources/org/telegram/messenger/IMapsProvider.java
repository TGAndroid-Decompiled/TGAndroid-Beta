package org.telegram.messenger;

import android.content.Context;
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    jq5 loadRawResourceStyle(Context context, int i);

    fq5 newCameraUpdateLatLng(nq5 nq5Var);

    fq5 newCameraUpdateLatLngBounds(hq5 hq5Var, int i);

    fq5 newCameraUpdateLatLngZoom(nq5 nq5Var, float f);

    gq5 onCreateCircleOptions();

    iq5 onCreateLatLngBoundsBuilder();

    kq5 onCreateMapView(Context context);

    lq5 onCreateMarkerOptions();
}
