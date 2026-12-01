package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
public final class x08 extends iy3 {
    public final i18 A1;
    public final int z1;

    public x08(i18 i18Var, Context context, un5 un5Var, int i) {
        super(un5Var, context, false, false);
        this.A1 = i18Var;
        this.z1 = i;
    }

    @Override
    public final boolean A0(Runnable runnable) {
        rgb rgbVar = ((vfb) this.A1).u2;
        Activity activity = rgbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 115);
                    rgbVar.z2 = (lm3) runnable;
                    return false;
                }
                return true;
            } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 115);
                rgbVar.z2 = (lm3) runnable;
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    @Override
    public final void g0() {
        this.A1.Q0(this.z1);
    }

    @Override
    public final boolean y0(Integer num) {
        d18 d18Var = this.A1.H0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < d18Var.getChildCount(); i2++) {
                if (d18Var.getChildAt(i2) instanceof g89) {
                    i++;
                }
            }
            int f = fg7.s1(this.a).l4.G1.f();
            px0 px0Var = this.c;
            if (i >= f && !yfc.h(this.a).p()) {
                String G = ue6.G(fg7.s1(this.a).l4.H1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    px0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new p31(px0Var, this.H0).I(2131624213, ue6.M0(2131748945, null), gl.O2(G, zsb.Xc, 0, new zw3(this, (byte) 1), this.H0)).k(true);
                return false;
            } else if (i >= fg7.s1(this.a).l4.H1.f()) {
                try {
                    px0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new p31(px0Var, this.H0).I(2131623982, ue6.M0(2131748724, "LimitReached"), ue6.G(fg7.s1(this.a).l4.H1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean z0(java.lang.Integer r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x08.z0(java.lang.Integer):boolean");
    }
}
