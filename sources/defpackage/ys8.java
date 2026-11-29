package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class ys8 extends tv8 {
    public final ProfileActivity t1;

    public ys8(ProfileActivity profileActivity, Context context, long j, a aVar, os8 os8Var, xs8 xs8Var, pv8 pv8Var, lv8 lv8Var) {
        super(context, j, aVar, os8Var, xs8Var, pv8Var, lv8Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.y5 = f;
        profileActivity.J1();
    }
}
