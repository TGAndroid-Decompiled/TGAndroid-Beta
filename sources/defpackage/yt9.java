package defpackage;

import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class yt9 implements CameraView.CameraViewDelegate, CameraController.VideoTakeCallback {
    public final au9 a;

    public yt9(au9 au9Var) {
        this.a = au9Var;
    }

    @Override
    public final void onCameraInit() {
        au9 au9Var = this.a;
        zt9 zt9Var = au9Var.a;
        if (au9Var.c > 0) {
            return;
        }
        CameraController.getInstance().recordVideo(zt9Var.getCameraSessionObject(), au9Var.b, false, new yt9(au9Var), new xt9(au9Var, (byte) 1), zt9Var, true);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        long currentTimeMillis = System.currentTimeMillis();
        au9 au9Var = this.a;
        au9Var.d = currentTimeMillis;
        ol.r(au9Var.h);
        if (!au9Var.y) {
            if (j > 1000) {
                au9Var.a.destroy(true, null);
                np0 np0Var = au9Var.n;
                if (np0Var != null) {
                    np0Var.a(au9Var.b, str, Long.valueOf(j));
                    return;
                }
                return;
            }
            au9Var.a(false);
        }
    }
}
