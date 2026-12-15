package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class xkb implements Runnable {
    public final byte a;
    public final zkb b;

    public xkb(zkb zkbVar, byte b) {
        this.a = b;
        this.b = zkbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zkb zkbVar = this.b;
        switch (b) {
            case 0:
                zlb zlbVar = zkbVar.a;
                ud1 ud1Var = zlbVar.D0;
                if (ud1Var != null) {
                    ud1Var.h(false);
                }
                if (zlbVar.R1 && zlbVar.S1 && zlbVar.C0 != null) {
                    zlbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(zlbVar.C0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                zkbVar.a.J(1, true);
                return;
            case 2:
                zkbVar.a.J(1, true);
                return;
            default:
                zkbVar.a.J(1, true);
                return;
        }
    }
}
