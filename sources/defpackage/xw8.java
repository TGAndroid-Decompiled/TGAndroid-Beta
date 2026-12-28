package defpackage;

import android.content.Context;
public final class xw8 implements l59 {
    public final byte a = 1;
    public final l59 b;
    public final yd3 c;

    public xw8(yd3 yd3Var, l59 l59Var) {
        this.c = yd3Var;
        this.b = l59Var;
    }

    @Override
    public final Object mo6get() {
        byte b = this.a;
        yd3 yd3Var = this.c;
        l59 l59Var = this.b;
        switch (b) {
            case 0:
                return new ww8((Context) yd3Var.b, (j8f) l59Var.mo6get());
            default:
                return new hi9((dt) l59Var.mo6get(), (hz2) yd3Var.b);
        }
    }

    public xw8(l59 l59Var, yd3 yd3Var) {
        this.b = l59Var;
        this.c = yd3Var;
    }
}
