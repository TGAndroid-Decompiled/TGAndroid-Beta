package defpackage;

import org.telegram.ui.ProfileActivity;
public final class z79 extends oja {
    public final ProfileActivity e;

    public z79(ProfileActivity profileActivity, y79 y79Var) {
        super(y79Var);
        this.e = profileActivity;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.e.f6 = null;
    }
}
