package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class wz8 implements Runnable {
    public final byte a;
    public final av8 b;

    public wz8(av8 av8Var, byte b) {
        this.a = b;
        this.b = av8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        av8 av8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = av8Var.v0;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.Z2(false);
                return;
            default:
                av8Var.invalidate();
                return;
        }
    }
}
