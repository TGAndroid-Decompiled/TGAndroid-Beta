package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.s;
public final class wy9 implements Runnable {
    public final byte a = 1;
    public final iz9 b;
    public final fz9 c;
    public final long d;
    public final File e;
    public final boolean f;
    public final int h;
    public final int n;
    public final b4d r;

    public wy9(iz9 iz9Var, fz9 fz9Var, long j, File file, boolean z, int i, int i2, b4d b4dVar) {
        this.b = iz9Var;
        this.c = fz9Var;
        this.d = j;
        this.e = file;
        this.f = z;
        this.h = i;
        this.n = i2;
        this.r = b4dVar;
    }

    private final void a() {
        iz9 iz9Var = this.b;
        fz9 fz9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        int i = this.h;
        int i2 = this.n;
        b4d b4dVar = this.r;
        synchronized (iz9Var.g) {
            if (!iz9Var.M && !fz9Var.d && !fz9Var.e) {
                fz9Var.e = true;
                iz9Var.e.b(fz9Var.a, file.length(), file);
                iz9Var.i.post(new wy9(iz9Var, fz9Var, j, file, z, i, i2, b4dVar));
            }
        }
    }

    @Override
    public final void run() {
        b4d b4dVar;
        iz9 iz9Var;
        c90 c90Var;
        c90 c90Var2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                iz9 iz9Var2 = this.b;
                fz9 fz9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = this.h;
                int i2 = this.n;
                b4d b4dVar2 = this.r;
                int i3 = iz9Var2.l0;
                if (i3 != 10 && i3 != 9) {
                    iz9Var2.F(8);
                    lx9 lx9Var = iz9Var2.o;
                    StringBuilder sb = new StringBuilder("output completed: generation=");
                    sb.append(fz9Var.a);
                    sb.append(", durationMs=");
                    sb.append(j);
                    sb.append(", size=");
                    sb.append(file.length());
                    String str = ", hasAudio=";
                    sb.append(", hasAudio=");
                    sb.append(z);
                    lx9Var.b(sb.toString());
                    iz9Var2.t("completed");
                    nk4 nk4Var = iz9Var2.d;
                    long j2 = fz9Var.a;
                    s sVar = (s) nk4Var.a;
                    wx5 wx5Var = sVar.f0;
                    if (wx5Var == null) {
                        iz9Var = iz9Var2;
                    } else {
                        sVar.f0 = null;
                        sVar.o0 = true;
                        cie cieVar = sVar.d0;
                        if (cieVar == 0) {
                            b4dVar = b4dVar2;
                            iz9Var = iz9Var2;
                            c90Var2 = null;
                        } else {
                            synchronized (cieVar) {
                                try {
                                    try {
                                        bie bieVar = (bie) cieVar.c.get(Long.valueOf(j2));
                                        if (bieVar != null) {
                                            if (!bieVar.e) {
                                                b4dVar = b4dVar2;
                                                iz9Var = iz9Var2;
                                                c90Var = new c90(Math.max(bieVar.c, file.length()), bieVar.f, bieVar.g, bieVar.h, bieVar.i);
                                            }
                                        }
                                        b4dVar = b4dVar2;
                                        iz9Var = iz9Var2;
                                        c90Var = new c90(file.length(), (g6c) null, (b6c) null, (byte[]) null, (byte[]) null);
                                    } catch (Throwable th) {
                                        th = th;
                                        str = cieVar;
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            c90Var2 = c90Var;
                        }
                        ydf o = sVar.o(file, j, c90Var2);
                        o.u = !z;
                        o.h = i;
                        o.k = i;
                        o.i = i2;
                        o.l = i2;
                        o.t = b4dVar;
                        bw6 bw6Var = new bw6(0, file.getAbsolutePath(), 0, true, 0, 0);
                        bw6Var.x = wx5Var.c;
                        bw6Var.y = wx5Var.d;
                        sVar.f.M(bw6Var, o, wx5Var.a, wx5Var.b, false, wx5Var.e);
                        cie cieVar2 = sVar.d0;
                        if (cieVar2 != null) {
                            cieVar2.d(false);
                        }
                        sVar.d0 = null;
                        MediaController.x().W(false);
                        if (sVar.h0) {
                            sVar.h0 = false;
                            sVar.W = null;
                        }
                    }
                    if (iz9Var.L) {
                        iz9Var.A();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public wy9(iz9 iz9Var, fz9 fz9Var, File file, long j, boolean z, int i, int i2, b4d b4dVar) {
        this.b = iz9Var;
        this.c = fz9Var;
        this.e = file;
        this.d = j;
        this.f = z;
        this.h = i;
        this.n = i2;
        this.r = b4dVar;
    }
}
