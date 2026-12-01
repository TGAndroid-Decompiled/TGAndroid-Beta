package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class zz8 implements Runnable {
    public final byte a;
    public final dv8 b;

    public zz8(dv8 dv8Var, byte b) {
        this.a = b;
        this.b = dv8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dv8 dv8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = dv8Var.v0;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.Z2(false);
                return;
            default:
                dv8Var.invalidate();
                return;
        }
    }
}
