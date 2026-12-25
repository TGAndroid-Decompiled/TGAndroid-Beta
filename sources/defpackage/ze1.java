package defpackage;

import android.content.Context;
import org.telegram.messenger.camera.CameraController;
public final class ze1 extends l5a {
    public final bf1 J;

    public ze1(bf1 bf1Var, Context context) {
        super(context);
        this.J = bf1Var;
    }

    @Override
    public final void c() {
        cn.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        bf1 bf1Var = this.J;
        if (bf1Var.R1) {
            bf1Var.z(true, false);
        }
    }
}
