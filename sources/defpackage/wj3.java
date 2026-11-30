package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class wj3 implements dh4 {
    public final Context a;
    public final gk3 b;

    public wj3(gk3 gk3Var, Context context) {
        this.b = gk3Var;
        this.a = context;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        gk3 gk3Var = this.b;
        if (i != 0 || gk3Var.f0[1].getVisibility() == 0 || gk3Var.l2) {
            boolean z = gk3Var.k3;
            fk3[] fk3VarArr = gk3Var.f0;
            if (z) {
                fk3 fk3Var = fk3VarArr[0];
                fk3Var.setTranslationX((-f) * fk3Var.getMeasuredWidth());
                fk3[] fk3VarArr2 = gk3Var.f0;
                fk3VarArr2[1].setTranslationX(fk3VarArr2[0].getMeasuredWidth() - (f * gk3Var.f0[0].getMeasuredWidth()));
            } else {
                fk3 fk3Var2 = fk3VarArr[0];
                fk3Var2.setTranslationX(fk3Var2.getMeasuredWidth() * f);
                fk3[] fk3VarArr3 = gk3Var.f0;
                fk3VarArr3[1].setTranslationX((f * fk3VarArr3[0].getMeasuredWidth()) - gk3Var.f0[0].getMeasuredWidth());
            }
            if (i == 0) {
                fk3[] fk3VarArr4 = gk3Var.f0;
                fk3 fk3Var3 = fk3VarArr4[0];
                fk3VarArr4[0] = fk3VarArr4[1];
                fk3VarArr4[1] = fk3Var3;
                fk3Var3.setVisibility(8);
                gk3Var.i5(true);
                gk3Var.o5(false);
                gk3Var.E5(-1, true);
                gk3Var.A0.Q = false;
                gk3Var.L2(gk3Var.f0[0]);
                gk3Var.f0[0].d.getClass();
                gk3Var.f0[1].d.getClass();
            }
        }
    }

    @Override
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(ke7 ke7Var) {
        boolean c = ke7Var.c();
        gk3 gk3Var = this.b;
        if (c) {
            so4.c1(gk3Var, ke7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gk3Var.getParentActivity());
        String M0 = xd6.M0(2131750747, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131750746, null);
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.j(xd6.M0(2131751555, null), new x72(this, ke7Var, (byte) 27));
        gk3Var.showDialog(idVar);
        TextView textView = (TextView) idVar.c(-1);
        if (textView != null) {
            vsb.X(textView, xrb.q7, gk3Var.getResourceProvider());
        }
    }

    @Override
    public final void e() {
        this.b.Q4(true, false);
    }

    @Override
    public final boolean f(defpackage.gh4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj3.f(gh4):boolean");
    }

    @Override
    public final boolean i() {
        jw5 jw5Var = this.b.M0;
        if (jw5Var != null && jw5Var.G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void j(int i) {
        c((ke7) this.b.getMessagesController().T0().get(i));
    }

    @Override
    public final void m(int i, int i2) {
        int i3 = 0;
        while (true) {
            fk3[] fk3VarArr = this.b.f0;
            if (i3 < fk3VarArr.length) {
                fk3 fk3Var = fk3VarArr[i3];
                int i4 = fk3Var.h;
                if (i4 == i) {
                    fk3Var.h = i2;
                } else if (i4 == i2) {
                    fk3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int p(int i) {
        gk3 gk3Var = this.b;
        if (gk3Var.T0 != 3) {
            if (i == gk3Var.A0.getDefaultTabId()) {
                return gk3Var.getMessagesStorage().L;
            }
            ArrayList T0 = gk3Var.getMessagesController().T0();
            if (i >= 0 && i < T0.size()) {
                return ((ke7) gk3Var.getMessagesController().T0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void q(eh4 eh4Var, boolean z) {
        int i;
        int i2;
        gk3 gk3Var = this.b;
        int i3 = gk3Var.f0[0].h;
        int i4 = eh4Var.a;
        if (i3 != i4) {
            if (eh4Var.f) {
                gk3Var.A0.n(i4);
                i2 = ((e) gk3Var).currentAccount;
                gk3Var.showDialog(new s66(3, i2, null, this.a, gk3Var));
                return;
            }
            ArrayList T0 = gk3Var.getMessagesController().T0();
            if (!eh4Var.e && ((i = eh4Var.a) < 0 || i >= T0.size())) {
                return;
            }
            fk3 fk3Var = gk3Var.f0[1];
            fk3Var.h = eh4Var.a;
            fk3Var.setVisibility(0);
            fk3[] fk3VarArr = gk3Var.f0;
            fk3VarArr[1].setTranslationX(fk3VarArr[0].getMeasuredWidth());
            gk3Var.i5(false);
            gk3Var.m5(true);
            gk3Var.E5(eh4Var.a, true);
            gk3Var.k3 = z;
        }
    }
}
