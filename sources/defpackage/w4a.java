package defpackage;

import android.view.View;
public final class w4a implements View.OnClickListener {
    public final wy0 a;

    public w4a(wy0 wy0Var) {
        this.a = wy0Var;
    }

    @Override
    public final void onClick(View view) {
        x4a x4aVar = (x4a) this.a.d;
        for (int i = 0; i < x4aVar.e.size(); i++) {
            ab7 ab7Var = (ab7) x4aVar.e.get(i);
            boolean z = x4aVar.I;
            int i2 = dlc.t0;
            if (z) {
                wf4.H(k5.a(i2).a).g(ab7Var.F0());
            } else {
                wf4.H(k5.a(i2).a).Z(ab7Var.F0(), ab7Var, 0, 0);
                kt3.q(x4aVar.d).y();
            }
        }
        x4aVar.d(true);
    }
}
