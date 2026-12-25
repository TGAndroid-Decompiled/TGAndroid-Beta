package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class wdb implements Runnable {
    public final byte a;
    public final zdb b;

    public wdb(zdb zdbVar, byte b) {
        this.a = b;
        this.b = zdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zdb zdbVar = this.b;
        switch (b) {
            case 0:
                zdbVar.invalidate();
                cn.g3(new wdb(zdbVar, (byte) 1));
                return;
            default:
                ydb ydbVar = zdbVar.e;
                if (ydbVar != null) {
                    zdbVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((h59) ydbVar).b;
                    RectF rectF = ProfileActivity.o7;
                    profileActivity.r.setTranslationX(profileActivity.u2(profileActivity.Q6, profileActivity.S6));
                    profileActivity.r.setTranslationY(profileActivity.v2(profileActivity.T6));
                    return;
                }
                return;
        }
    }
}
