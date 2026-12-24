package defpackage;

import org.telegram.messenger.camera.CameraView;
public final class yb1 implements Runnable {
    public final byte a;
    public final CameraView b;

    public yb1(CameraView cameraView, byte b) {
        this.a = b;
        this.b = cameraView;
    }

    @Override
    public final void run() {
        byte b = this.a;
        CameraView cameraView = this.b;
        switch (b) {
            case 0:
                cameraView.lambda$resetCamera$4();
                return;
            case 1:
                cameraView.lambda$new$7();
                return;
            case 2:
                cameraView.lambda$toggleDual$2();
                return;
            case 3:
                cameraView.lambda$switchCamera$3();
                return;
            case 4:
                cameraView.lambda$onSurfaceTextureDestroyed$5();
                return;
            case 5:
                cameraView.onSurfaceTextureUpdatedInternal();
                return;
            default:
                cameraView.lambda$enableDualInternal$0();
                return;
        }
    }
}
