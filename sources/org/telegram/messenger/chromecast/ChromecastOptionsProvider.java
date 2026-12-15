package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
public class ChromecastOptionsProvider {
    public static final ze1 a;

    static {
        ArrayList arrayList = new ArrayList();
        s86 s86Var = new s86();
        ArrayList arrayList2 = new ArrayList();
        xe1 xe1Var = ze1.J;
        if (xe1Var != null) {
            a = new ze1("CC1AD845", arrayList, false, s86Var, true, xe1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, ze1.H, ze1.I);
        } else {
            oad.f("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<omd> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public ze1 getCastOptions(Context context) {
        return a;
    }
}
