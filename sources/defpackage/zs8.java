package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class zs8 extends km {
    public final ProfileActivity V0;

    public zs8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.V0 = profileActivity;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.e7;
        this.V0.J1();
    }

    @Override
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.V0;
        profileActivity.P5 = i;
        int f = co2.f(profileActivity.L5, i, brb.v0(brb.y6, profileActivity.A0));
        super.setTextColor(f);
        vu8 vu8Var = profileActivity.K6;
        if (vu8Var != null && vu8Var.c != (p1 = brb.p1(1.4f, brb.a(-0.02f, 0.15f, f)))) {
            vu8Var.c = p1;
            vu8Var.invalidateSelf();
        }
    }

    @Override
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.e7;
        ProfileActivity profileActivity = this.V0;
        profileActivity.m2();
        eya eyaVar = profileActivity.T;
        if (eyaVar != null) {
            eyaVar.setTranslationX(f - profileActivity.m2());
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.e7;
        ProfileActivity profileActivity = this.V0;
        if (profileActivity.T != null) {
            hm.L(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        eya eyaVar = profileActivity.T;
        if (eyaVar != null) {
            eyaVar.setTranslationY(f - hm.L(5.0f));
        }
    }
}
