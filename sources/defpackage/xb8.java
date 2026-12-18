package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class xb8 extends v24 {
    public final int C1;
    public final ic8 D1;

    public xb8(ic8 ic8Var, Context context, yv5 yv5Var, int i) {
        super(yv5Var, context, false, false);
        this.D1 = ic8Var;
        this.C1 = i;
    }

    @Override
    public final boolean A0(Runnable runnable) {
        qtb qtbVar = ((vsb) this.D1).i2;
        Activity activity = qtbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    qtbVar.C2 = (k43) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                qtbVar.C2 = (k43) runnable;
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    @Override
    public final void f0() {
        this.D1.L0(this.C1);
    }

    @Override
    public final boolean x0(Integer num) {
        dc8 dc8Var = this.D1.v0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < dc8Var.getChildCount(); i2++) {
                if (dc8Var.getChildAt(i2) instanceof tj9) {
                    i++;
                }
            }
            int f = ep7.s1(this.a).q4.H1.f();
            az0 az0Var = this.c;
            if (i >= f && !ztc.h(this.a).p()) {
                String G = on6.G(ep7.s1(this.a).q4.I1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    az0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new d51(az0Var, this.K0).I(2131624227, on6.M0(2131748884, null), cm.Q2(G, j6c.Rc, 0, new pi3(this, (byte) 29), this.K0)).k(true);
                return false;
            } else if (i >= ep7.s1(this.a).q4.I1.f()) {
                try {
                    az0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new d51(az0Var, this.K0).I(2131623982, on6.M0(2131748660, "LimitReached"), on6.G(ep7.s1(this.a).q4.I1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean y0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb8.y0(java.lang.Integer):boolean");
    }
}
