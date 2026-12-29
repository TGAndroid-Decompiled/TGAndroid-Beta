package defpackage;

import android.app.Activity;
public final class wv4 implements Runnable {
    public final byte a;
    public final Activity b;
    public final dbd c;

    public wv4(Activity activity, dbd dbdVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = dbdVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                f21.u(this.b, this.c.url);
                return;
            default:
                f21.u(this.b, this.c.url);
                return;
        }
    }
}
