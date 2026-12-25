package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class wya extends uda {
    public final a1b M;

    public wya(a1b a1bVar, Context context, e eVar, int i, long j, z6c z6cVar) {
        super(context, eVar, i, j, z6cVar);
        this.M = a1bVar;
    }

    @Override
    public final void b(boolean z) {
        yya yyaVar = this.M.z0;
        yyaVar.setAlpha(1.0f - this.I);
        yyaVar.setPivotX(yyaVar.getWidth() / 2.0f);
        yyaVar.setScaleX(((1.0f - this.I) * 0.2f) + 0.8f);
        yyaVar.setPivotY(cn.M(48.0f));
        yyaVar.setScaleY(((1.0f - this.I) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(pl9 pl9Var) {
        boolean z;
        iza izaVar;
        boolean z2;
        a1b a1bVar = this.M;
        t7 t7Var = a1bVar.e0;
        if (t7Var == null) {
            return false;
        }
        a1bVar.N0 = pl9Var;
        String obj = t7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && a1bVar.N0 == null) {
            z = false;
        } else {
            z = true;
        }
        a1bVar.L0 = z;
        a1bVar.D1(false);
        int i = a1bVar.b0[0].y;
        if (i == 11) {
            m0b m0bVar = a1bVar.L;
            if (m0bVar != null) {
                m0bVar.E(a1bVar.N0, obj);
            }
            cn.x1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (izaVar = a1bVar.M) != null) {
            ey1 ey1Var = izaVar.a;
            uu1 uu1Var = ey1Var.H1;
            if (uu1Var != null) {
                uu1Var.e(pl9Var, true);
            }
            if (TextUtils.isEmpty(ey1Var.M3) && ey1Var.J3 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            ey1Var.L3 = z2;
            ey1Var.v0 = z2;
            ey1Var.cd(false);
            ey1Var.Fd();
        }
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        super.h(z);
        a1b a1bVar = this.M;
        wya wyaVar = a1bVar.A0;
        if (a1bVar.M0 && ((a1bVar.getSelectedTab() == 11 || a1bVar.getSelectedTab() == 12) && wyaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        t7 t7Var = a1bVar.d0;
        if (t7Var != null) {
            if (a() && a1bVar.k1.getUserConfig().p()) {
                i2 = 2131232458;
            } else {
                i2 = 2131232517;
            }
            yi9 yi9Var = t7Var.y;
            if (yi9Var != null && t7Var.H != i2) {
                if (z) {
                    t7Var.H = i2;
                    cn.P3(yi9Var, i2);
                } else {
                    t7Var.H = i2;
                    yi9Var.setImageResource(i2);
                }
            }
        }
        t7 t7Var2 = a1bVar.e0;
        if (t7Var2 != null) {
            if (wyaVar != null && wyaVar.a() && a1bVar.getSelectedTab() == 11) {
                i = 2131745430;
            } else {
                i = 2131745398;
            }
            t7Var2.setSearchFieldHint(uo6.M0(i, null));
        }
    }
}
