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

    void checkLocationSettings(zn5 zn5Var, pv2 pv2Var);

    boolean checkServices();

    void getLastLocation(pv2 pv2Var);

    void init(Context context);

    zn5 onCreateLocationRequest();

    ao5 onCreateLocationServicesAPI(Context context, wn5 wn5Var, xn5 xn5Var);

    void removeLocationUpdates(yn5 yn5Var);

    void requestLocationUpdates(zn5 zn5Var, yn5 yn5Var);
}
