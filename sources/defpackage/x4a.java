package defpackage;

import android.view.View;
public final class x4a implements View.OnClickListener {
    public final wy0 a;

    public x4a(wy0 wy0Var) {
        this.a = wy0Var;
    }

    @Override
    public final void onClick(View view) {
        y4a y4aVar = (y4a) this.a.d;
        for (int i = 0; i < y4aVar.e.size(); i++) {
            bb7 bb7Var = (bb7) y4aVar.e.get(i);
            boolean z = y4aVar.I;
            int i2 = glc.t0;
            if (z) {
                xf4.H(k5.a(i2).a).g(bb7Var.F0());
            } else {
                xf4.H(k5.a(i2).a).Z(bb7Var.F0(), bb7Var, 0, 0);
                lt3.q(y4aVar.d).y();
            }
        }
        y4aVar.d(true);
    }
}
