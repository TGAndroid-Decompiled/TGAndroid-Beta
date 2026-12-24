package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
public class ChromecastOptionsProvider {
    public static final ve1 a;

    static {
        ArrayList arrayList = new ArrayList();
        j96 j96Var = new j96();
        ArrayList arrayList2 = new ArrayList();
        te1 te1Var = ve1.J;
        if (te1Var != null) {
            a = new ve1("CC1AD845", arrayList, false, j96Var, true, te1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, ve1.H, ve1.I);
        } else {
            hed.f("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<jqd> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public ve1 getCastOptions(Context context) {
        return a;
    }
}
