package defpackage;

import org.telegram.messenger.MediaController;
public final class wr6 implements Runnable {
    public final MediaController a;

    public wr6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        t87 t87Var = mediaController.v0;
        if (t87Var == null) {
            return;
        }
        qe4.H(t87Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
