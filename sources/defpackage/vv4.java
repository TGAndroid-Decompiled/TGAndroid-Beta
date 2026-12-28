package defpackage;

import android.app.Activity;
public final class vv4 implements Runnable {
    public final byte a;
    public final Activity b;
    public final j8d c;

    public vv4(Activity activity, j8d j8dVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = j8dVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                e21.u(this.b, this.c.url);
                return;
            default:
                e21.u(this.b, this.c.url);
                return;
        }
    }
}
