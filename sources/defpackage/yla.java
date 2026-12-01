package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class yla extends j1a {
    public final eoa J;

    public yla(eoa eoaVar, Context context, e eVar, int i, long j, ysb ysbVar) {
        super(context, eVar, i, j, ysbVar);
        this.J = eoaVar;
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
    public final boolean f(m99 m99Var) {
        boolean z;
        mma mmaVar;
        boolean z2;
        eoa eoaVar = this.J;
        r7 r7Var = eoaVar.q0;
        if (r7Var == null) {
            return false;
        }
        eoaVar.Z0 = m99Var;
        String obj = r7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && eoaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        eoaVar.X0 = z;
        eoaVar.z1(false);
        int i = eoaVar.n0[0].F;
        if (i == 11) {
            qna qnaVar = eoaVar.V;
            if (qnaVar != null) {
                qnaVar.E(eoaVar.Z0, obj);
            }
            gl.u1(r7Var.getSearchField());
            return true;
        }
        if (i == 12 && (mmaVar = eoaVar.W) != null) {
            vv1 vv1Var = mmaVar.a;
            ms1 ms1Var = vv1Var.D1;
            if (ms1Var != null) {
                ms1Var.e(m99Var, true);
            }
            if (TextUtils.isEmpty(vv1Var.I3) && vv1Var.F3 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            vv1Var.H3 = z2;
            vv1Var.r0 = z2;
            vv1Var.Nc(false);
            vv1Var.od();
        }
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        super.h(z);
        eoa eoaVar = this.J;
        yla ylaVar = eoaVar.M0;
        if (eoaVar.Y0 && ((eoaVar.getSelectedTab() == 11 || eoaVar.getSelectedTab() == 12) && ylaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        r7 r7Var = eoaVar.p0;
        if (r7Var != null) {
            if (a() && eoaVar.y1.getUserConfig().p()) {
                i2 = 2131232451;
            } else {
                i2 = 2131232505;
            }
            u69 u69Var = r7Var.y;
            if (u69Var != null && r7Var.E != i2) {
                if (z) {
                    r7Var.E = i2;
                    gl.M3(u69Var, i2);
                } else {
                    r7Var.E = i2;
                    u69Var.setImageResource(i2);
                }
            }
        }
        r7 r7Var2 = eoaVar.q0;
        if (r7Var2 != null) {
            if (ylaVar != null && ylaVar.a() && eoaVar.getSelectedTab() == 11) {
                i = 2131745588;
            } else {
                i = 2131745556;
            }
            r7Var2.setSearchFieldHint(ve6.M0(i, null));
        }
    }
}
