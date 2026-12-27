package defpackage;

import android.view.View;
public final class xda implements View.OnClickListener {
    public final zc a;

    public xda(zc zcVar) {
        this.a = zcVar;
    }

    @Override
    public final void onClick(View view) {
        yda ydaVar = (yda) this.a.d;
        for (int i = 0; i < ydaVar.e.size(); i++) {
            vh7 vh7Var = (vh7) ydaVar.e.get(i);
            boolean z = ydaVar.L;
            int i2 = mfe.w0;
            if (z) {
                hk4.I(k5.a(i2).a).g(vh7Var.I0());
            } else {
                hk4.I(k5.a(i2).a).a0(vh7Var.I0(), vh7Var, 0, 0);
                cx3.q(ydaVar.d).y();
            }
        }
        ydaVar.d(true);
    }
}
