package defpackage;

import android.os.Bundle;
public abstract class y23 {
    public final Bundle a;
    public final Bundle b;
    public final w23 c;

    public y23(Bundle bundle, Bundle bundle2, w23 w23Var) {
        this.a = bundle;
        this.b = bundle2;
        this.c = w23Var;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
    }
}
