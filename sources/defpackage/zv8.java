package defpackage;

import org.telegram.ui.ProfileActivity;
public final class zv8 extends n6a {
    public final ProfileActivity e;

    public zv8(ProfileActivity profileActivity, yv8 yv8Var) {
        super(yv8Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.T5 = null;
    }
}
