package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class wy8 implements olb {
    public final ProfileActivity a;

    public wy8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final slb a(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.f0.setRoundRadiusForExpand((int) bm.U1(profileActivity.w2(), 0.0f, profileActivity.l2));
            iz8 iz8Var = profileActivity.f0;
            boolean c0 = bf2.c0(profileActivity.F2);
            if (iz8Var != null && iz8Var.getRootView() != null) {
                float scaleX = ((View) iz8Var.getParent()).getScaleX();
                float f2 = iz8Var.getImageReceiver().N0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                qlb qlbVar = new qlb(iz8Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                iz8Var.getRootView().getLocationOnScreen(iArr);
                bm.s1(iz8Var, (ViewGroup) iz8Var.getRootView(), fArr);
                float f3 = (iz8Var.getImageReceiver().L0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (iz8Var.getImageReceiver().M0 * scaleX) + iArr[1] + fArr[1];
                qlbVar.c.set(f3, f4, f3 + f2, f2 + f4);
                qlbVar.e = iz8Var.getImageReceiver();
                qlbVar.b = f;
                return qlbVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void b(long j, h0b h0bVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.Y2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.o2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new qc6(profileActivity, (byte) 16));
        }
        bm.g3(h0bVar, 30L);
    }
}
