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

    void checkLocationSettings(sv5 sv5Var, gy2 gy2Var);

    boolean checkServices();

    void getLastLocation(gy2 gy2Var);

    void init(Context context);

    sv5 onCreateLocationRequest();

    tv5 onCreateLocationServicesAPI(Context context, pv5 pv5Var, qv5 qv5Var);

    void removeLocationUpdates(rv5 rv5Var);

    void requestLocationUpdates(sv5 sv5Var, rv5 rv5Var);
}
