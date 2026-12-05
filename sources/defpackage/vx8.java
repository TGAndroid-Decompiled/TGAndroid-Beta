package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class vx8 implements sib {
    public final ProfileActivity a;

    public vx8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final wib a(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.f0.setRoundRadiusForExpand((int) pl.T1(profileActivity.m2(), 0.0f, profileActivity.l2));
            yw8 yw8Var = profileActivity.f0;
            boolean c0 = ne2.c0(profileActivity.F2);
            if (yw8Var != null && yw8Var.getRootView() != null) {
                float scaleX = ((View) yw8Var.getParent()).getScaleX();
                float f2 = yw8Var.getImageReceiver().N0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                uib uibVar = new uib(yw8Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                yw8Var.getRootView().getLocationOnScreen(iArr);
                pl.r1(yw8Var, (ViewGroup) yw8Var.getRootView(), fArr);
                float f3 = (yw8Var.getImageReceiver().L0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (yw8Var.getImageReceiver().M0 * scaleX) + iArr[1] + fArr[1];
                uibVar.c.set(f3, f4, f3 + f2, f2 + f4);
                uibVar.e = yw8Var.getImageReceiver();
                uibVar.b = f;
                return uibVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void b(long j, uxa uxaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.N2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.d2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new ha6(profileActivity, (byte) 16));
        }
        pl.f3(uxaVar, 30L);
    }
}
