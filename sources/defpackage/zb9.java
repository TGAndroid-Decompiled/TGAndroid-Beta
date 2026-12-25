package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class zb9 implements Runnable {
    public final byte a;
    public final w69 b;

    public zb9(w69 w69Var, byte b) {
        this.a = b;
        this.b = w69Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w69 w69Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.w0;
                ProfileActivity profileActivity = w69Var.y0;
                RectF rectF = ProfileActivity.o7;
                profileActivity.x3(false);
                return;
            default:
                w69Var.invalidate();
                return;
        }
    }
}
