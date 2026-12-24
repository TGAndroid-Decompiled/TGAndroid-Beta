package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class xr1 implements gt4, av8, x78, we, ce2 {
    public final byte a;
    public final yx1 b;

    public xr1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        yx1 yx1Var = this.b;
        rqd X6 = yx1Var.X6(rqdVar);
        b36 J0 = cn.J0(X6, false);
        int i = J0.a;
        int i2 = J0.c;
        if (yx1Var.Ub != i || yx1Var.Vb != i2) {
            yx1Var.Ub = i;
            yx1Var.Vb = i2;
            yx1Var.q1.requestLayout();
        }
        yx1Var.w.j(X6);
        me meVar = yx1Var.d4;
        if (meVar != null) {
            meVar.setPadding(i, 0, i2, 0);
        }
        yx1Var.F5();
        yx1Var.J5();
        yx1Var.U7();
        boolean p = X6.a.p(8);
        if (yx1Var.Tb != p) {
            yx1Var.Tb = p;
            yx1Var.q1.K();
        }
        gu1 gu1Var = yx1Var.J1;
        if (gu1Var != null) {
            m4d.b(gu1Var, X6);
        }
        return rqd.b;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 4:
                yx1Var.y8(document);
                return;
            default:
                yx1Var.z8(document);
                return;
        }
    }

    @Override
    public final void b(float[] fArr) {
        yx1 yx1Var = this.b;
        fArr[1] = yx1Var.E0.getBottom() - yx1Var.jb;
        fArr[0] = (yx1Var.E0.getTop() + yx1Var.X9) - cn.M(4.0f);
    }

    @Override
    public final boolean mo9run() {
        yx1 yx1Var = this.b;
        if (yx1Var.h == null && !yx1Var.e8()) {
            long a = yx1Var.a();
            if (a != 777000 && a != 489000) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 3:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    yx1Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            default:
                yx1Var.presentFragment(new usc(6, null));
                return;
        }
    }
}
