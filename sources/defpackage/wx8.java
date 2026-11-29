package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class wx8 implements Runnable {
    public final byte a;
    public final at8 b;

    public wx8(at8 at8Var, byte b) {
        this.a = b;
        this.b = at8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        at8 at8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = at8Var.v0;
                RectF rectF = ProfileActivity.e7;
                profileActivity.d3(false);
                return;
            default:
                at8Var.invalidate();
                return;
        }
    }
}
