package defpackage;

import android.content.Context;
public final class z6e extends k43 {
    public final zl7 b;

    public z6e(zl7 zl7Var) {
        super((byte) 4);
        this.b = zl7Var;
    }

    @Override
    public final Object a(Object obj) {
        fpd z41Var;
        xr5 xr5Var = (xr5) obj;
        Context b = this.b.b();
        m55.b.getClass();
        if (f65.a(b) >= 204700000) {
            z41Var = new bxc(b, xr5Var);
        } else {
            z41Var = new z41(b, xr5Var);
        }
        return new xpe(xr5Var, z41Var, zif.c());
    }
}
