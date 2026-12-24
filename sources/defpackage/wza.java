package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class wza extends uea {
    public final a2b M;

    public wza(a2b a2bVar, Context context, e eVar, int i, long j, h8c h8cVar) {
        super(context, eVar, i, j, h8cVar);
        this.M = a2bVar;
    }

    @Override
    public final void b(boolean z) {
        yza yzaVar = this.M.z0;
        yzaVar.setAlpha(1.0f - this.I);
        yzaVar.setPivotX(yzaVar.getWidth() / 2.0f);
        yzaVar.setScaleX(((1.0f - this.I) * 0.2f) + 0.8f);
        yzaVar.setPivotY(cn.M(48.0f));
        yzaVar.setScaleY(((1.0f - this.I) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(pm9 pm9Var) {
        boolean z;
        i0b i0bVar;
        boolean z2;
        a2b a2bVar = this.M;
        t7 t7Var = a2bVar.e0;
        if (t7Var == null) {
            return false;
        }
        a2bVar.N0 = pm9Var;
        String obj = t7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && a2bVar.N0 == null) {
            z = false;
        } else {
            z = true;
        }
        a2bVar.L0 = z;
        a2bVar.D1(false);
        int i = a2bVar.b0[0].y;
        if (i == 11) {
            m1b m1bVar = a2bVar.L;
            if (m1bVar != null) {
                m1bVar.E(a2bVar.N0, obj);
            }
            cn.x1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (i0bVar = a2bVar.M) != null) {
            gy1 gy1Var = i0bVar.a;
            wu1 wu1Var = gy1Var.H1;
            if (wu1Var != null) {
                wu1Var.e(pm9Var, true);
            }
            if (TextUtils.isEmpty(gy1Var.M3) && gy1Var.J3 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            gy1Var.L3 = z2;
            gy1Var.v0 = z2;
            gy1Var.bd(false);
            gy1Var.Ed();
        }
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        super.h(z);
        a2b a2bVar = this.M;
        wza wzaVar = a2bVar.A0;
        if (a2bVar.M0 && ((a2bVar.getSelectedTab() == 11 || a2bVar.getSelectedTab() == 12) && wzaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        t7 t7Var = a2bVar.d0;
        if (t7Var != null) {
            if (a() && a2bVar.k1.getUserConfig().p()) {
                i2 = 2131232458;
            } else {
                i2 = 2131232517;
            }
            yj9 yj9Var = t7Var.y;
            if (yj9Var != null && t7Var.H != i2) {
                if (z) {
                    t7Var.H = i2;
                    cn.P3(yj9Var, i2);
                } else {
                    t7Var.H = i2;
                    yj9Var.setImageResource(i2);
                }
            }
        }
        t7 t7Var2 = a2bVar.e0;
        if (t7Var2 != null) {
            if (wzaVar != null && wzaVar.a() && a2bVar.getSelectedTab() == 11) {
                i = 2131745427;
            } else {
                i = 2131745395;
            }
            t7Var2.setSearchFieldHint(xo6.M0(i, null));
        }
    }
}
