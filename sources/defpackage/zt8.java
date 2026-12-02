package defpackage;

import android.os.Handler;
public final class zt8 implements f76 {
    public static final zt8 r = new zt8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final h76 f = new h76(this);
    public final rj8 h = new rj8(this, (byte) 8);
    public final yt8 n = new yt8(this, (byte) 0);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(v66.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final h76 m() {
        return this.f;
    }
}
