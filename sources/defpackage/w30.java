package defpackage;

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
public final class w30 implements Runnable {
    public final byte a;
    public final fj2 b;
    public final long c;
    public final is6 d;
    public final File e;

    public w30(fj2 fj2Var, long j, is6 is6Var, File file, byte b) {
        this.a = b;
        this.b = fj2Var;
        this.c = j;
        this.d = is6Var;
        this.e = file;
    }

    @Override
    public final void run() {
        byte b = this.a;
        File file = this.e;
        is6 is6Var = this.d;
        long j = this.c;
        fj2 fj2Var = this.b;
        switch (b) {
            case 0:
                if (((x30) fj2Var.c).e.remove(Long.valueOf(j))) {
                    w70.b(file);
                    MediaController mediaController = is6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        return;
                    }
                    return;
                }
                return;
            default:
                x30 x30Var = (x30) fj2Var.c;
                if (!x30Var.h) {
                    x30Var.e.add(Long.valueOf(j));
                    Set set = w70.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        w70.a.add(absolutePath);
                    }
                    is6Var.a.k1 = file;
                    return;
                }
                return;
        }
    }
}
