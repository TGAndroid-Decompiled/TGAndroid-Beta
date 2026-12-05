package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
public class ChromecastOptionsProvider {
    public static final me1 a;

    static {
        ArrayList arrayList = new ArrayList();
        m66 m66Var = new m66();
        ArrayList arrayList2 = new ArrayList();
        ke1 ke1Var = me1.J;
        if (ke1Var != null) {
            a = new me1("CC1AD845", arrayList, false, m66Var, true, ke1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, me1.H, me1.I);
        } else {
            b8d.i("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<dkd> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public me1 getCastOptions(Context context) {
        return a;
    }
}
