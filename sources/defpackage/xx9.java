package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;
public final class xx9 implements Runnable {
    public final byte a = 1;
    public final iy9 b;
    public final ey9 c;
    public final long d;
    public final File e;
    public final boolean f;

    public xx9(iy9 iy9Var, ey9 ey9Var, long j, File file, boolean z) {
        this.b = iy9Var;
        this.c = ey9Var;
        this.d = j;
        this.e = file;
        this.f = z;
    }

    private final void a() {
        iy9 iy9Var = this.b;
        ey9 ey9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        synchronized (iy9Var.g) {
            if (!iy9Var.I && !ey9Var.d && !ey9Var.e) {
                ey9Var.e = true;
                ((pub) iy9Var.e).b(ey9Var.a, file.length(), file);
                iy9Var.i.post(new xx9(iy9Var, ey9Var, j, file, z));
            }
        }
    }

    @Override
    public final void run() {
        oub oubVar;
        oub oubVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                iy9 iy9Var = this.b;
                ey9 ey9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = iy9Var.b0;
                if (i != 10 && i != 9) {
                    iy9Var.x(8);
                    iy9Var.m.b("output completed: generation=" + ey9Var.a + ", durationMs=" + j + ", size=" + file.length() + ", hasAudio=" + z);
                    iy9Var.m("completed");
                    xl4 xl4Var = iy9Var.d;
                    long j2 = ey9Var.a;
                    r rVar = (r) xl4Var.b;
                    ix5 ix5Var = rVar.W;
                    if (ix5Var != null) {
                        rVar.W = null;
                        rVar.m0 = true;
                        pub pubVar = rVar.U;
                        if (pubVar == null) {
                            oubVar2 = null;
                        } else {
                            synchronized (pubVar) {
                                nub nubVar = (nub) pubVar.c.get(Long.valueOf(j2));
                                if (nubVar != null && !nubVar.e) {
                                    oubVar = new oub(Math.max(nubVar.c, file.length()), nubVar.f, nubVar.g, nubVar.h, nubVar.i);
                                } else {
                                    oubVar = new oub(file.length(), null, null, null, null);
                                }
                            }
                            oubVar2 = oubVar;
                        }
                        bpc i2 = rVar.i(file, j, oubVar2);
                        i2.t = !z;
                        wu6 wu6Var = new wu6(0, file.getAbsolutePath(), 0, true, 0, 0);
                        wu6Var.x = ix5Var.c;
                        wu6Var.y = ix5Var.d;
                        rVar.f.I(wu6Var, i2, ix5Var.a, ix5Var.b, false, ix5Var.e);
                        pub pubVar2 = rVar.U;
                        if (pubVar2 != null) {
                            pubVar2.d(false);
                        }
                        rVar.U = null;
                        MediaController.y().W(false);
                        if (rVar.b0) {
                            rVar.b0 = false;
                            rVar.Q = null;
                        }
                    }
                    if (iy9Var.H) {
                        iy9Var.s();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public xx9(iy9 iy9Var, ey9 ey9Var, File file, long j, boolean z) {
        this.b = iy9Var;
        this.c = ey9Var;
        this.e = file;
        this.d = j;
        this.f = z;
    }
}
