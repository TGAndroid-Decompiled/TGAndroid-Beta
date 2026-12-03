package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class y0b implements Runnable {
    public final byte a;
    public final b1b b;

    public y0b(b1b b1bVar, byte b) {
        this.a = b;
        this.b = b1bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b1b b1bVar = this.b;
        switch (b) {
            case 0:
                b1bVar.invalidate();
                ol.d3(new y0b(b1bVar, (byte) 1));
                return;
            default:
                a1b a1bVar = b1bVar.e;
                if (a1bVar != null) {
                    b1bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((ku8) a1bVar).b;
                    RectF rectF = ProfileActivity.Z6;
                    profileActivity.r.setTranslationX(profileActivity.g2(profileActivity.B6, profileActivity.D6));
                    profileActivity.r.setTranslationY(profileActivity.h2(profileActivity.E6));
                    return;
                }
                return;
        }
    }
}
