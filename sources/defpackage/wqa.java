package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wqa extends p7 {
    public final tsa a;

    public wqa(tsa tsaVar) {
        this.a = tsaVar;
    }

    @Override
    public final void g() {
        t7 t7Var = this.a.q0;
        t7Var.setTranslationX(((View) t7Var.getParent()).getMeasuredWidth() - t7Var.getRight());
    }

    @Override
    public final void h() {
        tsa tsaVar = this.a;
        lqa lqaVar = tsaVar.M0;
        ImageView imageView = tsaVar.u0;
        tsaVar.Y0 = false;
        tsaVar.Z0 = null;
        t7 t7Var = tsaVar.p0;
        if (t7Var != null) {
            t7Var.setVisibility(0);
        }
        if (imageView != null && tsaVar.W(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (lqaVar != null) {
            lqaVar.d.O(new j62((byte) 2));
            lqaVar.h = 0L;
            lqaVar.g(false);
        }
        zqa zqaVar = tsaVar.W;
        if (zqaVar != null) {
            ow1 ow1Var = zqaVar.a;
            xv1 xv1Var = ow1Var.vd;
            if (xv1Var != null) {
                xv1Var.h();
            }
            ow1Var.H3 = false;
            ow1Var.r0 = false;
            ow1Var.Oc(false);
            ow1Var.rd();
        }
        tsaVar.X0 = false;
        tsaVar.setSearchItemVisibility(0);
        tsaVar.j0.G(null, true);
        tsaVar.l0.G(null, true);
        tsaVar.k0.G(null, true);
        tsaVar.m0.F(null, true);
        fsa fsaVar = tsaVar.V;
        if (fsaVar != null) {
            fsaVar.E(null, null);
        }
        tsaVar.V0(false);
        jb9 jb9Var = tsaVar.v0;
        if (jb9Var != null) {
            jb9Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(f73.h).start();
        }
        if (tsaVar.C0) {
            tsaVar.C0 = false;
        } else {
            tsaVar.E1(false);
        }
    }

    @Override
    public final void i() {
        boolean z;
        tsa tsaVar = this.a;
        tsaVar.Y0 = true;
        lqa lqaVar = tsaVar.M0;
        if (lqaVar != null) {
            if ((tsaVar.getSelectedTab() == 11 || tsaVar.getSelectedTab() == 12) && lqaVar.a()) {
                z = true;
            } else {
                z = false;
            }
            lqaVar.g(z);
        }
        ImageView imageView = tsaVar.u0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        t7 t7Var = tsaVar.p0;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        tsaVar.setSearchItemVisibility(8);
        tsaVar.V0(true);
        jb9 jb9Var = tsaVar.v0;
        if (jb9Var != null) {
            jb9Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(f73.h).start();
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        zqa zqaVar = this.a.W;
        if (zqaVar != null) {
            zqaVar.a.I7();
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        fsa fsaVar;
        String obj = editTextBoldCursor.getText().toString();
        tsa tsaVar = this.a;
        zqa zqaVar = tsaVar.W;
        if (zqaVar != null) {
            ow1 ow1Var = zqaVar.a;
            t7 t7Var = ow1Var.k0;
            if (t7Var != null) {
                ow1Var.I3 = obj;
                t7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && tsaVar.Z0 == null) {
                ow1 ow1Var2 = zqaVar.a;
                xv1 xv1Var = ow1Var2.vd;
                if (xv1Var != null) {
                    xv1Var.h();
                }
                ow1Var2.H3 = false;
                ow1Var2.r0 = false;
                ow1Var2.Oc(false);
                ow1Var2.rd();
            }
        }
        tsaVar.setSearchItemVisibility(8);
        if (obj.length() == 0 && tsaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        tsaVar.X0 = z;
        tsaVar.post(new bfa(this, (byte) 9));
        int i = tsaVar.n0[0].F;
        if (i == 1) {
            ora oraVar = tsaVar.j0;
            if (oraVar != null) {
                oraVar.G(obj, true);
            }
        } else if (i == 3) {
            ora oraVar2 = tsaVar.l0;
            if (oraVar2 != null) {
                oraVar2.G(obj, true);
            }
        } else if (i == 4) {
            ora oraVar3 = tsaVar.k0;
            if (oraVar3 != null) {
                oraVar3.G(obj, true);
            }
        } else if (i == 7) {
            lra lraVar = tsaVar.m0;
            if (lraVar != null) {
                lraVar.F(obj, true);
            }
        } else if (i == 11 && (fsaVar = tsaVar.V) != null) {
            fsaVar.E(tsaVar.Z0, obj);
        }
    }
}
