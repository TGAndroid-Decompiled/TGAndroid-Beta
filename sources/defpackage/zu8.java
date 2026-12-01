package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class zu8 extends jl {
    public final ProfileActivity V0;

    public zu8(ProfileActivity profileActivity, Context context) {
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
        int f = yn2.f(profileActivity.G5, i, zsb.v0(zsb.y6, profileActivity.A0));
        super.setTextColor(f);
        vw8 vw8Var = profileActivity.F6;
        if (vw8Var != null && vw8Var.c != (p1 = zsb.p1(1.4f, zsb.a(-0.02f, 0.15f, f)))) {
            vw8Var.c = p1;
            vw8Var.invalidateSelf();
        }
    }

    @Override
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        profileActivity.k2();
        f0b f0bVar = profileActivity.T;
        if (f0bVar != null) {
            f0bVar.setTranslationX(f - profileActivity.k2());
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        if (profileActivity.T != null) {
            gl.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        f0b f0bVar = profileActivity.T;
        if (f0bVar != null) {
            f0bVar.setTranslationY(f - gl.M(5.0f));
        }
    }
}
