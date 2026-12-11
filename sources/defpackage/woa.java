package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class woa extends d4a {
    public final era J;

    public woa(era eraVar, Context context, e eVar, int i, long j, ewb ewbVar) {
        super(context, eVar, i, j, ewbVar);
        this.J = eraVar;
    }

    @Override
    public final void b(boolean z) {
        zoa zoaVar = this.J.L0;
        zoaVar.setAlpha(1.0f - this.F);
        zoaVar.setPivotX(zoaVar.getWidth() / 2.0f);
        zoaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        zoaVar.setPivotY(am.M(48.0f));
        zoaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(sc9 sc9Var) {
        boolean z;
        kpa kpaVar;
        boolean z2;
        era eraVar = this.J;
        t7 t7Var = eraVar.q0;
        if (t7Var == null) {
            return false;
        }
        eraVar.Z0 = sc9Var;
        String obj = t7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && eraVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        eraVar.X0 = z;
        eraVar.E1(false);
        int i = eraVar.n0[0].F;
        if (i == 11) {
            qqa qqaVar = eraVar.V;
            if (qqaVar != null) {
                qqaVar.E(eraVar.Z0, obj);
            }
            am.w1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (kpaVar = eraVar.W) != null) {
            ow1 ow1Var = kpaVar.a;
            ht1 ht1Var = ow1Var.D1;
            if (ht1Var != null) {
                ht1Var.e(sc9Var, true);
            }
            if (TextUtils.isEmpty(ow1Var.I3) && ow1Var.F3 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            ow1Var.H3 = z2;
            ow1Var.r0 = z2;
            ow1Var.Rc(false);
            ow1Var.td();
        }
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        super.h(z);
        era eraVar = this.J;
        woa woaVar = eraVar.M0;
        if (eraVar.Y0 && ((eraVar.getSelectedTab() == 11 || eraVar.getSelectedTab() == 12) && woaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        t7 t7Var = eraVar.p0;
        if (t7Var != null) {
            if (a() && eraVar.y1.getUserConfig().p()) {
                i2 = 2131232453;
            } else {
                i2 = 2131232512;
            }
            ca9 ca9Var = t7Var.y;
            if (ca9Var != null && t7Var.E != i2) {
                if (z) {
                    t7Var.E = i2;
                    am.O3(ca9Var, i2);
                } else {
                    t7Var.E = i2;
                    ca9Var.setImageResource(i2);
                }
            }
        }
        t7 t7Var2 = eraVar.q0;
        if (t7Var2 != null) {
            if (woaVar != null && woaVar.a() && eraVar.getSelectedTab() == 11) {
                i = 2131745524;
            } else {
                i = 2131745492;
            }
            t7Var2.setSearchFieldHint(jh6.M0(i, null));
        }
    }
}
