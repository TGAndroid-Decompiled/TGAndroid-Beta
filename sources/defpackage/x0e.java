package defpackage;

import android.content.Context;
public final class x0e extends n23 {
    public final rh7 b;

    public x0e(rh7 rh7Var) {
        super((byte) 4);
        this.b = rh7Var;
    }

    @Override
    public final Object a(Object obj) {
        djd r31Var;
        kn5 kn5Var = (kn5) obj;
        Context b = this.b.b();
        g15.b.getClass();
        if (z15.a(b) >= 204700000) {
            r31Var = new krc(b, kn5Var);
        } else {
            r31Var = new r31(b, kn5Var);
        }
        return new xje(kn5Var, r31Var, zcf.c());
    }
}
