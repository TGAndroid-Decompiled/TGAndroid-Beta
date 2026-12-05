package defpackage;

import org.telegram.messenger.camera.CameraController;
public final class zhb implements Runnable {
    public final byte a;
    public final bib b;

    public zhb(bib bibVar, byte b) {
        this.a = b;
        this.b = bibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bib bibVar = this.b;
        switch (b) {
            case 0:
                bjb bjbVar = bibVar.a;
                hd1 hd1Var = bjbVar.D0;
                if (hd1Var != null) {
                    hd1Var.g(false);
                }
                if (bjbVar.R1 && bjbVar.S1 && bjbVar.C0 != null) {
                    bjbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(bjbVar.C0.getCameraSessionRecording(), false, false);
                    return;
                }
                return;
            case 1:
                bibVar.a.J(1, true);
                return;
            case 2:
                bibVar.a.J(1, true);
                return;
            default:
                bibVar.a.J(1, true);
                return;
        }
    }
}
