package org.telegram.messenger.chromecast;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
public class ChromecastOptionsProvider {
    public static final cf1 a;

    static {
        ArrayList arrayList = new ArrayList();
        e96 e96Var = new e96();
        ArrayList arrayList2 = new ArrayList();
        af1 af1Var = cf1.M;
        if (af1Var != null) {
            a = new cf1("CC1AD845", arrayList, false, e96Var, true, af1Var, true, 0.05000000074505806d, false, false, false, arrayList2, true, false, cf1.K, cf1.L);
        } else {
            i3g.j("use Optional.orNull() instead of Optional.or(null)");
        }
    }

    public List<hdg> getAdditionalSessionProviders(Context context) {
        return null;
    }

    public cf1 getCastOptions(Context context) {
        return a;
    }
}
