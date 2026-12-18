package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class ycb implements Runnable {
    public final byte a;
    public final bdb b;

    public ycb(bdb bdbVar, byte b) {
        this.a = b;
        this.b = bdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bdb bdbVar = this.b;
        switch (b) {
            case 0:
                bdbVar.invalidate();
                cm.f3(new ycb(bdbVar, (byte) 1));
                return;
            default:
                adb adbVar = bdbVar.e;
                if (adbVar != null) {
                    bdbVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((s49) adbVar).b;
                    RectF rectF = ProfileActivity.v7;
                    profileActivity.r.setTranslationX(profileActivity.x2(profileActivity.X6, profileActivity.Z6));
                    profileActivity.r.setTranslationY(profileActivity.y2(profileActivity.a7));
                    return;
                }
                return;
        }
    }
}
