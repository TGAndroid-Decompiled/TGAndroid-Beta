package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class yt8 extends kl {
    public final ProfileActivity V0;

    public yt8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.V0 = profileActivity;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.Z6;
        this.V0.H1();
    }

    @Override
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.V0;
        profileActivity.K5 = i;
        int f = fn2.f(profileActivity.G5, i, xrb.v0(xrb.y6, profileActivity.A0));
        super.setTextColor(f);
        vv8 vv8Var = profileActivity.F6;
        if (vv8Var != null && vv8Var.c != (p1 = xrb.p1(1.4f, xrb.a(-0.02f, 0.15f, f)))) {
            vv8Var.c = p1;
            vv8Var.invalidateSelf();
        }
    }

    @Override
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        profileActivity.k2();
        eza ezaVar = profileActivity.T;
        if (ezaVar != null) {
            ezaVar.setTranslationX(f - profileActivity.k2());
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        if (profileActivity.T != null) {
            hl.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        eza ezaVar = profileActivity.T;
        if (ezaVar != null) {
            ezaVar.setTranslationY(f - hl.M(5.0f));
        }
    }
}
