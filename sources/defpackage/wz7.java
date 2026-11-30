package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class wz7 extends lx3 {
    public final int D1;
    public final h08 E1;

    public wz7(h08 h08Var, Context context, xm5 xm5Var, int i) {
        super(xm5Var, context, false, false);
        this.E1 = h08Var;
        this.D1 = i;
    }

    @Override
    public final boolean E0(Integer num) {
        c08 c08Var = this.E1.H0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < c08Var.getChildCount(); i2++) {
                if (c08Var.getChildAt(i2) instanceof g79) {
                    i++;
                }
            }
            int f = ef7.s1(this.a).l4.G1.f();
            ex0 ex0Var = this.c;
            if (i >= f && !wec.h(this.a).p()) {
                String G = xd6.G(ef7.s1(this.a).l4.H1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    ex0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new e31(ex0Var, this.J0).I(2131624213, xd6.M0(2131748945, null), hl.O2(G, xrb.Xc, 0, new lh3(this, (byte) 28), this.J0)).k(true);
                return false;
            } else if (i >= ef7.s1(this.a).l4.H1.f()) {
                try {
                    ex0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new e31(ex0Var, this.J0).I(2131623982, xd6.M0(2131748724, "LimitReached"), xd6.G(ef7.s1(this.a).l4.H1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean F0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz7.F0(java.lang.Integer):boolean");
    }

    @Override
    public final boolean G0(Runnable runnable) {
        qfb qfbVar = ((ueb) this.E1).u2;
        Activity activity = qfbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    qfbVar.z2 = (tl3) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                qfbVar.z2 = (tl3) runnable;
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    @Override
    public final void l0() {
        this.E1.Q0(this.D1);
    }
}
