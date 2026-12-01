package org.telegram.messenger;

import android.content.Context;
public interface IMapsProvider {
    public static final int MAP_TYPE_HYBRID = 2;
    public static final int MAP_TYPE_NORMAL = 0;
    public static final int MAP_TYPE_SATELLITE = 1;

    int getInstallMapsString();

    String getMapsAppPackageName();

    void initializeMaps(Context context);

    wm5 loadRawResourceStyle(Context context, int i);

    sm5 newCameraUpdateLatLng(an5 an5Var);

    sm5 newCameraUpdateLatLngBounds(um5 um5Var, int i);

    sm5 newCameraUpdateLatLngZoom(an5 an5Var, float f);

    tm5 onCreateCircleOptions();

    vm5 onCreateLatLngBoundsBuilder();

    xm5 onCreateMapView(Context context);

    ym5 onCreateMarkerOptions();
}
