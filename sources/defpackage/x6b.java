package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class x6b implements Runnable {
    public final byte a;
    public final a7b b;

    public x6b(a7b a7bVar, byte b) {
        this.a = b;
        this.b = a7bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a7b a7bVar = this.b;
        switch (b) {
            case 0:
                a7bVar.invalidate();
                bm.g3(new x6b(a7bVar, (byte) 1));
                return;
            default:
                z6b z6bVar = a7bVar.e;
                if (z6bVar != null) {
                    a7bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((oz8) z6bVar).b;
                    RectF rectF = ProfileActivity.g7;
                    profileActivity.r.setTranslationX(profileActivity.m2(profileActivity.I6, profileActivity.K6));
                    profileActivity.r.setTranslationY(profileActivity.n2(profileActivity.L6));
                    return;
                }
                return;
        }
    }
}
