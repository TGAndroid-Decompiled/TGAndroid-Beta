package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class yp7 extends pc9 {
    public final int a;
    public final dq7 b;
    public final eq7 c;
    public final hq7 d;

    public yp7(hq7 hq7Var, int i, dq7 dq7Var, eq7 eq7Var) {
        this.d = hq7Var;
        this.a = i;
        this.b = dq7Var;
        this.c = eq7Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            hq7 hq7Var = this.d;
            aq7[] aq7VarArr = hq7Var.Y;
            int i2 = this.a;
            aq7VarArr[i2] = null;
            if (i2 != 2) {
                if (hq7Var.N && TextUtils.isEmpty(hq7Var.R)) {
                    hq7Var.n0();
                }
            } else if (hq7Var.getParentActivity() != null) {
                gl.u1(hq7Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        hq7 hq7Var = this.d;
        int i3 = this.a;
        if (i3 != 2) {
            hq7Var.w1();
            hq7Var.o1(i3);
            hq7Var.t1(i3, true);
        }
        eq7 eq7Var = this.c;
        if (i2 >= 0) {
            dq7 dq7Var = this.b;
            if (dq7Var.f3.M0() >= dq7Var.g3.E.size() - 5 && !eq7Var.v) {
                hq7Var.R0(i3, false);
            }
        }
        if (i3 == 1) {
            hq7Var.S0(eq7Var);
        }
        if (hq7Var.G0()) {
            return;
        }
        hq7Var.v1(i3);
        hq7Var.a1(i3);
        hq7Var.Y0(i3);
    }
}
