package defpackage;

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;
public final class x38 extends f48 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override
    public final void b(q61 q61Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) q61Var.c;
        if (i >= 34) {
            m38.d(builder, m38.b(n38.a(m38.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            m38.d(builder, m38.b(m38.a(), this.e, this.f));
        }
    }
}
