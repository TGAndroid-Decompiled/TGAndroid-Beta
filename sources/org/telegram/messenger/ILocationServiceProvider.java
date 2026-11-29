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

    void checkLocationSettings(kl5 kl5Var, uu2 uu2Var);

    boolean checkServices();

    void getLastLocation(uu2 uu2Var);

    void init(Context context);

    kl5 onCreateLocationRequest();

    ll5 onCreateLocationServicesAPI(Context context, hl5 hl5Var, il5 il5Var);

    void removeLocationUpdates(jl5 jl5Var);

    void requestLocationUpdates(kl5 kl5Var, jl5 jl5Var);
}
