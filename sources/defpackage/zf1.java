package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class zf1 implements hh7 {
    public final byte a;
    public final Object b;

    public zf1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        kf8 kf8Var;
        byte b = this.a;
        pk pkVar = pk.b;
        pk pkVar2 = pk.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wg1) obj).X0(true);
                return;
            case 1:
                t52 t52Var = (t52) obj;
                o22 o22Var = t52Var.b;
                jk.X(o22Var.G3, o22Var.W0(), o22Var.S0() + 1, new jr0(t52Var, i, (byte) 1));
                return;
            case 2:
                hy4 hy4Var = (hy4) obj;
                if (i == 0) {
                    pkVar = pkVar2;
                }
                hy4Var.F0(ok.j(0L, pkVar), true, false, true);
                hy4Var.r1.setText("");
                return;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).q0(true);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.E != null && (kf8Var = photoViewer.f0) != null && i > 0) {
                    d41.F(kf8Var, true).j();
                    return;
                }
                return;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.e7;
                if (i == 1) {
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.J1 = (byte) 0;
                    profileActivity.finishFragment();
                    return;
                }
                profileActivity.getNotificationCenter().k(80, Long.valueOf(profileActivity.e1));
                return;
            case 6:
                xwa xwaVar = (xwa) obj;
                if (i == 0) {
                    pkVar = pkVar2;
                }
                xwaVar.t = pkVar;
                xwaVar.a(true);
                return;
            default:
                u2c u2cVar = ((a2c) obj).a;
                if (i == 0) {
                    u2cVar.S0(false);
                    return;
                } else {
                    u2cVar.finishFragment();
                    return;
                }
        }
    }
}
