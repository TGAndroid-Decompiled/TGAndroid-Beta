package defpackage;

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
public final class w62 implements cua {
    public File a;
    public boolean b;
    public final ayb c;
    public final FrameLayout d;
    public final ChatAttachAlertPhotoLayout e;

    public w62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, ayb aybVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = aybVar;
        this.d = frameLayout;
    }

    public final void a() {
        i72 i72Var;
        boolean z;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
        if (!chatAttachAlertPhotoLayout.E0 && (i72Var = chatAttachAlertPhotoLayout.e0) != null && i72Var.getCameraSession() != null) {
            if (shutterButton.getState() == dua.b) {
                chatAttachAlertPhotoLayout.L0();
                CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.e0.getCameraSession(), false);
                shutterButton.a(dua.a);
            } else if (!chatAttachAlertPhotoLayout.J0) {
                l4c.x(null, 2131749280, new m41(chatAttachAlertPhotoLayout.e0, this.c), null);
            } else {
                e eVar = b32Var.k1;
                if ((eVar instanceof gw1) && ((gw1) eVar).z()) {
                    z = true;
                } else {
                    z = false;
                }
                File r0 = bm.r0(null, z);
                boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.e0.getCameraSession().isSameTakePictureOrientation();
                CameraSessionWrapper cameraSession = chatAttachAlertPhotoLayout.e0.getCameraSession();
                if (!(b32Var.k1 instanceof gw1) && b32Var.Z1 != 2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                cameraSession.setFlipFront(z2);
                chatAttachAlertPhotoLayout.E0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.e0.getCameraSessionObject(), new u62(this, r0, isSameTakePictureOrientation, (byte) 0));
                chatAttachAlertPhotoLayout.e0.startTakePictureAnimation(true);
            }
        }
    }
}
