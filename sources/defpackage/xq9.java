package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class xq9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final ar9 a;

    public xq9(ar9 ar9Var) {
        this.a = ar9Var;
    }

    @Override
    public final void onCameraInit() {
        ar9 ar9Var = this.a;
        yq9 yq9Var = ar9Var.a;
        if (ar9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(yq9Var.getCameraSessionObject(), ar9Var.b, false, new xq9(ar9Var), new wq9(ar9Var, (byte) 1), yq9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        ar9 ar9Var = this.a;
        ar9Var.d = currentTimeMillis;
        gl.r(ar9Var.h);
        if (!ar9Var.y) {
            if (j > 1000) {
                ar9Var.a.destroy(true, null);
                qo0 qo0Var = ar9Var.n;
                if (qo0Var != null) {
                    qo0Var.a(ar9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            ar9Var.a(false);
        }
    }
}
