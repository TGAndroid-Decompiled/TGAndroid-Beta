package defpackage;

import org.telegram.ui.ProfileActivity;
public final class vv8 extends h5a {
    public final ProfileActivity e;

    public vv8(ProfileActivity profileActivity, uv8 uv8Var) {
        super(uv8Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.f6 = null;
    }
}
