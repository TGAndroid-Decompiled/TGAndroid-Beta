package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class yz8 extends bva {
    public final ProfileActivity Q0;

    public yz8(ProfileActivity profileActivity, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.Q0 = profileActivity;
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        super.u(i, f, f2, qb4Var);
        RectF rectF = ProfileActivity.s7;
        this.Q0.d4();
    }
}
