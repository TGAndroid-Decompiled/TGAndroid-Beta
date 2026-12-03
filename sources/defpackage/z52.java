package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class z52 extends fd9 {
    public final byte a;
    public final d62 b;

    public z52(d62 d62Var, byte b) {
        this.a = b;
        this.b = d62Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        wb9 wb9Var;
        byte b = this.a;
        d62 d62Var = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                su suVar = d62Var.g0;
                x22 x22Var = d62Var.d;
                if (i == 0) {
                    z = false;
                }
                d62Var.c0 = z;
                if (!z && d62Var.a0 != null) {
                    d62Var.a0 = null;
                }
                if (i == 0) {
                    int q0 = x22Var.q0();
                    int i2 = x22Var.s;
                    if (((x22Var.f3.b[0] - i2) - q0) + i2 < x22Var.N0() && (wb9Var = (wb9) suVar.L(0)) != null) {
                        View view = wb9Var.a;
                        if (view.getTop() > 0) {
                            suVar.A0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                if (i == 1 && d62Var.u0 && d62Var.v0) {
                    x22 x22Var2 = d62Var.d;
                    x22Var2.j(x22Var2.getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                d62 d62Var = this.b;
                d62Var.w0();
                if (d62Var.a0 != null) {
                    d62Var.b0 += i2;
                }
                d62Var.d.q1(d62Var, i2);
                return;
            default:
                return;
        }
    }
}
