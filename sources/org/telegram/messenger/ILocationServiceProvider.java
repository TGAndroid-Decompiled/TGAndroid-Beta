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

    void checkLocationSettings(fq5 fq5Var, pv2 pv2Var);

    boolean checkServices();

    void getLastLocation(pv2 pv2Var);

    void init(Context context);

    fq5 onCreateLocationRequest();

    gq5 onCreateLocationServicesAPI(Context context, cq5 cq5Var, dq5 dq5Var);

    void removeLocationUpdates(eq5 eq5Var);

    void requestLocationUpdates(fq5 fq5Var, eq5 eq5Var);
}
