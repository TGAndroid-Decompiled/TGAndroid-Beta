package defpackage;

import org.telegram.messenger.MediaController;
public final class xr6 implements Runnable {
    public final MediaController a;

    public xr6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        u87 u87Var = mediaController.v0;
        if (u87Var == null) {
            return;
        }
        qe4.H(u87Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
