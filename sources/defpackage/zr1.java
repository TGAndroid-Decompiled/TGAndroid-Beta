package defpackage;

import org.telegram.ui.ActionBar.e;
public final class zr1 implements Runnable {
    public final byte a;
    public final as1 b;
    public final int c;
    public final boolean d;
    public final hk9 e;
    public final float f;
    public final float h;
    public final vk9 n;

    public zr1(as1 as1Var, int i, boolean z, hk9 hk9Var, float f, float f2, vk9 vk9Var, byte b) {
        this.a = b;
        this.b = as1Var;
        this.c = i;
        this.d = z;
        this.e = hk9Var;
        this.f = f;
        this.h = f2;
        this.n = vk9Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                cm.g3(new zr1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                zw1 zw1Var = this.b.s;
                ch0 R6 = zw1Var.R6(this.c, true);
                if (this.d) {
                    i = ((e) zw1Var).currentAccount;
                    rk9.d(zw1Var, this.e, R6, null, this.f, this.h, this.n, i, 1);
                    rk9.f();
                    return;
                }
                return;
        }
    }
}
