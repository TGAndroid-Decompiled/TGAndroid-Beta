package defpackage;

import org.telegram.ui.ProfileActivity;
public final class wz8 implements Runnable {
    public final byte a;
    public final ProfileActivity b;

    public wz8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                profileActivity.j3(true);
                return;
            default:
                yv8 yv8Var = profileActivity.O;
                if (yv8Var != null) {
                    yv8Var.f1(14);
                    profileActivity.j3(false);
                    return;
                }
                return;
        }
    }
}
