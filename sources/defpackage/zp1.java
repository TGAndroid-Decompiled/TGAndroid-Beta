package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zp1 implements Runnable {
    public final byte a;
    public final zv1 b;

    public zp1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void run() {
        ns1 ns1Var;
        bd2 bd2Var;
        s67 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.W4();
                return;
            case 1:
                if (!e.hasSheets(zv1Var) && (ns1Var = zv1Var.a0) != null) {
                    ns1Var.setFieldFocused(true);
                    zv1Var.a0.q1();
                    return;
                }
                return;
            case 2:
                zv1Var.Ed();
                zv1Var.O7();
                hm.d0(zv1Var.A0, new gm1(zv1Var, (byte) 4));
                zv1Var.G5();
                es1 es1Var = zv1Var.m3;
                if (es1Var != null) {
                    es1Var.setTranslationX(zv1Var.o7() / 2.0f);
                }
                ds1 ds1Var = zv1Var.n3;
                if (ds1Var != null) {
                    ds1Var.setTranslationX(zv1Var.o7() / 2.0f);
                }
                FrameLayout frameLayout = zv1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(zv1Var.o7() / 2.0f);
                }
                zv1Var.e5();
                zv1Var.F5();
                return;
            case 3:
                y0c f0 = y0c.f0(-zv1Var.l6, 0L);
                f0.E = zv1Var;
                zv1Var.presentFragment(f0);
                return;
            case 4:
                zv1Var.Ic(true);
                return;
            case 5:
                int i = zv1.Dd;
                zv1Var.l5();
                return;
            case 6:
                int i2 = zv1.Dd;
                if (zv1Var.O1 == null) {
                    bd2 bd2Var2 = null;
                    for (int childCount = zv1Var.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = zv1Var.A0.getChildAt(childCount);
                        if ((childAt instanceof bd2) && (primaryMessageObject = (bd2Var = (bd2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            bd2Var2 = bd2Var;
                        }
                    }
                    zv1Var.Wb(bd2Var2);
                    return;
                }
                return;
            case 7:
                int i3 = zv1.Dd;
                zv1Var.hb();
                return;
            default:
                if (zv1Var.getParentLayout() != null) {
                    u2c.M0(zv1Var);
                    return;
                }
                return;
        }
    }
}
