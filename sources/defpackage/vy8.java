package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class vy8 implements tm0 {
    public final ProfileActivity a;

    public vy8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final int C0() {
        int C0 = a().C0();
        RectF rectF = ProfileActivity.s7;
        return vo2.f(this.a.f2(), C0, 352321535);
    }

    @Override
    public final int E1() {
        int E1 = a().E1();
        RectF rectF = ProfileActivity.s7;
        return nwb.r1(1.0f - this.a.f2(), E1);
    }

    @Override
    public final float G0() {
        return -1.0f;
    }

    @Override
    public final float I0() {
        return -1.0f;
    }

    @Override
    public final int U() {
        int U = a().U();
        RectF rectF = ProfileActivity.s7;
        return vo2.f(this.a.f2(), U, 553648127);
    }

    @Override
    public final float W() {
        return ((wm0) a()).h;
    }

    @Override
    public final int Z1() {
        wm0 wm0Var = (wm0) a();
        int a = wm0Var.a(wm0Var.e);
        RectF rectF = ProfileActivity.s7;
        return nwb.r1(1.0f - this.a.f2(), a);
    }

    public final tm0 a() {
        ProfileActivity profileActivity = this.a;
        wm0 wm0Var = profileActivity.d6;
        if (wm0Var == null) {
            wm0 l = v2e.l(profileActivity.A0);
            profileActivity.d6 = l;
            return l;
        }
        return wm0Var;
    }

    @Override
    public final float b0() {
        ((wm0) a()).getClass();
        return 0.0f;
    }

    @Override
    public final float f0() {
        return ((wm0) a()).f;
    }

    @Override
    public final float h1() {
        return a().h1();
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final float q1() {
        return 0.0f;
    }

    @Override
    public final int r1() {
        return 0;
    }

    @Override
    public final float t0() {
        return a().t0();
    }
}
