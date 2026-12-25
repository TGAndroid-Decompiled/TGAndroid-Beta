package defpackage;

import android.os.Bundle;
public abstract class z53 {
    public final Bundle a;
    public final Bundle b;
    public final x53 c;

    public z53(Bundle bundle, Bundle bundle2, x53 x53Var) {
        this.a = bundle;
        this.b = bundle2;
        this.c = x53Var;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
    }
}
