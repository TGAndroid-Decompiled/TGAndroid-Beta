package defpackage;

import org.telegram.messenger.MediaController;
public final class x07 implements Runnable {
    public final MediaController a;

    public x07(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        qh7 qh7Var = mediaController.y0;
        if (qh7Var == null) {
            return;
        }
        mk4.I(qh7Var.K1).e0(mediaController.y0.I0(), true, false);
    }
}
