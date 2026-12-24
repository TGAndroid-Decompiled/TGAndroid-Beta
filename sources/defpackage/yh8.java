package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yh8 implements jsc {
    public final byte a;
    public final int b;
    public final lyc c;
    public final jx0 d;
    public final di8 e;
    public final fyc f;
    public final boolean h;
    public final boolean n;
    public final da4 r;

    public yh8(int i, lyc lycVar, jx0 jx0Var, di8 di8Var, fyc fycVar, boolean z, boolean z2, da4 da4Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = lycVar;
        this.d = jx0Var;
        this.e = di8Var;
        this.f = fycVar;
        this.h = z;
        this.n = z2;
        this.r = da4Var;
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                ei8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                ei8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
