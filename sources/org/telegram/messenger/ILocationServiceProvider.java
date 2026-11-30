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

    void checkLocationSettings(pk5 pk5Var, yt2 yt2Var);

    boolean checkServices();

    void getLastLocation(yt2 yt2Var);

    void init(Context context);

    pk5 onCreateLocationRequest();

    qk5 onCreateLocationServicesAPI(Context context, mk5 mk5Var, nk5 nk5Var);

    void removeLocationUpdates(ok5 ok5Var);

    void requestLocationUpdates(pk5 pk5Var, ok5 ok5Var);
}
