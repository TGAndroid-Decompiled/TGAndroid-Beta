package defpackage;

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;
public final class yr7 extends gs7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override
    public final void b(c41 c41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) c41Var.c;
        if (i >= 34) {
            nr7.d(builder, nr7.b(or7.a(nr7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            nr7.d(builder, nr7.b(nr7.a(), this.e, this.f));
        }
    }
}
