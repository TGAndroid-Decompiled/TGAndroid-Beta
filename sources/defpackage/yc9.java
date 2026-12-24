package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class yc9 implements Runnable {
    public final byte a;
    public final t79 b;

    public yc9(t79 t79Var, byte b) {
        this.a = b;
        this.b = t79Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t79 t79Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.w0;
                ProfileActivity profileActivity = t79Var.y0;
                RectF rectF = ProfileActivity.o7;
                profileActivity.x3(false);
                return;
            default:
                t79Var.invalidate();
                return;
        }
    }
}
