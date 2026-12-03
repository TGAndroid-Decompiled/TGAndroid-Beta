package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class xt9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final zt9 a;

    public xt9(zt9 zt9Var) {
        this.a = zt9Var;
    }

    @Override
    public final void onCameraInit() {
        zt9 zt9Var = this.a;
        yt9 yt9Var = zt9Var.a;
        if (zt9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(yt9Var.getCameraSessionObject(), zt9Var.b, false, new xt9(zt9Var), new wt9(zt9Var, (byte) 1), yt9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        zt9 zt9Var = this.a;
        zt9Var.d = currentTimeMillis;
        ol.r(zt9Var.h);
        if (!zt9Var.y) {
            if (j > 1000) {
                zt9Var.a.destroy(true, null);
                np0 np0Var = zt9Var.n;
                if (np0Var != null) {
                    np0Var.a(zt9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            zt9Var.a(false);
        }
    }
}
