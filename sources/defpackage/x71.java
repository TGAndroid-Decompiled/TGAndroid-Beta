package defpackage;

import android.content.Context;
public final class x71 extends sy0 {
    public static final int l1 = 0;
    public final byte k1;

    public x71(byte b, Context context, boolean z) {
        super(context, z);
        this.k1 = b;
    }

    @Override
    public final boolean A() {
        switch (this.k1) {
            case 0:
                return false;
            default:
                return super.A();
        }
    }

    @Override
    public final void l0() {
        switch (this.k1) {
            case 2:
                super.l0();
                try {
                    int u0 = ave.u0(ave.b5, this.K0);
                    if (this.I0 != u0) {
                        E(u0);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 3:
                super.l0();
                try {
                    int u02 = ave.u0(ave.U6, this.K0);
                    o0(u02);
                    if (this.I0 != u02) {
                        E(u02);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            default:
                super.l0();
                return;
        }
    }

    public x71(Context context, boolean z, int i, wue wueVar, byte b) {
        super(i, wueVar, context, z);
        this.k1 = b;
    }
}
