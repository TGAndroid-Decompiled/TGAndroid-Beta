package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class wy8 implements Runnable {
    public final byte a;
    public final zt8 b;

    public wy8(zt8 zt8Var, byte b) {
        this.a = b;
        this.b = zt8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zt8 zt8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = zt8Var.v0;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.Z2(false);
                return;
            default:
                zt8Var.invalidate();
                return;
        }
    }
}
