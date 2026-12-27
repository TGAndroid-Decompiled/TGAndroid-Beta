package defpackage;

import org.telegram.ui.ProfileActivity;
public final class w79 extends gja {
    public final ProfileActivity e;

    public w79(ProfileActivity profileActivity, v79 v79Var) {
        super(v79Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.f6 = null;
    }
}
