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

    void checkLocationSettings(bw5 bw5Var, oy2 oy2Var);

    boolean checkServices();

    void getLastLocation(oy2 oy2Var);

    void init(Context context);

    bw5 onCreateLocationRequest();

    cw5 onCreateLocationServicesAPI(Context context, yv5 yv5Var, zv5 zv5Var);

    void removeLocationUpdates(aw5 aw5Var);

    void requestLocationUpdates(bw5 bw5Var, aw5 aw5Var);
}
