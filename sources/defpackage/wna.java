package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class wna extends g3a {
    public final bqa J;

    public wna(bqa bqaVar, Context context, e eVar, int i, long j, hvb hvbVar) {
        super(context, eVar, i, j, hvbVar);
        this.J = bqaVar;
    }

    @Override
    public final void b(boolean z) {
        zna znaVar = this.J.L0;
        znaVar.setAlpha(1.0f - this.F);
        znaVar.setPivotX(znaVar.getWidth() / 2.0f);
        znaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        znaVar.setPivotY(pl.M(48.0f));
        znaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(nb9 nb9Var) {
        boolean z;
        koa koaVar;
        boolean z2;
        bqa bqaVar = this.J;
        s7 s7Var = bqaVar.q0;
        if (s7Var == null) {
            return false;
        }
        bqaVar.Z0 = nb9Var;
        String obj = s7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && bqaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        bqaVar.X0 = z;
        bqaVar.E1(false);
        int i = bqaVar.n0[0].F;
        if (i == 11) {
            npa npaVar = bqaVar.V;
            if (npaVar != null) {
                npaVar.E(bqaVar.Z0, obj);
            }
            pl.v1(s7Var.getSearchField());
            return true;
        }
        if (i == 12 && (koaVar = bqaVar.W) != null) {
            iw1 iw1Var = koaVar.a;
            zs1 zs1Var = iw1Var.D1;
            if (zs1Var != null) {
                zs1Var.e(nb9Var, true);
            }
            if (TextUtils.isEmpty(iw1Var.I3) && iw1Var.F3 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            iw1Var.H3 = z2;
            iw1Var.r0 = z2;
            iw1Var.Pc(false);
            iw1Var.rd();
        }
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        super.h(z);
        bqa bqaVar = this.J;
        wna wnaVar = bqaVar.M0;
        if (bqaVar.Y0 && ((bqaVar.getSelectedTab() == 11 || bqaVar.getSelectedTab() == 12) && wnaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        s7 s7Var = bqaVar.p0;
        if (s7Var != null) {
            if (a() && bqaVar.y1.getUserConfig().p()) {
                i2 = 2131232451;
            } else {
                i2 = 2131232510;
            }
            x89 x89Var = s7Var.y;
            if (x89Var != null && s7Var.E != i2) {
                if (z) {
                    s7Var.E = i2;
                    pl.N3(x89Var, i2);
                } else {
                    s7Var.E = i2;
                    x89Var.setImageResource(i2);
                }
            }
        }
        s7 s7Var2 = bqaVar.q0;
        if (s7Var2 != null) {
            if (wnaVar != null && wnaVar.a() && bqaVar.getSelectedTab() == 11) {
                i = 2131745540;
            } else {
                i = 2131745508;
            }
            s7Var2.setSearchFieldHint(ag6.M0(i, null));
        }
    }
}
