package defpackage;

import android.view.View;
public final class y5a implements View.OnClickListener {
    public final vc a;

    public y5a(vc vcVar) {
        this.a = vcVar;
    }

    @Override
    public final void onClick(View view) {
        z5a z5aVar = (z5a) this.a.d;
        for (int i = 0; i < z5aVar.e.size(); i++) {
            dc7 dc7Var = (dc7) z5aVar.e.get(i);
            boolean z = z5aVar.L;
            int i2 = t9f.w0;
            if (z) {
                pg4.I(j5.a(i2).a).g(dc7Var.I0());
            } else {
                pg4.I(j5.a(i2).a).a0(dc7Var.I0(), dc7Var, 0, 0);
                bu3.q(z5aVar.d).y();
            }
        }
        z5aVar.d(true);
    }
}
