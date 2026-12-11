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

    void checkLocationSettings(cp5 cp5Var, tv2 tv2Var);

    boolean checkServices();

    void getLastLocation(tv2 tv2Var);

    void init(Context context);

    cp5 onCreateLocationRequest();

    dp5 onCreateLocationServicesAPI(Context context, zo5 zo5Var, ap5 ap5Var);

    void removeLocationUpdates(bp5 bp5Var);

    void requestLocationUpdates(cp5 cp5Var, bp5 bp5Var);
}
