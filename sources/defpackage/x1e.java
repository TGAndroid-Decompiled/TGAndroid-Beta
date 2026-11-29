package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class x1e {
    public static pd6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new pd6(new sd6(li0.i(configuration)));
        }
        return pd6.a(configuration.locale);
    }
}
