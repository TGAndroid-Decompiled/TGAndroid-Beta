package org.telegram.messenger;

import android.content.Context;
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    iq5 loadRawResourceStyle(Context context, int i);

    eq5 newCameraUpdateLatLng(mq5 mq5Var);

    eq5 newCameraUpdateLatLngBounds(gq5 gq5Var, int i);

    eq5 newCameraUpdateLatLngZoom(mq5 mq5Var, float f);

    fq5 onCreateCircleOptions();

    hq5 onCreateLatLngBoundsBuilder();

    jq5 onCreateMapView(Context context);

    kq5 onCreateMarkerOptions();
}
