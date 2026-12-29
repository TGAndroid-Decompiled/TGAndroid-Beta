package defpackage;

import org.telegram.ui.ProfileActivity;
public final class w09 extends hba {
    public final ProfileActivity e;

    public w09(ProfileActivity profileActivity, v09 v09Var) {
        super(v09Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.f6 = null;
    }
}
