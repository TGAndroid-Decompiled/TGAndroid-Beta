package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class xp7 extends oc9 {
    public final int a;
    public final cq7 b;
    public final dq7 c;
    public final gq7 d;

    public xp7(gq7 gq7Var, int i, cq7 cq7Var, dq7 dq7Var) {
        this.d = gq7Var;
        this.a = i;
        this.b = cq7Var;
        this.c = dq7Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            gq7 gq7Var = this.d;
            zp7[] zp7VarArr = gq7Var.X;
            int i2 = this.a;
            zp7VarArr[i2] = null;
            if (i2 != 2) {
                if (gq7Var.M && TextUtils.isEmpty(gq7Var.Q)) {
                    gq7Var.k0();
                }
            } else if (gq7Var.getParentActivity() != null) {
                gl.u1(gq7Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        gq7 gq7Var = this.d;
        int i3 = this.a;
        if (i3 != 2) {
            gq7Var.g1();
        }
        dq7 dq7Var = this.c;
        if (i2 >= 0) {
            cq7 cq7Var = this.b;
            if (cq7Var.f3.M0() >= cq7Var.g3.E.size() - 5 && !dq7Var.o) {
                gq7Var.K0(i3, false);
            }
        }
        if (i3 == 1) {
            gq7Var.L0(dq7Var);
        }
        if (gq7Var.A0()) {
            return;
        }
        gq7Var.f1(i3);
        gq7Var.Q0(i3);
        gq7Var.O0(i3);
    }
}
