package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class wo7 extends kb9 {
    public final int a;
    public final ap7 b;
    public final bp7 c;
    public final ep7 d;

    public wo7(ep7 ep7Var, int i, ap7 ap7Var, bp7 bp7Var) {
        this.d = ep7Var;
        this.a = i;
        this.b = ap7Var;
        this.c = bp7Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            ep7 ep7Var = this.d;
            yo7[] yo7VarArr = ep7Var.X;
            int i2 = this.a;
            yo7VarArr[i2] = null;
            if (i2 != 2) {
                if (ep7Var.M && TextUtils.isEmpty(ep7Var.Q)) {
                    ep7Var.k0();
                }
            } else if (ep7Var.getParentActivity() != null) {
                hl.u1(ep7Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ep7 ep7Var = this.d;
        int i3 = this.a;
        if (i3 != 2) {
            ep7Var.e1();
        }
        bp7 bp7Var = this.c;
        if (i2 >= 0) {
            ap7 ap7Var = this.b;
            if (ap7Var.f3.M0() >= ap7Var.g3.E.size() - 5 && !bp7Var.n) {
                ep7Var.I0(i3, false);
            }
        }
        if (i3 == 1) {
            ep7Var.J0(bp7Var);
        }
        if (ep7Var.z0()) {
            return;
        }
        ep7Var.d1(i3);
        ep7Var.O0(i3);
        ep7Var.M0(i3);
    }
}
