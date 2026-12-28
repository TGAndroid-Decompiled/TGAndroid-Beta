package defpackage;

import java.util.ArrayList;
public final class zu4 implements yu4 {
    public final int a;
    public final bv4 b;

    public zu4(bv4 bv4Var, int i) {
        this.b = bv4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        bv4 bv4Var = this.b;
        zt4 zt4Var = bv4Var.z;
        int i = this.a;
        if (zt4Var != null && i < 0 && zt4Var.l().T(-1, 0)) {
            return false;
        }
        return bv4Var.U(arrayList, arrayList2, i, 1);
    }
}
