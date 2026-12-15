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

    void checkLocationSettings(xp5 xp5Var, fw2 fw2Var);

    boolean checkServices();

    void getLastLocation(fw2 fw2Var);

    void init(Context context);

    xp5 onCreateLocationRequest();

    yp5 onCreateLocationServicesAPI(Context context, up5 up5Var, vp5 vp5Var);

    void removeLocationUpdates(wp5 wp5Var);

    void requestLocationUpdates(xp5 xp5Var, wp5 wp5Var);
}
