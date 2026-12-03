package defpackage;

import android.os.Bundle;
public abstract class z23 {
    public final Bundle a;
    public final Bundle b;
    public final x23 c;

    public z23(Bundle bundle, Bundle bundle2, x23 x23Var) {
        this.a = bundle;
        this.b = bundle2;
        this.c = x23Var;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
    }
}
