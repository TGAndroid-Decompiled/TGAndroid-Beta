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

    void checkLocationSettings(zm5 zm5Var, au2 au2Var);

    boolean checkServices();

    void getLastLocation(au2 au2Var);

    void init(Context context);

    zm5 onCreateLocationRequest();

    an5 onCreateLocationServicesAPI(Context context, wm5 wm5Var, xm5 xm5Var);

    void removeLocationUpdates(ym5 ym5Var);

    void requestLocationUpdates(zm5 zm5Var, ym5 ym5Var);
}
