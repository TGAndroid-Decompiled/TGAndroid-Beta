package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class zm6 implements Runnable {
    public final byte a;
    public final mn6 b;

    public zm6(mn6 mn6Var, byte b) {
        this.a = b;
        this.b = mn6Var;
    }

    @Override
    public final void run() {
        zm2[] zm2VarArr;
        View view;
        byte b = this.a;
        int i = 0;
        mn6 mn6Var = this.b;
        switch (b) {
            case 0:
                db9 db9Var = mn6Var.H;
                lm2 lm2Var = mn6Var.f;
                byte b2 = mn6Var.i0;
                if (b2 != 3 && (zm2VarArr = lm2Var.f) != null) {
                    for (int length = zm2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || lm2Var.f[length].length() != 0) {
                            lm2Var.f[length].requestFocus();
                            zm2 zm2Var = lm2Var.f[length];
                            zm2Var.setSelection(zm2Var.length());
                            mn6Var.v0.O1(lm2Var.f[length]);
                        }
                    }
                }
                ab9 ab9Var = mn6Var.a;
                if (ab9Var != null) {
                    ab9Var.start();
                }
                if (b2 == 15) {
                    db9Var.getAnimatedDrawable().J(0, false, false);
                    db9Var.getAnimatedDrawable().start();
                    return;
                }
                return;
            case 1:
                bm.f3(new zm6(mn6Var, (byte) 6));
                return;
            case 2:
                ul6 ul6Var = mn6Var.x;
                mn6Var.t0 = false;
                while (true) {
                    zm2[] zm2VarArr2 = mn6Var.f.f;
                    if (i < zm2VarArr2.length) {
                        zm2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        if (mn6Var.i0 == 15) {
                            view = mn6Var.G;
                        } else {
                            view = mn6Var.E;
                        }
                        if (ul6Var.getCurrentView() != view) {
                            ul6Var.showNext();
                            return;
                        }
                        return;
                    }
                }
            case 3:
                bm.f3(new zm6(mn6Var, (byte) 4));
                return;
            case 4:
                db9 db9Var2 = mn6Var.s;
                db9Var2.setAutoRepeat(true);
                ab9 ab9Var2 = mn6Var.R;
                ab9Var2.J(0, false, false);
                ab9Var2.G(1);
                db9Var2.setAnimation(ab9Var2);
                db9Var2.d();
                return;
            case 5:
                try {
                    mn6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mn6Var.getContext());
                String M0 = fi6.M0(2131742255, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = fi6.a0(null, null, 2131752509, c4c.k(new StringBuilder("+"), mn6Var.d, sf8.g()));
                alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                deVar.setOnDismissListener(new hn6(mn6Var, (byte) 1));
                alertDialog$Builder.o();
                return;
            case 6:
                ab9 ab9Var3 = mn6Var.S;
                ab9Var3.u0 = new zm6(mn6Var, (byte) 8);
                db9 db9Var3 = mn6Var.s;
                db9Var3.setAutoRepeat(false);
                ab9Var3.J(0, false, false);
                db9Var3.setAnimation(ab9Var3);
                db9Var3.d();
                return;
            case 7:
                mn6Var.postDelayed(new zm6(mn6Var, (byte) 9), 150L);
                return;
            case 8:
                bm.f3(new zm6(mn6Var, (byte) 10));
                return;
            case 9:
                lm2 lm2Var2 = mn6Var.f;
                lm2Var2.e = false;
                lm2Var2.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr3 = lm2Var2.f;
                    if (i < zm2VarArr3.length) {
                        zm2VarArr3[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                db9 db9Var4 = mn6Var.s;
                db9Var4.setAutoRepeat(false);
                db9Var4.setAnimation(mn6Var.a);
                return;
        }
    }
}
