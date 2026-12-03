package defpackage;

import java.util.ArrayList;
public final class zs4 implements ys4 {
    public final int a;
    public final bt4 b;

    public zs4(bt4 bt4Var, int i) {
        this.b = bt4Var;
        this.a = i;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        bt4 bt4Var = this.b;
        yr4 yr4Var = bt4Var.z;
        int i = this.a;
        if (yr4Var != null && i < 0 && yr4Var.l().T(-1, 0)) {
            return false;
        }
        return bt4Var.U(arrayList, arrayList2, i, 1);
    }
}
