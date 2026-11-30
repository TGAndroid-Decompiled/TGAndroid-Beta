package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class xt8 extends tw8 {
    public final ProfileActivity t1;

    public xt8(ProfileActivity profileActivity, Context context, long j, a aVar, nt8 nt8Var, wt8 wt8Var, pw8 pw8Var, lw8 lw8Var) {
        super(context, j, aVar, nt8Var, wt8Var, pw8Var, lw8Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.H1();
    }
}
