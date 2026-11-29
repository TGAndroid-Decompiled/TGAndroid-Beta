package defpackage;

import org.telegram.messenger.MediaController;
public final class wp6 implements Runnable {
    public final MediaController a;

    public wp6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override
    public final void run() {
        MediaController mediaController = this.a;
        s67 s67Var = mediaController.v0;
        if (s67Var == null) {
            return;
        }
        ad4.G(s67Var.K1).b0(mediaController.v0.F0(), true, false);
    }
}
