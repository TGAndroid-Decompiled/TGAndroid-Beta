package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class yu8 extends tx8 {
    public final ProfileActivity t1;

    public yu8(ProfileActivity profileActivity, Context context, long j, a aVar, ou8 ou8Var, xu8 xu8Var, px8 px8Var, lx8 lx8Var) {
        super(context, j, aVar, ou8Var, xu8Var, px8Var, lx8Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.H1();
    }
}
