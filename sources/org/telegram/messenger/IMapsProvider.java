package org.telegram.messenger;

import android.content.Context;
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    av5 loadRawResourceStyle(Context context, int i);

    wu5 newCameraUpdateLatLng(ev5 ev5Var);

    wu5 newCameraUpdateLatLngBounds(yu5 yu5Var, int i);

    wu5 newCameraUpdateLatLngZoom(ev5 ev5Var, float f);

    xu5 onCreateCircleOptions();

    zu5 onCreateLatLngBoundsBuilder();

    bv5 onCreateMapView(Context context);

    cv5 onCreateMarkerOptions();
}
