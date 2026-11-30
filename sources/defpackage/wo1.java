package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
public final class wo1 implements lh8, qu7, fd {
    public final byte a;
    public final cv1 b;

    public wo1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        cv1 cv1Var = this.b;
        a7d P6 = cv1Var.P6(a7dVar);
        os5 I0 = hl.I0(P6, false);
        int i = I0.a;
        int i2 = I0.c;
        if (cv1Var.Gb != i || cv1Var.Hb != i2) {
            cv1Var.Gb = i;
            cv1Var.Hb = i2;
            cv1Var.m1.requestLayout();
        }
        cv1Var.w.j(P6);
        zc zcVar = cv1Var.Z3;
        if (zcVar != null) {
            zcVar.setPadding(i, 0, i2, 0);
        }
        cv1Var.y5();
        cv1Var.C5();
        cv1Var.N7();
        boolean p = P6.a.p(8);
        if (cv1Var.Fb != p) {
            cv1Var.Fb = p;
            cv1Var.m1.R();
        }
        kr1 kr1Var = cv1Var.F1;
        if (kr1Var != null) {
            hlc.b(kr1Var, P6);
        }
        return a7d.b;
    }

    @Override
    public final void a(float[] fArr) {
        cv1 cv1Var = this.b;
        fArr[1] = cv1Var.A0.getBottom() - cv1Var.ab;
        fArr[0] = (cv1Var.A0.getTop() + cv1Var.R9) - hl.M(4.0f);
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 2:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    cv1Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 3:
                ur1 ur1Var = cv1Var.E0;
                if (ur1Var != null) {
                    ur1Var.callOnClick();
                    return;
                }
                return;
            case 4:
                cv1Var.finishFragment();
                return;
            default:
                cv1Var.presentFragment(new nbc(6, null));
                return;
        }
    }
}
