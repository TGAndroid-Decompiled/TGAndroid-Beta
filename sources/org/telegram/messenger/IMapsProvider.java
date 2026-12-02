package org.telegram.messenger;

import android.content.Context;
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    rn5 loadRawResourceStyle(Context context, int i);

    nn5 newCameraUpdateLatLng(vn5 vn5Var);

    nn5 newCameraUpdateLatLngBounds(pn5 pn5Var, int i);

    nn5 newCameraUpdateLatLngZoom(vn5 vn5Var, float f);

    on5 onCreateCircleOptions();

    qn5 onCreateLatLngBoundsBuilder();

    sn5 onCreateMapView(Context context);

    tn5 onCreateMarkerOptions();
}
