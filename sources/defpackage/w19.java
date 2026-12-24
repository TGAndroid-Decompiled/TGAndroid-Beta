package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class w19 implements pnb {
    public final ProfileActivity a;

    public w19(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final tnb a(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.f0.setRoundRadiusForExpand((int) bm.V1(profileActivity.u2(), 0.0f, profileActivity.l2));
            z09 z09Var = profileActivity.f0;
            boolean c0 = bf2.c0(profileActivity.F2);
            if (z09Var != null && z09Var.getRootView() != null) {
                float scaleX = ((View) z09Var.getParent()).getScaleX();
                float f2 = z09Var.getImageReceiver().N0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                rnb rnbVar = new rnb(z09Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                z09Var.getRootView().getLocationOnScreen(iArr);
                bm.t1(z09Var, (ViewGroup) z09Var.getRootView(), fArr);
                float f3 = (z09Var.getImageReceiver().L0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (z09Var.getImageReceiver().M0 * scaleX) + iArr[1] + fArr[1];
                rnbVar.c.set(f3, f4, f3 + f2, f2 + f4);
                rnbVar.e = z09Var.getImageReceiver();
                rnbVar.b = f;
                return rnbVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void b(long j, fr9 fr9Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.a3());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.j2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new ed6(profileActivity, (byte) 16));
        }
        bm.h3(fr9Var, 30L);
    }
}
