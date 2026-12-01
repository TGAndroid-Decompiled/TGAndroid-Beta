package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
public class ChromecastOptionsProvider {
    public static final zd1 a;

    static {
        ArrayList arrayList = new ArrayList();
        h56 h56Var = new h56();
        ArrayList arrayList2 = new ArrayList();
        xd1 xd1Var = zd1.J;
        if (xd1Var != null) {
            a = new zd1("CC1AD845", arrayList, false, h56Var, true, xd1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, zd1.H, zd1.I);
        } else {
            p5d.j("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<mhd> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public zd1 getCastOptions(Context context) {
        return a;
    }
}
