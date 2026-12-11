package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
public class ChromecastOptionsProvider {
    public static final ve1 a;

    static {
        ArrayList arrayList = new ArrayList();
        w76 w76Var = new w76();
        ArrayList arrayList2 = new ArrayList();
        te1 te1Var = ve1.J;
        if (te1Var != null) {
            a = new ve1("CC1AD845", arrayList, false, w76Var, true, te1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, ve1.H, ve1.I);
        } else {
            t8d.i("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<ukd> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public ve1 getCastOptions(Context context) {
        return a;
    }
}
