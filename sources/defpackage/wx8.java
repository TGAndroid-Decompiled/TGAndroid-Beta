package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class wx8 extends ata {
    public final ProfileActivity Q0;

    public wx8(ProfileActivity profileActivity, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.Q0 = profileActivity;
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        super.q(i, f, f2, xa4Var);
        RectF rectF = ProfileActivity.s7;
        this.Q0.c4();
    }
}
