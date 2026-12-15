package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;
public final class vy8 implements llb {
    public final ProfileActivity a;

    public vy8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final plb a(long j) {
        float f;
        ProfileActivity profileActivity = this.a;
        if (j == profileActivity.a()) {
            profileActivity.f0.setRoundRadiusForExpand((int) bm.U1(profileActivity.w2(), 0.0f, profileActivity.l2));
            hz8 hz8Var = profileActivity.f0;
            boolean c0 = bf2.c0(profileActivity.F2);
            if (hz8Var != null && hz8Var.getRootView() != null) {
                float scaleX = ((View) hz8Var.getParent()).getScaleX();
                float f2 = hz8Var.getImageReceiver().N0 * scaleX;
                if (c0) {
                    f = 0.32f * f2;
                } else {
                    f = f2;
                }
                nlb nlbVar = new nlb(hz8Var, (byte) 0);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                hz8Var.getRootView().getLocationOnScreen(iArr);
                bm.s1(hz8Var, (ViewGroup) hz8Var.getRootView(), fArr);
                float f3 = (hz8Var.getImageReceiver().L0 * scaleX) + iArr[0] + fArr[0];
                float f4 = (hz8Var.getImageReceiver().M0 * scaleX) + iArr[1] + fArr[1];
                nlbVar.c.set(f3, f4, f3 + f2, f2 + f4);
                nlbVar.e = hz8Var.getImageReceiver();
                nlbVar.b = f;
                return nlbVar;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void b(long j, g0b g0bVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.Y2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.o2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new pc6(profileActivity, (byte) 16));
        }
        bm.g3(g0bVar, 30L);
    }
}
