package defpackage;

import android.os.Handler;
public final class w49 implements kg6 {
    public static final w49 r = new w49();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final mg6 f = new mg6(this);
    public final uo8 h = new uo8(this, (byte) 26);
    public final ap8 n = new ap8(this, (byte) 5);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(ag6.ON_RESUME);
                this.c = false;
                return;
            }
            Handler handler = this.e;
            handler.getClass();
            handler.removeCallbacks(this.h);
        }
    }

    @Override
    public final mg6 m() {
        return this.f;
    }
}
