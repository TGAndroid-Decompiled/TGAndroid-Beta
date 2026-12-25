package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yg8 implements arc {
    public final byte a;
    public final int b;
    public final dxc c;
    public final ix0 d;
    public final dh8 e;
    public final xwc f;
    public final boolean h;
    public final boolean n;
    public final ba4 r;

    public yg8(int i, dxc dxcVar, ix0 ix0Var, dh8 dh8Var, xwc xwcVar, boolean z, boolean z2, ba4 ba4Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = dxcVar;
        this.d = ix0Var;
        this.e = dh8Var;
        this.f = xwcVar;
        this.h = z;
        this.n = z2;
        this.r = ba4Var;
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                eh8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                eh8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
