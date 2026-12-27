package defpackage;

import java.util.ArrayList;
public final class zy4 implements yy4 {
    public final int a;
    public final bz4 b;

    public zy4(bz4 bz4Var, int i) {
        this.b = bz4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        bz4 bz4Var = this.b;
        yx4 yx4Var = bz4Var.z;
        int i = this.a;
        if (yx4Var != null && i < 0 && yx4Var.l().T(-1, 0)) {
            return false;
        }
        return bz4Var.U(arrayList, arrayList2, i, 1);
    }
}
