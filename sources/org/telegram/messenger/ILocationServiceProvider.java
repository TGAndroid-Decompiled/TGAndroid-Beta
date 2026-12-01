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

    void checkLocationSettings(rm5 rm5Var, su2 su2Var);

    boolean checkServices();

    void getLastLocation(su2 su2Var);

    void init(Context context);

    rm5 onCreateLocationRequest();

    sm5 onCreateLocationServicesAPI(Context context, om5 om5Var, pm5 pm5Var);

    void removeLocationUpdates(qm5 qm5Var);

    void requestLocationUpdates(rm5 rm5Var, qm5 qm5Var);
}
