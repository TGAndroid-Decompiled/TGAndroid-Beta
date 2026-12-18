package defpackage;

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
public final class y72 implements y1b {
    public File a;
    public boolean b;
    public final f6c c;
    public final FrameLayout d;
    public final ChatAttachAlertPhotoLayout e;

    public y72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, f6c f6cVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = f6cVar;
        this.d = frameLayout;
    }

    public final void a() {
        l82 l82Var;
        boolean z;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
        if (!chatAttachAlertPhotoLayout.H0 && (l82Var = chatAttachAlertPhotoLayout.h0) != null && l82Var.getCameraSession() != null) {
            if (shutterButton.getState() == z1b.b) {
                chatAttachAlertPhotoLayout.K0();
                CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.h0.getCameraSession(), false);
                shutterButton.a(z1b.a);
            } else if (!chatAttachAlertPhotoLayout.M0) {
                cyb.v(null, 2131749244, new d51(chatAttachAlertPhotoLayout.h0, this.c), null);
            } else {
                e eVar = d42Var.n1;
                if ((eVar instanceof zw1) && ((zw1) eVar).B()) {
                    z = true;
                } else {
                    z = false;
                }
                File r0 = cm.r0(null, z);
                boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.h0.getCameraSession().isSameTakePictureOrientation();
                CameraSessionWrapper cameraSession = chatAttachAlertPhotoLayout.h0.getCameraSession();
                if (!(d42Var.n1 instanceof zw1) && d42Var.c2 != 2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                cameraSession.setFlipFront(z2);
                chatAttachAlertPhotoLayout.H0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.h0.getCameraSessionObject(), new w72(this, r0, isSameTakePictureOrientation, (byte) 0));
                chatAttachAlertPhotoLayout.h0.startTakePictureAnimation(true);
            }
        }
    }
}
