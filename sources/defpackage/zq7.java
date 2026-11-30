package defpackage;

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;
public final class zq7 extends hr7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override
    public final void b(r31 r31Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) r31Var.c;
        if (i >= 34) {
            oq7.d(builder, oq7.b(pq7.a(oq7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            oq7.d(builder, oq7.b(oq7.a(), this.e, this.f));
        }
    }
}
