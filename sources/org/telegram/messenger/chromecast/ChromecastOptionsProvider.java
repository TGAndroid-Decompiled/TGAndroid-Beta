package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
public class ChromecastOptionsProvider {
    public static final qg1 a;

    static {
        ArrayList arrayList = new ArrayList();
        kf6 kf6Var = new kf6();
        ArrayList arrayList2 = new ArrayList();
        og1 og1Var = qg1.M;
        if (og1Var != null) {
            a = new qg1("CC1AD845", arrayList, false, kf6Var, true, og1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, qg1.K, qg1.L);
        } else {
            uod.j("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<zzd> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public qg1 getCastOptions(Context context) {
        return a;
    }
}
