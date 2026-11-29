package defpackage;

import android.content.Context;
import org.telegram.messenger.camera.CameraController;
public final class zc1 extends ir9 {
    public final bd1 G;

    public zc1(bd1 bd1Var, Context context) {
        super(context);
        this.G = bd1Var;
    }

    @Override
    public final void c() {
        hm.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        bd1 bd1Var = this.G;
        if (bd1Var.O1) {
            bd1Var.z(true, false);
        }
    }
}
