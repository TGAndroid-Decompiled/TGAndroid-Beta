package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class vw3 implements Runnable {
    public final byte a;
    public final ax3 b;
    public final File c;

    public vw3(ax3 ax3Var, File file, byte b) {
        this.a = b;
        this.b = ax3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        ax3 ax3Var = this.b;
        switch (b) {
            case 0:
                if (ax3Var.c && ax3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), ax3Var.getContext(), 1, null, null, new ww3(ax3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                ax3Var.r.c(file);
                if (ax3Var.c && ax3Var.r != null) {
                    cn.g3(new vw3(ax3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.b0(file.getAbsolutePath(), ax3Var.getContext(), 0, null, null, new ww3(ax3Var, (byte) 2));
                return;
        }
    }
}
