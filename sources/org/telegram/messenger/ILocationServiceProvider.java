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

    void checkLocationSettings(dq5 dq5Var, ov2 ov2Var);

    boolean checkServices();

    void getLastLocation(ov2 ov2Var);

    void init(Context context);

    dq5 onCreateLocationRequest();

    eq5 onCreateLocationServicesAPI(Context context, aq5 aq5Var, bq5 bq5Var);

    void removeLocationUpdates(cq5 cq5Var);

    void requestLocationUpdates(dq5 dq5Var, cq5 cq5Var);
}
