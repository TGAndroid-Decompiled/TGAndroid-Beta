package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class y4b implements Runnable {
    public final byte a;
    public final b5b b;

    public y4b(b5b b5bVar, byte b) {
        this.a = b;
        this.b = b5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b5b b5bVar = this.b;
        switch (b) {
            case 0:
                b5bVar.invalidate();
                bm.f3(new y4b(b5bVar, (byte) 1));
                return;
            default:
                a5b a5bVar = b5bVar.e;
                if (a5bVar != null) {
                    b5bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((tx8) a5bVar).b;
                    RectF rectF = ProfileActivity.s7;
                    profileActivity.r.setTranslationX(profileActivity.q2(profileActivity.U6, profileActivity.W6));
                    profileActivity.r.setTranslationY(profileActivity.r2(profileActivity.X6));
                    return;
                }
                return;
        }
    }
}
