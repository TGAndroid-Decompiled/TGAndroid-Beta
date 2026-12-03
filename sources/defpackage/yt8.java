package defpackage;

import android.os.Handler;
public final class yt8 implements e76 {
    public static final yt8 r = new yt8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final g76 f = new g76(this);
    public final qj8 h = new qj8(this, (byte) 8);
    public final xt8 n = new xt8(this, (byte) 0);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(u66.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final g76 m() {
        return this.f;
    }
}
