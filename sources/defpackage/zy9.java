package defpackage;

import org.telegram.ui.Components.s;
public final class zy9 implements Runnable {
    public final byte a;
    public final nk4 b;

    public zy9(nk4 nk4Var, byte b) {
        this.a = b;
        this.b = nk4Var;
    }

    @Override
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        nk4 nk4Var = this.b;
        switch (b) {
            case 0:
                s sVar = (s) nk4Var.a;
                sVar.v0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                ug4.b(sb.toString());
                sVar.B();
                return;
            default:
                s sVar2 = (s) nk4Var.a;
                sVar2.w();
                sVar2.x(true);
                return;
        }
    }
}
