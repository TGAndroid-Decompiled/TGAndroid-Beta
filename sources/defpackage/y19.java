package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class y19 implements Runnable {
    public final byte a;
    public final bx8 b;

    public y19(bx8 bx8Var, byte b) {
        this.a = b;
        this.b = bx8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bx8 bx8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = bx8Var.v0;
                RectF rectF = ProfileActivity.a7;
                profileActivity.a3(false);
                return;
            default:
                bx8Var.invalidate();
                return;
        }
    }
}
