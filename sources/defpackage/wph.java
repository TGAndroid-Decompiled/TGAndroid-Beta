package defpackage;

import android.content.res.Configuration;
import android.os.Build;
public abstract class wph {
    public static tf6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new tf6(new wf6(ej0.j(configuration)));
        }
        return tf6.a(configuration.locale);
    }
}
