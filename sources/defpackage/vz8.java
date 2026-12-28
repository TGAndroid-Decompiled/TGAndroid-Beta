package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class vz8 implements View.OnClickListener {
    public final byte a;
    public final i09 b;

    public vz8(i09 i09Var, byte b) {
        this.a = b;
        this.b = i09Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        i09 i09Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = i09Var.e;
                RectF rectF = ProfileActivity.o7;
                profileActivity.w3();
                return;
            case 1:
                ProfileActivity profileActivity2 = i09Var.e;
                profileActivity2.getMessagesController().N3(profileActivity2, profileActivity2.getMessagesController().b2(Long.valueOf(profileActivity2.h1)), null, profileActivity2.getClassGuid(), null, false, false);
                return;
            default:
                ProfileActivity profileActivity3 = i09Var.e;
                profileActivity3.a5 = !profileActivity3.a5;
                if (!profileActivity3.Z4) {
                    profileActivity3.Z4 = true;
                }
                profileActivity3.G3();
                view.requestLayout();
                profileActivity3.d.g(profileActivity3.S3);
                int i = profileActivity3.F6;
                if (i >= 0) {
                    profileActivity3.c.g1(i, profileActivity3.G6 - profileActivity3.a.getPaddingTop());
                    return;
                }
                return;
        }
    }
}
