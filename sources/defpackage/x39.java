package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
public final class x39 implements Runnable {
    public final byte a;
    public final a49 b;

    public x39(a49 a49Var, byte b) {
        this.a = b;
        this.b = a49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a49 a49Var = this.b;
        switch (b) {
            case 0:
                a49Var.g();
                a49Var.a.j(a49Var);
                return;
            case 1:
                kf0 kf0Var = a49Var.j0;
                if (kf0Var != null) {
                    kf0Var.d();
                    a49Var.j0 = null;
                }
                Bitmap bitmap = a49Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    a49Var.l0 = null;
                }
                a49Var.g0.quitSafely();
                return;
            case 2:
                try {
                    Context context = a.b;
                    ?? obj = new Object();
                    obj.a = 256;
                    a49Var.j0 = new kf0(new uld(context, (i2f) obj));
                } catch (Throwable th) {
                    ae4.g(th, true);
                }
                a49Var.k0 = new fo3((byte) 28);
                return;
            default:
                if (!a49Var.W && !a49Var.V && a49Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(a49Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new vc8(a49Var, cameraView, (byte) 17));
                    a49Var.b = cameraView;
                    a49Var.addView(cameraView, 0, uxe.c(-1.0f, -1));
                    return;
                }
                return;
        }
    }
}
