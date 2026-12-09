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

    void checkLocationSettings(dp5 dp5Var, vv2 vv2Var);

    boolean checkServices();

    void getLastLocation(vv2 vv2Var);

    void init(Context context);

    dp5 onCreateLocationRequest();

    ep5 onCreateLocationServicesAPI(Context context, ap5 ap5Var, bp5 bp5Var);

    void removeLocationUpdates(cp5 cp5Var);

    void requestLocationUpdates(dp5 dp5Var, cp5 cp5Var);
}
