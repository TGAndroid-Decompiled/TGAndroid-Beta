package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class x0f {
    public static wo6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new wo6(new zo6(gk0.j(configuration)));
        }
        return wo6.a(configuration.locale);
    }
}
