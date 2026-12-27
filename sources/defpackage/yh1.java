package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class yh1 implements ts7 {
    public final byte a;
    public final Object b;

    public yh1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        ut8 ut8Var;
        byte b = this.a;
        il ilVar = il.b;
        il ilVar2 = il.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ui1) obj).f1(true);
                return;
            case 1:
                a82 a82Var = (a82) obj;
                t42 t42Var = a82Var.d;
                dl.X(t42Var.Q2, t42Var.k0(), t42Var.f0() + 1, new dt0(a82Var, i, (byte) 1));
                return;
            case 2:
                o75 o75Var = (o75) obj;
                if (i == 0) {
                    ilVar = ilVar2;
                }
                o75Var.A0(hl.j(0L, ilVar), true, false, true);
                o75Var.q1.setText("");
                return;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).y0(true);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (photoViewer.H != null && (ut8Var = photoViewer.i0) != null && i > 0) {
                    x51.F(ut8Var, true).j();
                    return;
                }
                return;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (i == 1) {
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.M1 = (byte) 0;
                    profileActivity.finishFragment();
                    return;
                }
                profileActivity.getNotificationCenter().k(82, Long.valueOf(profileActivity.h1));
                return;
            case 6:
                ldb ldbVar = (ldb) obj;
                if (i == 0) {
                    ilVar = ilVar2;
                }
                ldbVar.t = ilVar;
                ldbVar.a(true);
                return;
            default:
                u3e u3eVar = ((b3e) obj).a;
                if (i == 0) {
                    u3eVar.a1(false);
                    return;
                } else {
                    u3eVar.finishFragment();
                    return;
                }
        }
    }
}
