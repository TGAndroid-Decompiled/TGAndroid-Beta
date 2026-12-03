package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class z0b implements Runnable {
    public final byte a;
    public final c1b b;

    public z0b(c1b c1bVar, byte b) {
        this.a = b;
        this.b = c1bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c1b c1bVar = this.b;
        switch (b) {
            case 0:
                c1bVar.invalidate();
                pl.e3(new z0b(c1bVar, (byte) 1));
                return;
            default:
                b1b b1bVar = c1bVar.e;
                if (b1bVar != null) {
                    c1bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((lu8) b1bVar).b;
                    RectF rectF = ProfileActivity.a7;
                    profileActivity.r.setTranslationX(profileActivity.g2(profileActivity.C6, profileActivity.E6));
                    profileActivity.r.setTranslationY(profileActivity.h2(profileActivity.F6));
                    return;
                }
                return;
        }
    }
}
