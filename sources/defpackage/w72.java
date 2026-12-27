package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class w72 extends fp9 {
    public final byte a;
    public final a82 b;

    public w72(a82 a82Var, byte b) {
        this.a = b;
        this.b = a82Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        yn9 yn9Var;
        byte b = this.a;
        a82 a82Var = this.b;
        boolean z = true;
        switch (b) {
            case 0:
                cw cwVar = a82Var.j0;
                t42 t42Var = a82Var.d;
                if (i == 0) {
                    z = false;
                }
                a82Var.f0 = z;
                if (!z && a82Var.d0 != null) {
                    a82Var.d0 = null;
                }
                if (i == 0) {
                    int q0 = t42Var.q0();
                    int i2 = t42Var.s;
                    if (((t42Var.i3.b[0] - i2) - q0) + i2 < t42Var.N0() && (yn9Var = (yn9) cwVar.N(0)) != null) {
                        View view = yn9Var.a;
                        if (view.getTop() > 0) {
                            cwVar.C0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                if (i == 1 && a82Var.x0 && a82Var.y0) {
                    t42 t42Var2 = a82Var.d;
                    t42Var2.j(t42Var2.getCurrentFocus());
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                a82 a82Var = this.b;
                a82Var.x0();
                if (a82Var.d0 != null) {
                    a82Var.e0 += i2;
                }
                a82Var.d.q1(a82Var, i2);
                return;
            default:
                return;
        }
    }
}
