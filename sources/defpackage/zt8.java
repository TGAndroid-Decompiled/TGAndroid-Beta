package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class zt8 implements View.OnClickListener {
    public final byte a;
    public final lu8 b;

    public zt8(lu8 lu8Var, byte b) {
        this.a = b;
        this.b = lu8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lu8 lu8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = lu8Var.e;
                RectF rectF = ProfileActivity.e7;
                profileActivity.c3();
                return;
            case 1:
                ProfileActivity profileActivity2 = lu8Var.e;
                profileActivity2.getMessagesController().H3(profileActivity2, profileActivity2.getMessagesController().Y1(Long.valueOf(profileActivity2.e1)), null, profileActivity2.getClassGuid(), null, false, false);
                return;
            default:
                ProfileActivity profileActivity3 = lu8Var.e;
                profileActivity3.X4 = !profileActivity3.X4;
                if (!profileActivity3.W4) {
                    profileActivity3.W4 = true;
                }
                profileActivity3.m3();
                view.requestLayout();
                profileActivity3.d.g(profileActivity3.P3);
                int i = profileActivity3.w6;
                if (i >= 0) {
                    profileActivity3.c.g1(i, profileActivity3.x6 - profileActivity3.a.getPaddingTop());
                    return;
                }
                return;
        }
    }
}
