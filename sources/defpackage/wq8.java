package defpackage;

import android.os.Handler;
public final class wq8 implements k46 {
    public static final wq8 r = new wq8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final m46 f = new m46(this);
    public final om8 h = new om8(this, (byte) 5);
    public final ui4 n = new ui4(this, (byte) 23);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(a46.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final m46 m() {
        return this.f;
    }
}
