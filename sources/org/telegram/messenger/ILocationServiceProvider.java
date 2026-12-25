package org.telegram.messenger;

import android.content.Context;
public interface ILocationServiceProvider {
    public static final int PRIORITY_BALANCED_POWER_ACCURACY = 1;
    public static final int PRIORITY_HIGH_ACCURACY = 0;
    public static final int PRIORITY_LOW_POWER = 2;
    public static final int PRIORITY_NO_POWER = 3;
    public static final int STATUS_RESOLUTION_REQUIRED = 1;
    public static final int STATUS_SETTINGS_CHANGE_UNAVAILABLE = 2;
    public static final int STATUS_SUCCESS = 0;

    void checkLocationSettings(xv5 xv5Var, my2 my2Var);

    boolean checkServices();

    void getLastLocation(my2 my2Var);

    void init(Context context);

    xv5 onCreateLocationRequest();

    yv5 onCreateLocationServicesAPI(Context context, uv5 uv5Var, vv5 vv5Var);

    void removeLocationUpdates(wv5 wv5Var);

    void requestLocationUpdates(xv5 xv5Var, wv5 wv5Var);
}
