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

    void checkLocationSettings(nq5 nq5Var, dw2 dw2Var);

    boolean checkServices();

    void getLastLocation(dw2 dw2Var);

    void init(Context context);

    nq5 onCreateLocationRequest();

    oq5 onCreateLocationServicesAPI(Context context, kq5 kq5Var, lq5 lq5Var);

    void removeLocationUpdates(mq5 mq5Var);

    void requestLocationUpdates(nq5 nq5Var, mq5 mq5Var);
}
