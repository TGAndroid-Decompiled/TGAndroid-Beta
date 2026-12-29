package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class zj6 extends sh9 {
    public final byte a;
    public final lk6 b;

    public zj6(lk6 lk6Var, byte b) {
        this.a = b;
        this.b = lk6Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        boolean z = true;
        lk6 lk6Var = this.b;
        switch (b) {
            case 0:
                if (i == 1 && lk6Var.x0 && lk6Var.y0) {
                    nm.x1(lk6Var.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                lk6Var.Q = z;
                if (!z && lk6Var.L != null) {
                    lk6Var.L = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                lk6 lk6Var = this.b;
                lk6Var.V0(false);
                if (lk6Var.L != null) {
                    lk6Var.N += i2;
                    return;
                }
                return;
            default:
                return;
        }
    }
}
