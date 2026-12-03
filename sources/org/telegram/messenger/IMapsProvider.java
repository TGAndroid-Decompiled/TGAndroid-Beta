package org.telegram.messenger;

import android.content.Context;
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    qn5 loadRawResourceStyle(Context context, int i);

    mn5 newCameraUpdateLatLng(un5 un5Var);

    mn5 newCameraUpdateLatLngBounds(on5 on5Var, int i);

    mn5 newCameraUpdateLatLngZoom(un5 un5Var, float f);

    nn5 onCreateCircleOptions();

    pn5 onCreateLatLngBoundsBuilder();

    rn5 onCreateMapView(Context context);

    sn5 onCreateMarkerOptions();
}
