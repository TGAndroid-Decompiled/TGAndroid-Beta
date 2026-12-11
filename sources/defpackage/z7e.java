package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class z7e {
    public static lh6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new lh6(new oh6(ui0.j(configuration)));
        }
        return lh6.a(configuration.locale);
    }
}
