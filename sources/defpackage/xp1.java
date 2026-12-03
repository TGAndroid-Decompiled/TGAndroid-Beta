package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
public final class xp1 implements gj8, lw7, nd {
    public final byte a;
    public final cw1 b;

    public xp1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override
    public final void a(float[] fArr) {
        cw1 cw1Var = this.b;
        fArr[1] = cw1Var.A0.getBottom() - cw1Var.ab;
        fArr[0] = (cw1Var.A0.getTop() + cw1Var.R9) - pl.M(4.0f);
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 2:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    cw1Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 3:
                ts1 ts1Var = cw1Var.E0;
                if (ts1Var != null) {
                    ts1Var.callOnClick();
                    return;
                }
                return;
            case 4:
                cw1Var.finishFragment();
                return;
            default:
                cw1Var.presentFragment(new pdc(6, null));
                return;
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        cw1 cw1Var = this.b;
        d9d Q6 = cw1Var.Q6(d9dVar);
        gu5 I0 = pl.I0(Q6, false);
        int i = I0.a;
        int i2 = I0.c;
        if (cw1Var.Gb != i || cw1Var.Hb != i2) {
            cw1Var.Gb = i;
            cw1Var.Hb = i2;
            cw1Var.m1.requestLayout();
        }
        cw1Var.w.j(Q6);
        hd hdVar = cw1Var.Z3;
        if (hdVar != null) {
            hdVar.setPadding(i, 0, i2, 0);
        }
        cw1Var.z5();
        cw1Var.D5();
        cw1Var.O7();
        boolean p = Q6.a.p(8);
        if (cw1Var.Fb != p) {
            cw1Var.Fb = p;
            cw1Var.m1.S();
        }
        js1 js1Var = cw1Var.F1;
        if (js1Var != null) {
            knc.b(js1Var, Q6);
        }
        return d9d.b;
    }
}
