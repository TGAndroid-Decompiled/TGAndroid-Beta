package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ye7 extends xq {
    public final df7 c;

    public ye7(df7 df7Var) {
        this.c = df7Var;
    }

    @Override
    public final int i(int i) {
        df7 df7Var = this.c;
        ue7 ue7Var = df7Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = ue7Var.J(i2);
            if (J instanceof n3c) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (ue7Var.I() != null || ue7Var.Y != null) {
                i = i2;
            }
            xe7 xe7Var = df7Var.d;
            xe7Var.z1();
            return xe7Var.R.get(i);
        }
        return 100;
    }
}
