package defpackage;

import android.location.Location;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class wg5 implements id9, ch6 {
    public final ah5 a;

    public wg5(ah5 ah5Var) {
        this.a = ah5Var;
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ah5 ah5Var = this.a;
        Location location = ah5Var.V;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        ah5Var.U = messageMedia.address;
    }

    @Override
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        boolean z = view instanceof bub;
        ah5 ah5Var = this.a;
        if (z) {
            if (pl.J1(ah5Var)) {
                gh6 gh6Var = new gh6(4);
                gh6Var.m0 = 0L;
                gh6Var.M0 = new wg5(ah5Var);
                ah5Var.presentFragment(gh6Var);
            } else {
                return;
            }
        }
        if ((view instanceof dsb) && ah5Var.Q != 5) {
            n8 n8Var = ah5Var.x;
            if (n8Var == null || !n8Var.isShowing()) {
                y70 y70Var = new y70(ah5Var.getParentActivity(), null, new qj4(ah5Var, (byte) 7), true, 1, null);
                y70Var.u(ah5Var.X);
                n8 n8Var2 = new n8((ActionBarPopupWindow$ActionBarPopupWindowLayout) y70Var.b, -2, -2);
                ah5Var.x = n8Var2;
                n8Var2.e = true;
                n8Var2.c = (short) 220;
                n8Var2.setOutsideTouchable(true);
                ah5Var.x.setClippingEnabled(true);
                ah5Var.x.setAnimationStyle(2131755192);
                ah5Var.x.setFocusable(true);
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) y70Var.b).measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE));
                ah5Var.x.setInputMethodMode(2);
                ah5Var.x.getContentView().setFocusableInTouchMode(true);
                ah5Var.x.showAtLocation(ah5Var.getFragmentView(), 0, (int) (view.getX() + f), (int) ((((ActionBarPopupWindow$ActionBarPopupWindowLayout) y70Var.b).getMeasuredHeight() / 2.0f) + view.getY() + f2));
                ah5Var.x.b();
            }
        }
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
