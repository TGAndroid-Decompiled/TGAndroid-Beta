package defpackage;

import android.content.Context;
import org.telegram.messenger.camera.CameraController;
public final class yc1 extends qs9 {
    public final ad1 J;

    public yc1(ad1 ad1Var, Context context) {
        super(context);
        this.J = ad1Var;
    }

    @Override
    public final void c() {
        pm.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        ad1 ad1Var = this.J;
        if (ad1Var.R1) {
            ad1Var.z(true, false);
        }
    }
}
