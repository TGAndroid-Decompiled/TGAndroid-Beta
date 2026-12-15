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

    void checkLocationSettings(cq5 cq5Var, fw2 fw2Var);

    boolean checkServices();

    void getLastLocation(fw2 fw2Var);

    void init(Context context);

    cq5 onCreateLocationRequest();

    dq5 onCreateLocationServicesAPI(Context context, zp5 zp5Var, aq5 aq5Var);

    void removeLocationUpdates(bq5 bq5Var);

    void requestLocationUpdates(cq5 cq5Var, bq5 bq5Var);
}
