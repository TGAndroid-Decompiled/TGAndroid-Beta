package defpackage;

import android.view.View;
public final class z4a implements View.OnClickListener {
    public final wy0 a;

    public z4a(wy0 wy0Var) {
        this.a = wy0Var;
    }

    @Override
    public final void onClick(View view) {
        a5a a5aVar = (a5a) this.a.d;
        for (int i = 0; i < a5aVar.e.size(); i++) {
            db7 db7Var = (db7) a5aVar.e.get(i);
            boolean z = a5aVar.I;
            int i2 = ilc.t0;
            if (z) {
                xf4.H(k5.a(i2).a).g(db7Var.F0());
            } else {
                xf4.H(k5.a(i2).a).Z(db7Var.F0(), db7Var, 0, 0);
                lt3.q(a5aVar.d).y();
            }
        }
        a5aVar.d(true);
    }
}
