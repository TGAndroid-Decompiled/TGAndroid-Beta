package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class yy8 implements qlb {
    public final ProfileActivity a;

    public yy8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final ulb a(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.f0.setRoundRadiusForExpand((int) bm.U1(profileActivity.w2(), 0.0f, profileActivity.l2));
            kz8 kz8Var = profileActivity.f0;
            boolean c0 = bf2.c0(profileActivity.F2);
            if (kz8Var != null && kz8Var.getRootView() != null) {
                float scaleX = ((View) kz8Var.getParent()).getScaleX();
                float f2 = kz8Var.getImageReceiver().N0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                slb slbVar = new slb(kz8Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                kz8Var.getRootView().getLocationOnScreen(iArr);
                bm.s1(kz8Var, (ViewGroup) kz8Var.getRootView(), fArr);
                float f3 = (kz8Var.getImageReceiver().L0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (kz8Var.getImageReceiver().M0 * scaleX) + iArr[1] + fArr[1];
                slbVar.c.set(f3, f4, f3 + f2, f2 + f4);
                slbVar.e = kz8Var.getImageReceiver();
                slbVar.b = f;
                return slbVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void b(long j, j0b j0bVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.Y2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.o2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new sc6(profileActivity, (byte) 16));
        }
        bm.g3(j0bVar, 30L);
    }
}
