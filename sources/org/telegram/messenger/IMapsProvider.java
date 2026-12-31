package org.telegram.messenger;

import android.content.Context;
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    fn5 loadRawResourceStyle(Context context, int i);

    bn5 newCameraUpdateLatLng(jn5 jn5Var);

    bn5 newCameraUpdateLatLngBounds(dn5 dn5Var, int i);

    bn5 newCameraUpdateLatLngZoom(jn5 jn5Var, float f);

    cn5 onCreateCircleOptions();

    en5 onCreateLatLngBoundsBuilder();

    gn5 onCreateMapView(Context context);

    hn5 onCreateMarkerOptions();
}
