package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
public final class xw3 implements Runnable {
    public final byte a;
    public final cx3 b;
    public final File c;

    public xw3(cx3 cx3Var, File file, byte b) {
        this.a = b;
        this.b = cx3Var;
        this.c = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.c;
        cx3 cx3Var = this.b;
        switch (b) {
            case 0:
                if (cx3Var.c && cx3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), cx3Var.getContext(), 1, null, null, new yw3(cx3Var, (byte) 1));
                    return;
                }
                return;
            case 1:
                cx3Var.r.c(file);
                if (cx3Var.c && cx3Var.r != null) {
                    cn.g3(new xw3(cx3Var, file, (byte) 2));
                    return;
                }
                return;
            default:
                MediaController.b0(file.getAbsolutePath(), cx3Var.getContext(), 0, null, null, new yw3(cx3Var, (byte) 2));
                return;
        }
    }
}
