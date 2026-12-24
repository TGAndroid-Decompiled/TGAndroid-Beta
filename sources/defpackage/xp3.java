package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class xp3 implements wo4 {
    public final Context a;
    public final gq3 b;

    public xp3(gq3 gq3Var, Context context) {
        this.b = gq3Var;
        this.a = context;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        gq3 gq3Var = this.b;
        if (i != 0 || gq3Var.i0[1].getVisibility() == 0 || gq3Var.o2) {
            boolean z = gq3Var.n3;
            fq3[] fq3VarArr = gq3Var.i0;
            if (z) {
                fq3 fq3Var = fq3VarArr[0];
                fq3Var.setTranslationX((-f) * fq3Var.getMeasuredWidth());
                fq3[] fq3VarArr2 = gq3Var.i0;
                fq3VarArr2[1].setTranslationX(fq3VarArr2[0].getMeasuredWidth() - (f * gq3Var.i0[0].getMeasuredWidth()));
            } else {
                fq3 fq3Var2 = fq3VarArr[0];
                fq3Var2.setTranslationX(fq3Var2.getMeasuredWidth() * f);
                fq3[] fq3VarArr3 = gq3Var.i0;
                fq3VarArr3[1].setTranslationX((f * fq3VarArr3[0].getMeasuredWidth()) - gq3Var.i0[0].getMeasuredWidth());
            }
            if (i == 0) {
                fq3[] fq3VarArr4 = gq3Var.i0;
                fq3 fq3Var3 = fq3VarArr4[0];
                fq3VarArr4[0] = fq3VarArr4[1];
                fq3VarArr4[1] = fq3Var3;
                fq3Var3.setVisibility(8);
                gq3Var.r5(true);
                gq3Var.x5(false);
                gq3Var.N5(-1, true);
                gq3Var.D0.T = false;
                gq3Var.T2(gq3Var.i0[0]);
                gq3Var.i0[0].d.getClass();
                gq3Var.i0[1].d.getClass();
            }
        }
    }

    @Override
    public final boolean b() {
        return !this.b.o2;
    }

    public final void c(vp7 vp7Var) {
        boolean c = vp7Var.c();
        gq3 gq3Var = this.b;
        if (c) {
            nw4.X0(gq3Var, vp7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gq3Var.getParentActivity());
        String M0 = xo6.M0(2131750713, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131750712, null);
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.j(xo6.M0(2131751521, null), new lb2(this, vp7Var, (byte) 28));
        gq3Var.showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, gq3Var.getResourceProvider());
        }
    }

    @Override
    public final void e() {
        this.b.Z4(true, false);
    }

    @Override
    public final boolean f(defpackage.zo4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp3.f(zo4):boolean");
    }

    @Override
    public final boolean h() {
        g76 g76Var = this.b.P0;
        if (g76Var != null && g76Var.G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(int i) {
        c((vp7) this.b.getMessagesController().U0().get(i));
    }

    @Override
    public final void m(int i, int i2) {
        int i3 = 0;
        while (true) {
            fq3[] fq3VarArr = this.b.i0;
            if (i3 < fq3VarArr.length) {
                fq3 fq3Var = fq3VarArr[i3];
                int i4 = fq3Var.h;
                if (i4 == i) {
                    fq3Var.h = i2;
                } else if (i4 == i2) {
                    fq3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int o(int i) {
        gq3 gq3Var = this.b;
        if (gq3Var.W0 != 3) {
            if (i == gq3Var.D0.getDefaultTabId()) {
                return gq3Var.getMessagesStorage().O;
            }
            ArrayList U0 = gq3Var.getMessagesController().U0();
            if (i >= 0 && i < U0.size()) {
                return ((vp7) gq3Var.getMessagesController().U0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void r(xo4 xo4Var, boolean z) {
        int i;
        int i2;
        gq3 gq3Var = this.b;
        int i3 = gq3Var.i0[0].h;
        int i4 = xo4Var.a;
        if (i3 != i4) {
            if (xo4Var.f) {
                gq3Var.D0.n(i4);
                i2 = ((e) gq3Var).currentAccount;
                gq3Var.showDialog(new rh6(3, i2, null, this.a, gq3Var));
                return;
            }
            ArrayList U0 = gq3Var.getMessagesController().U0();
            if (!xo4Var.e && ((i = xo4Var.a) < 0 || i >= U0.size())) {
                return;
            }
            fq3 fq3Var = gq3Var.i0[1];
            fq3Var.h = xo4Var.a;
            fq3Var.setVisibility(0);
            fq3[] fq3VarArr = gq3Var.i0;
            fq3VarArr[1].setTranslationX(fq3VarArr[0].getMeasuredWidth());
            gq3Var.r5(false);
            gq3Var.v5(true);
            gq3Var.N5(xo4Var.a, true);
            gq3Var.n3 = z;
        }
    }
}
