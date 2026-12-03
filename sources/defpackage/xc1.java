package defpackage;

import android.content.Context;
import org.telegram.messenger.camera.CameraController;
public final class xc1 extends au9 {
    public final zc1 G;

    public xc1(zc1 zc1Var, Context context) {
        super(context);
        this.G = zc1Var;
    }

    @Override
    public final void c() {
        pl.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        zc1 zc1Var = this.G;
        if (zc1Var.O1) {
            zc1Var.z(true, false);
        }
    }
}
