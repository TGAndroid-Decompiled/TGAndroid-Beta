package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class w52 extends ag9 {
    public final byte a;
    public final a62 b;

    public w52(a62 a62Var, byte b) {
        this.a = b;
        this.b = a62Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ue9 ue9Var;
        byte b = this.a;
        a62 a62Var = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                ov ovVar = a62Var.j0;
                v22 v22Var = a62Var.d;
                if (i == 0) {
                    z = false;
                }
                a62Var.f0 = z;
                if (!z && a62Var.d0 != null) {
                    a62Var.d0 = null;
                }
                if (i == 0) {
                    int q0 = v22Var.q0();
                    int i2 = v22Var.s;
                    if (((v22Var.i3.b[0] - i2) - q0) + i2 < v22Var.N0() && (ue9Var = (ue9) ovVar.N(0)) != null) {
                        View view = ue9Var.a;
                        if (view.getTop() > 0) {
                            ovVar.C0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                if (i == 1 && a62Var.x0 && a62Var.y0) {
                    v22 v22Var2 = a62Var.d;
                    v22Var2.j(v22Var2.getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                a62 a62Var = this.b;
                a62Var.x0();
                if (a62Var.d0 != null) {
                    a62Var.e0 += i2;
                }
                a62Var.d.q1(a62Var, i2);
                return;
            default:
                return;
        }
    }
}
