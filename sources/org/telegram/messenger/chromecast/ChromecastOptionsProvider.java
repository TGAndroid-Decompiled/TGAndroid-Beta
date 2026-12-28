package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
public class ChromecastOptionsProvider {
    public static final bf1 a;

    static {
        ArrayList arrayList = new ArrayList();
        a96 a96Var = new a96();
        ArrayList arrayList2 = new ArrayList();
        ze1 ze1Var = bf1.M;
        if (ze1Var != null) {
            a = new bf1("CC1AD845", arrayList, false, a96Var, true, ze1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, bf1.K, bf1.L);
        } else {
            i1g.h("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<n9g> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public bf1 getCastOptions(Context context) {
        return a;
    }
}
