package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
public class ChromecastOptionsProvider {
    public static final qf1 a;

    static {
        ArrayList arrayList = new ArrayList();
        be6 be6Var = new be6();
        ArrayList arrayList2 = new ArrayList();
        of1 of1Var = qf1.M;
        if (of1Var != null) {
            a = new qf1("CC1AD845", arrayList, false, be6Var, true, of1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, qf1.K, qf1.L);
        } else {
            ild.c("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<lxd> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public qf1 getCastOptions(Context context) {
        return a;
    }
}
