package defpackage;

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
public final class z62 implements wsa {
    public File a;
    public boolean b;
    public final iwb c;
    public final FrameLayout d;
    public final ChatAttachAlertPhotoLayout e;

    public z62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, iwb iwbVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = iwbVar;
        this.d = frameLayout;
    }

    public final void a() {
        l72 l72Var;
        boolean z;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
        if (!chatAttachAlertPhotoLayout.E0 && (l72Var = chatAttachAlertPhotoLayout.e0) != null && l72Var.getCameraSession() != null) {
            if (shutterButton.getState() == xsa.b) {
                chatAttachAlertPhotoLayout.E0();
                CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.e0.getCameraSession(), false);
                shutterButton.a(xsa.a);
            } else if (!chatAttachAlertPhotoLayout.J0) {
                kwb.x(null, 2131749297, new m41(chatAttachAlertPhotoLayout.e0, this.c), null);
            } else {
                e eVar = f32Var.k1;
                if ((eVar instanceof kw1) && ((kw1) eVar).z()) {
                    z = true;
                } else {
                    z = false;
                }
                File r0 = bm.r0(null, z);
                boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.e0.getCameraSession().isSameTakePictureOrientation();
                CameraSessionWrapper cameraSession = chatAttachAlertPhotoLayout.e0.getCameraSession();
                if (!(f32Var.k1 instanceof kw1) && f32Var.Z1 != 2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                cameraSession.setFlipFront(z2);
                chatAttachAlertPhotoLayout.E0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.e0.getCameraSessionObject(), new x62(this, r0, isSameTakePictureOrientation, (byte) 0));
                chatAttachAlertPhotoLayout.e0.startTakePictureAnimation(true);
            }
        }
    }
}
