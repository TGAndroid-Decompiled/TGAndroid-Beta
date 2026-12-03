package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
public class ChromecastOptionsProvider {
    public static final me1 a;

    static {
        ArrayList arrayList = new ArrayList();
        d66 d66Var = new d66();
        ArrayList arrayList2 = new ArrayList();
        ke1 ke1Var = me1.J;
        if (ke1Var != null) {
            a = new me1("CC1AD845", arrayList, false, d66Var, true, ke1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, me1.H, me1.I);
        } else {
            h7d.j("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<oid> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public me1 getCastOptions(Context context) {
        return a;
    }
}
