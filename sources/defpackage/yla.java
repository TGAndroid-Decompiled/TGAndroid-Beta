package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class yla extends k1a {
    public final foa J;

    public yla(foa foaVar, Context context, e eVar, int i, long j, atb atbVar) {
        super(context, eVar, i, j, atbVar);
        this.J = foaVar;
    }

    @Override
    public final void b(boolean z) {
        bma bmaVar = this.J.L0;
        bmaVar.setAlpha(1.0f - this.F);
        bmaVar.setPivotX(bmaVar.getWidth() / 2.0f);
        bmaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        bmaVar.setPivotY(gl.M(48.0f));
        bmaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(o99 o99Var) {
        boolean z;
        mma mmaVar;
        boolean z2;
        foa foaVar = this.J;
        r7 r7Var = foaVar.q0;
        if (r7Var == null) {
            return false;
        }
        foaVar.Z0 = o99Var;
        String obj = r7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && foaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        foaVar.X0 = z;
        foaVar.z1(false);
        int i = foaVar.n0[0].F;
        if (i == 11) {
            rna rnaVar = foaVar.V;
            if (rnaVar != null) {
                rnaVar.E(foaVar.Z0, obj);
            }
            gl.u1(r7Var.getSearchField());
            return true;
        }
        if (i == 12 && (mmaVar = foaVar.W) != null) {
            vv1 vv1Var = mmaVar.a;
            ms1 ms1Var = vv1Var.D1;
            if (ms1Var != null) {
                ms1Var.e(o99Var, true);
            }
            if (TextUtils.isEmpty(vv1Var.I3) && vv1Var.F3 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            vv1Var.H3 = z2;
            vv1Var.r0 = z2;
            vv1Var.Oc(false);
            vv1Var.pd();
        }
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        super.h(z);
        foa foaVar = this.J;
        yla ylaVar = foaVar.M0;
        if (foaVar.Y0 && ((foaVar.getSelectedTab() == 11 || foaVar.getSelectedTab() == 12) && ylaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        r7 r7Var = foaVar.p0;
        if (r7Var != null) {
            if (a() && foaVar.y1.getUserConfig().p()) {
                i2 = 2131232451;
            } else {
                i2 = 2131232506;
            }
            w69 w69Var = r7Var.y;
            if (w69Var != null && r7Var.E != i2) {
                if (z) {
                    r7Var.E = i2;
                    gl.M3(w69Var, i2);
                } else {
                    r7Var.E = i2;
                    w69Var.setImageResource(i2);
                }
            }
        }
        r7 r7Var2 = foaVar.q0;
        if (r7Var2 != null) {
            if (ylaVar != null && ylaVar.a() && foaVar.getSelectedTab() == 11) {
                i = 2131745586;
            } else {
                i = 2131745554;
            }
            r7Var2.setSearchFieldHint(ue6.M0(i, null));
        }
    }
}
