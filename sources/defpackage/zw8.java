package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class zw8 extends wz8 {
    public final ProfileActivity t1;

    public zw8(ProfileActivity profileActivity, Context context, long j, a aVar, pw8 pw8Var, yw8 yw8Var, sz8 sz8Var, oz8 oz8Var) {
        super(context, j, aVar, pw8Var, yw8Var, sz8Var, oz8Var);
        this.t1 = profileActivity;
    }

    @Override
    public final void setCustomAvatarProgress(float f) {
        ProfileActivity profileActivity = this.t1;
        profileActivity.t5 = f;
        profileActivity.I1();
    }
}
