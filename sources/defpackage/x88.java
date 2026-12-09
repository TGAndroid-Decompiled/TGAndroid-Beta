package defpackage;

import org.telegram.tgnet.TLRPC;
public final class x88 implements rfc {
    public final byte a;
    public final int b;
    public final hlc c;
    public final wv0 d;
    public final c98 e;
    public final blc f;
    public final boolean h;
    public final boolean n;
    public final o54 r;

    public x88(int i, hlc hlcVar, wv0 wv0Var, c98 c98Var, blc blcVar, boolean z, boolean z2, o54 o54Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = hlcVar;
        this.d = wv0Var;
        this.e = c98Var;
        this.f = blcVar;
        this.h = z;
        this.n = z2;
        this.r = o54Var;
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                d98.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                d98.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
