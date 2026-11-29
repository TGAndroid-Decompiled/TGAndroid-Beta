package defpackage;

import android.content.Context;
public final class yq8 implements iz8 {
    public final byte a = 0;
    public final iz8 b;
    public final a54 c;

    public yq8(a54 a54Var, iz8 iz8Var) {
        this.c = a54Var;
        this.b = iz8Var;
    }

    @Override
    public final Object mo4get() {
        byte b = this.a;
        a54 a54Var = this.c;
        iz8 iz8Var = this.b;
        switch (b) {
            case 0:
                return new xq8((Context) a54Var.b, (xfc) iz8Var.mo4get());
            default:
                return new uc9((ss) iz8Var.mo4get(), (sy2) a54Var.b);
        }
    }

    public yq8(iz8 iz8Var, a54 a54Var) {
        this.b = iz8Var;
        this.c = a54Var;
    }
}
