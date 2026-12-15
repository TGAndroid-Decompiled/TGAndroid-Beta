package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class xs3 implements Runnable {
    public final byte a;
    public final ct3 b;
    public final File c;

    public xs3(ct3 ct3Var, File file, byte b) {
        this.a = b;
        this.b = ct3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        ct3 ct3Var = this.b;
        switch (b) {
            case 0:
                if (ct3Var.c && ct3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), ct3Var.getContext(), 1, null, null, new ys3(ct3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                ct3Var.r.c(file);
                if (ct3Var.c && ct3Var.r != null) {
                    bm.f3(new xs3(ct3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.b0(file.getAbsolutePath(), ct3Var.getContext(), 0, null, null, new ys3(ct3Var, (byte) 2));
                return;
        }
    }
}
