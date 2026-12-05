package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class y28 extends ez3 {
    public final j38 A1;
    public final int z1;

    public y28(j38 j38Var, Context context, xo5 xo5Var, int i) {
        super(xo5Var, context, false, false);
        this.A1 = j38Var;
        this.z1 = i;
    }

    @Override
    public final boolean A0(Runnable runnable) {
        bjb bjbVar = ((fib) this.A1).y2;
        Activity activity = bjbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    bjbVar.z2 = (en3) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                bjbVar.z2 = (en3) runnable;
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    @Override
    public final void g0() {
        this.A1.S0(this.z1);
    }

    @Override
    public final boolean y0(Integer num) {
        e38 e38Var = this.A1.L0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < e38Var.getChildCount(); i2++) {
                if (e38Var.getChildAt(i2) instanceof ka9) {
                    i++;
                }
            }
            int f = kh7.s1(this.a).n4.I1.f();
            cy0 cy0Var = this.c;
            if (i >= f && !nic.h(this.a).p()) {
                String G = ag6.G(kh7.s1(this.a).n4.J1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    cy0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new c41(cy0Var, this.H0).I(2131624213, ag6.M0(2131748945, null), pl.P2(G, lvb.Xc, 0, new zx3(this, (byte) 0), this.H0)).k(true);
                return false;
            } else if (i >= kh7.s1(this.a).n4.J1.f()) {
                try {
                    cy0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new c41(cy0Var, this.H0).I(2131623982, ag6.M0(2131748721, "LimitReached"), ag6.G(kh7.s1(this.a).n4.J1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean z0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y28.z0(java.lang.Integer):boolean");
    }
}
