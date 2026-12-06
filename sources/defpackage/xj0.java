package defpackage;
public final class xj0 implements qx7 {
    public final byte a;
    public final fk0 b;

    public xj0(fk0 fk0Var, byte b) {
        this.a = b;
        this.b = fk0Var;
    }

    @Override
    public final void W(Object obj) {
        byte b = this.a;
        String str = null;
        fk0 fk0Var = this.b;
        switch (b) {
            case 0:
                kk0 kk0Var = (kk0) obj;
                if (kk0Var != null) {
                    fk0Var.W(kk0Var);
                    qk0 qk0Var = fk0Var.m0;
                    jo7 jo7Var = qk0Var.p;
                    if (jo7Var == null) {
                        jo7Var = new jo7();
                        qk0Var.p = jo7Var;
                    }
                    qk0.f(jo7Var, null);
                    return;
                }
                return;
            default:
                if (((Boolean) obj).booleanValue()) {
                    if (fk0Var.R()) {
                        fk0Var.T();
                    } else {
                        qk0 qk0Var2 = fk0Var.m0;
                        String str2 = qk0Var2.i;
                        if (str2 != null) {
                            str = str2;
                        } else {
                            mk0 mk0Var = qk0Var2.d;
                            if (mk0Var != null && (str = mk0Var.c) == null) {
                                str = "";
                            }
                        }
                        if (str == null) {
                            str = fk0Var.q(2131689578);
                        }
                        fk0Var.U(13, str);
                        fk0Var.O(2);
                    }
                    fk0Var.m0.e(false);
                    return;
                }
                return;
        }
    }
}
