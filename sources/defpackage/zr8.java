package defpackage;

import android.content.Context;
public final class zr8 implements i09 {
    public final byte a = 0;
    public final i09 b;
    public final h44 c;

    public zr8(h44 h44Var, i09 i09Var) {
        this.c = h44Var;
        this.b = i09Var;
    }

    @Override
    public final Object mo8get() {
        byte b = this.a;
        h44 h44Var = this.c;
        i09 i09Var = this.b;
        switch (b) {
            case 0:
                return new yr8((Context) h44Var.b, (tgc) i09Var.mo8get());
            default:
                return new rd9((sr) i09Var.mo8get(), (xx2) h44Var.b);
        }
    }

    public zr8(i09 i09Var, h44 h44Var) {
        this.b = i09Var;
        this.c = h44Var;
    }
}
