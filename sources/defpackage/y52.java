package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class y52 extends si9 {
    public final byte a;
    public final c62 b;

    public y52(c62 c62Var, byte b) {
        this.a = b;
        this.b = c62Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        lh9 lh9Var;
        byte b = this.a;
        c62 c62Var = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                cv cvVar = c62Var.g0;
                u22 u22Var = c62Var.d;
                if (i == 0) {
                    z = false;
                }
                c62Var.c0 = z;
                if (!z && c62Var.a0 != null) {
                    c62Var.a0 = null;
                }
                if (i == 0) {
                    int q0 = u22Var.q0();
                    int i2 = u22Var.s;
                    if (((u22Var.f3.b[0] - i2) - q0) + i2 < u22Var.N0() && (lh9Var = (lh9) cvVar.N(0)) != null) {
                        View view = lh9Var.a;
                        if (view.getTop() > 0) {
                            cvVar.C0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                if (i == 1 && c62Var.u0 && c62Var.v0) {
                    u22 u22Var2 = c62Var.d;
                    u22Var2.j(u22Var2.getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                c62 c62Var = this.b;
                c62Var.x0();
                if (c62Var.a0 != null) {
                    c62Var.b0 += i2;
                }
                c62Var.d.q1(c62Var, i2);
                return;
            default:
                return;
        }
    }
}
