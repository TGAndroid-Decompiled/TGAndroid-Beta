package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class xv8 implements lgb {
    public final ProfileActivity a;

    public xv8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final pgb b(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.f0.setRoundRadiusForExpand((int) gl.S1(profileActivity.l2(), 0.0f, profileActivity.l2));
            av8 av8Var = profileActivity.f0;
            boolean c0 = ae2.c0(profileActivity.F2);
            if (av8Var != null && av8Var.getRootView() != null) {
                float scaleX = ((View) av8Var.getParent()).getScaleX();
                float f2 = av8Var.getImageReceiver().N0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                ngb ngbVar = new ngb(av8Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                av8Var.getRootView().getLocationOnScreen(iArr);
                gl.q1(av8Var, (ViewGroup) av8Var.getRootView(), fArr);
                float f3 = (av8Var.getImageReceiver().L0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (av8Var.getImageReceiver().M0 * scaleX) + iArr[1] + fArr[1];
                ngbVar.c.set(f3, f4, f3 + f2, f2 + f4);
                ngbVar.e = av8Var.getImageReceiver();
                ngbVar.b = f;
                return ngbVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void c(long j, nva nvaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.M2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.c2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new c96(profileActivity, (byte) 15));
        }
        gl.e3(nvaVar, 30L);
    }
}
