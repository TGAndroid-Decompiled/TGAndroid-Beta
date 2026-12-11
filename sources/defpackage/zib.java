package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class zib implements Runnable {
    public final byte a;
    public final bjb b;

    public zib(bjb bjbVar, byte b) {
        this.a = b;
        this.b = bjbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                bkb bkbVar = bjbVar.a;
                rd1 rd1Var = bkbVar.D0;
                if (rd1Var != null) {
                    rd1Var.g(false);
                }
                if (bkbVar.R1 && bkbVar.S1 && bkbVar.C0 != null) {
                    bkbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(bkbVar.C0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                bjbVar.a.J(1, true);
                return;
            case 2:
                bjbVar.a.J(1, true);
                return;
            default:
                bjbVar.a.J(1, true);
                return;
        }
    }
}
