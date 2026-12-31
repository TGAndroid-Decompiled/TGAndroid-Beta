package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class w28 extends fz3 {
    public final int C1;
    public final g38 D1;

    public w28(g38 g38Var, Context context, do5 do5Var, int i) {
        super(do5Var, context, false, false);
        this.D1 = g38Var;
        this.C1 = i;
    }

    @Override
    public final boolean A0(Runnable runnable) {
        neb nebVar = ((sdb) this.D1).k2;
        Activity activity = nebVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    nebVar.C2 = (w03) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                nebVar.C2 = (w03) runnable;
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    @Override
    public final void g0() {
        this.D1.L0(this.C1);
    }

    @Override
    public final boolean y0(Integer num) {
        c38 c38Var = this.D1.v0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < c38Var.getChildCount(); i2++) {
                if (c38Var.getChildAt(i2) instanceof o89) {
                    i++;
                }
            }
            int f = gg7.w1(this.a).r4.P1.f();
            jy0 jy0Var = this.c;
            if (i >= f && !zhf.h(this.a).p()) {
                String G = rf6.G(gg7.w1(this.a).r4.Q1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    jy0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new j41(jy0Var, this.K0).I(2131624228, rf6.M0(2131748841, null), pm.S2(G, ave.Rc, 0, new xx3(this, (byte) 1), this.K0)).k(true);
                return false;
            } else if (i >= gg7.w1(this.a).r4.Q1.f()) {
                try {
                    jy0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new j41(jy0Var, this.K0).I(2131623982, rf6.M0(2131748614, "LimitReached"), rf6.G(gg7.w1(this.a).r4.Q1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean z0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w28.z0(java.lang.Integer):boolean");
    }
}
