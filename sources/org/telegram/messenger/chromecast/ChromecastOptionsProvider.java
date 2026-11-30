package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
public class ChromecastOptionsProvider {
    public static final nd1 a;

    static {
        ArrayList arrayList = new ArrayList();
        k46 k46Var = new k46();
        ArrayList arrayList2 = new ArrayList();
        ld1 ld1Var = nd1.J;
        if (ld1Var != null) {
            a = new nd1("CC1AD845", arrayList, false, k46Var, true, ld1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, nd1.H, nd1.I);
        } else {
            p4d.j("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<mgd> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public nd1 getCastOptions(Context context) {
        return a;
    }
}
