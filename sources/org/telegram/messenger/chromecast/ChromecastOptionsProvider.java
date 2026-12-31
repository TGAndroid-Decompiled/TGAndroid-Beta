package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
public class ChromecastOptionsProvider {
    public static final ne1 a;

    static {
        ArrayList arrayList = new ArrayList();
        t56 t56Var = new t56();
        ArrayList arrayList2 = new ArrayList();
        le1 le1Var = ne1.M;
        if (le1Var != null) {
            a = new ne1("CC1AD845", arrayList, false, t56Var, true, le1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, ne1.K, ne1.L);
        } else {
            scg.i("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<wkg> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public ne1 getCastOptions(Context context) {
        return a;
    }
}
