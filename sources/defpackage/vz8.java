package defpackage;

import org.telegram.ui.ProfileActivity;
public final class vz8 extends eaa {
    public final ProfileActivity e;

    public vz8(ProfileActivity profileActivity, uz8 uz8Var) {
        super(uz8Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.k6 = null;
    }
}
