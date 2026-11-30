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

    void checkLocationSettings(tl5 tl5Var, yt2 yt2Var);

    boolean checkServices();

    void getLastLocation(yt2 yt2Var);

    void init(Context context);

    tl5 onCreateLocationRequest();

    ul5 onCreateLocationServicesAPI(Context context, ql5 ql5Var, rl5 rl5Var);

    void removeLocationUpdates(sl5 sl5Var);

    void requestLocationUpdates(tl5 tl5Var, sl5 sl5Var);
}
