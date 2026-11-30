package defpackage;

import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class zu8 implements View.OnClickListener {
    public final byte a;
    public final lv8 b;

    public zu8(lv8 lv8Var, byte b) {
        this.a = b;
        this.b = lv8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lv8 lv8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = lv8Var.e;
                profileActivity.getMessagesController().G3(profileActivity, profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)), null, profileActivity.getClassGuid(), null, false, false);
                return;
            default:
                ProfileActivity profileActivity2 = lv8Var.e;
                profileActivity2.S4 = !profileActivity2.S4;
                if (!profileActivity2.R4) {
                    profileActivity2.R4 = true;
                }
                profileActivity2.i3();
                view.requestLayout();
                profileActivity2.d.g(profileActivity2.P3);
                int i = profileActivity2.r6;
                if (i >= 0) {
                    profileActivity2.c.g1(i, profileActivity2.s6 - profileActivity2.a.getPaddingTop());
                    return;
                }
                return;
        }
    }
}
