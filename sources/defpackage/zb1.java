package defpackage;

import android.content.Context;
import org.telegram.messenger.camera.CameraController;
public final class zb1 extends hs9 {
    public final bc1 G;

    public zb1(bc1 bc1Var, Context context) {
        super(context);
        this.G = bc1Var;
    }

    @Override
    public final void c() {
        hl.r(this.h);
        if (this.c <= 0) {
            a(true);
        } else {
            CameraController.getInstance().stopVideoRecording(this.a.getCameraSessionRecording(), false, false);
        }
        bc1 bc1Var = this.G;
        if (bc1Var.O1) {
            bc1Var.z(true, false);
        }
    }
}
