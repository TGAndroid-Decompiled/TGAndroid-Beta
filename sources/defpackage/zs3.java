package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class zs3 implements Runnable {
    public final byte a;
    public final et3 b;
    public final File c;

    public zs3(et3 et3Var, File file, byte b) {
        this.a = b;
        this.b = et3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        et3 et3Var = this.b;
        switch (b) {
            case 0:
                if (et3Var.c && et3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), et3Var.getContext(), 1, null, null, new at3(et3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                et3Var.r.c(file);
                if (et3Var.c && et3Var.r != null) {
                    bm.f3(new zs3(et3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.b0(file.getAbsolutePath(), et3Var.getContext(), 0, null, null, new at3(et3Var, (byte) 2));
                return;
        }
    }
}
