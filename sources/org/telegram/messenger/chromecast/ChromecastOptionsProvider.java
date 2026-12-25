package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
public class ChromecastOptionsProvider {
    public static final og1 a;

    static {
        ArrayList arrayList = new ArrayList();
        hf6 hf6Var = new hf6();
        ArrayList arrayList2 = new ArrayList();
        mg1 mg1Var = og1.M;
        if (mg1Var != null) {
            a = new og1("CC1AD845", arrayList, false, hf6Var, true, mg1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, og1.K, og1.L);
        } else {
            pod.j("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<qyd> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public og1 getCastOptions(Context context) {
        return a;
    }
}
