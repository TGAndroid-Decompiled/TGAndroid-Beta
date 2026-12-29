package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class x52 extends sh9 {
    public final byte a;
    public final b62 b;

    public x52(b62 b62Var, byte b) {
        this.a = b;
        this.b = b62Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        mg9 mg9Var;
        byte b = this.a;
        b62 b62Var = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                ov ovVar = b62Var.j0;
                w22 w22Var = b62Var.d;
                if (i == 0) {
                    z = false;
                }
                b62Var.f0 = z;
                if (!z && b62Var.d0 != null) {
                    b62Var.d0 = null;
                }
                if (i == 0) {
                    int q0 = w22Var.q0();
                    int i2 = w22Var.s;
                    if (((w22Var.i3.b[0] - i2) - q0) + i2 < w22Var.N0() && (mg9Var = (mg9) ovVar.N(0)) != null) {
                        View view = mg9Var.a;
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
                if (i == 1 && b62Var.x0 && b62Var.y0) {
                    w22 w22Var2 = b62Var.d;
                    w22Var2.j(w22Var2.getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                b62 b62Var = this.b;
                b62Var.x0();
                if (b62Var.d0 != null) {
                    b62Var.e0 += i2;
                }
                b62Var.d.q1(b62Var, i2);
                return;
            default:
                return;
        }
    }
}
