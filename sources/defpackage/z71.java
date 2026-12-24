package defpackage;

import android.content.Context;
public final class z71 extends ry0 {
    public static final int i1 = 0;
    public final byte h1;

    public z71(int i, k0c k0cVar, Context context, boolean z) {
        super(i, k0cVar, context, z);
        this.h1 = (byte) 2;
    }

    @Override
    public final boolean B() {
        switch (this.h1) {
            case 0:
                return false;
            default:
                return super.B();
        }
    }

    @Override
    public final void l0() {
        switch (this.h1) {
            case 2:
                super.l0();
                try {
                    int u0 = p0c.u0(p0c.b5, this.H0);
                    if (this.F0 != u0) {
                        G(u0);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                super.l0();
                return;
        }
    }

    public z71(byte b, Context context, boolean z) {
        super(context, z);
        this.h1 = b;
    }
}
