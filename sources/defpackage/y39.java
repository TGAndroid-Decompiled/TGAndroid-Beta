package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class y39 implements Runnable {
    public final byte a;
    public final az8 b;

    public y39(az8 az8Var, byte b) {
        this.a = b;
        this.b = az8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        az8 az8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.w0;
                ProfileActivity profileActivity = az8Var.y0;
                RectF rectF = ProfileActivity.o7;
                profileActivity.x3(false);
                return;
            default:
                az8Var.invalidate();
                return;
        }
    }
}
