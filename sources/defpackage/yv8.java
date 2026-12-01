package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class yv8 implements mgb {
    public final ProfileActivity a;

    public yv8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final qgb b(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.f0.setRoundRadiusForExpand((int) gl.S1(profileActivity.m2(), 0.0f, profileActivity.l2));
            bv8 bv8Var = profileActivity.f0;
            boolean c0 = ae2.c0(profileActivity.F2);
            if (bv8Var != null && bv8Var.getRootView() != null) {
                float scaleX = ((View) bv8Var.getParent()).getScaleX();
                float f2 = bv8Var.getImageReceiver().N0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                ogb ogbVar = new ogb(bv8Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                bv8Var.getRootView().getLocationOnScreen(iArr);
                gl.q1(bv8Var, (ViewGroup) bv8Var.getRootView(), fArr);
                float f3 = (bv8Var.getImageReceiver().L0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (bv8Var.getImageReceiver().M0 * scaleX) + iArr[1] + fArr[1];
                ogbVar.c.set(f3, f4, f3 + f2, f2 + f4);
                ogbVar.e = bv8Var.getImageReceiver();
                ogbVar.b = f;
                return ogbVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void c(long j, ova ovaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.N2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.d2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new b96(profileActivity, (byte) 15));
        }
        gl.e3(ovaVar, 30L);
    }
}
