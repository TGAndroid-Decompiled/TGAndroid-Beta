package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class yk6 implements Runnable {
    public final byte a;
    public final ll6 b;

    public yk6(ll6 ll6Var, byte b) {
        this.a = b;
        this.b = ll6Var;
    }

    @Override
    public final void run() {
        jm2[] jm2VarArr;
        View view;
        byte b = this.a;
        int i = 0;
        ll6 ll6Var = this.b;
        switch (b) {
            case 0:
                g99 g99Var = ll6Var.H;
                vl2 vl2Var = ll6Var.f;
                byte b2 = ll6Var.i0;
                if (b2 != 3 && (jm2VarArr = vl2Var.f) != null) {
                    for (int length = jm2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || vl2Var.f[length].length() != 0) {
                            vl2Var.f[length].requestFocus();
                            jm2 jm2Var = vl2Var.f[length];
                            jm2Var.setSelection(jm2Var.length());
                            ll6Var.v0.M1(vl2Var.f[length]);
                        }
                    }
                }
                d99 d99Var = ll6Var.a;
                if (d99Var != null) {
                    d99Var.start();
                }
                if (b2 == 15) {
                    g99Var.getAnimatedDrawable().J(0, false, false);
                    g99Var.getAnimatedDrawable().start();
                    return;
                }
                return;
            case 1:
                ul.e3(new yk6(ll6Var, (byte) 6));
                return;
            case 2:
                uj6 uj6Var = ll6Var.x;
                ll6Var.t0 = false;
                while (true) {
                    jm2[] jm2VarArr2 = ll6Var.f.f;
                    if (i < jm2VarArr2.length) {
                        jm2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        if (ll6Var.i0 == 15) {
                            view = ll6Var.G;
                        } else {
                            view = ll6Var.E;
                        }
                        if (uj6Var.getCurrentView() != view) {
                            uj6Var.showNext();
                            return;
                        }
                        return;
                    }
                }
            case 3:
                ul.e3(new yk6(ll6Var, (byte) 4));
                return;
            case 4:
                g99 g99Var2 = ll6Var.s;
                g99Var2.setAutoRepeat(true);
                d99 d99Var2 = ll6Var.R;
                d99Var2.J(0, false, false);
                d99Var2.G(1);
                g99Var2.setAnimation(d99Var2);
                g99Var2.d();
                return;
            case 5:
                try {
                    ll6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ll6Var.getContext());
                String M0 = fg6.M0(2131742298, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.a0(null, null, 2131752508, pvb.k(new StringBuilder("+"), ll6Var.d, ud8.g()));
                alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                wdVar.setOnDismissListener(new gl6(ll6Var, (byte) 1));
                alertDialog$Builder.o();
                return;
            case 6:
                d99 d99Var3 = ll6Var.S;
                d99Var3.u0 = new yk6(ll6Var, (byte) 8);
                g99 g99Var3 = ll6Var.s;
                g99Var3.setAutoRepeat(false);
                d99Var3.J(0, false, false);
                g99Var3.setAnimation(d99Var3);
                g99Var3.d();
                return;
            case 7:
                ll6Var.postDelayed(new yk6(ll6Var, (byte) 9), 150L);
                return;
            case 8:
                ul.e3(new yk6(ll6Var, (byte) 10));
                return;
            case 9:
                vl2 vl2Var2 = ll6Var.f;
                vl2Var2.e = false;
                vl2Var2.f[0].requestFocus();
                while (true) {
                    jm2[] jm2VarArr3 = vl2Var2.f;
                    if (i < jm2VarArr3.length) {
                        jm2VarArr3[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                g99 g99Var4 = ll6Var.s;
                g99Var4.setAutoRepeat(false);
                g99Var4.setAnimation(ll6Var.a);
                return;
        }
    }
}
