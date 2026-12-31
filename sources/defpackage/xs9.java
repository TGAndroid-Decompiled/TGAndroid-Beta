package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.s;
public final class xs9 implements Runnable {
    public final byte a = 1;
    public final kt9 b;
    public final ht9 c;
    public final long d;
    public final File e;
    public final boolean f;
    public final int h;
    public final int n;
    public final tad r;

    public xs9(kt9 kt9Var, ht9 ht9Var, long j, File file, boolean z, int i, int i2, tad tadVar) {
        this.b = kt9Var;
        this.c = ht9Var;
        this.d = j;
        this.e = file;
        this.f = z;
        this.h = i;
        this.n = i2;
        this.r = tadVar;
    }

    private final void a() {
        kt9 kt9Var = this.b;
        ht9 ht9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        int i = this.h;
        int i2 = this.n;
        tad tadVar = this.r;
        synchronized (kt9Var.g) {
            if (!kt9Var.M && !ht9Var.d && !ht9Var.e) {
                ht9Var.e = true;
                kt9Var.e.b(ht9Var.a, file.length(), file);
                kt9Var.i.post(new xs9(kt9Var, ht9Var, j, file, z, i, i2, tadVar));
            }
        }
    }

    @Override
    public final void run() {
        tad tadVar;
        kt9 kt9Var;
        x80 x80Var;
        x80 x80Var2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                kt9 kt9Var2 = this.b;
                ht9 ht9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = this.h;
                int i2 = this.n;
                tad tadVar2 = this.r;
                int i3 = kt9Var2.l0;
                if (i3 != 10 && i3 != 9) {
                    kt9Var2.F(8);
                    mr9 mr9Var = kt9Var2.o;
                    StringBuilder sb = new StringBuilder("output completed: generation=");
                    sb.append(ht9Var.a);
                    sb.append(", durationMs=");
                    sb.append(j);
                    sb.append(", size=");
                    sb.append(file.length());
                    String str = ", hasAudio=";
                    sb.append(", hasAudio=");
                    sb.append(z);
                    mr9Var.b(sb.toString());
                    kt9Var2.t("completed");
                    lh3 lh3Var = kt9Var2.d;
                    long j2 = ht9Var.a;
                    s sVar = (s) lh3Var.b;
                    mu5 mu5Var = sVar.f0;
                    if (mu5Var == null) {
                        kt9Var = kt9Var2;
                    } else {
                        sVar.f0 = null;
                        sVar.o0 = true;
                        ere ereVar = sVar.d0;
                        if (ereVar == 0) {
                            tadVar = tadVar2;
                            kt9Var = kt9Var2;
                            x80Var2 = null;
                        } else {
                            synchronized (ereVar) {
                                try {
                                    try {
                                        dre dreVar = (dre) ereVar.c.get(Long.valueOf(j2));
                                        if (dreVar != null) {
                                            if (!dreVar.e) {
                                                tadVar = tadVar2;
                                                kt9Var = kt9Var2;
                                                x80Var = new x80(Math.max(dreVar.c, file.length()), dreVar.f, dreVar.g, dreVar.h, dreVar.i);
                                            }
                                        }
                                        tadVar = tadVar2;
                                        kt9Var = kt9Var2;
                                        x80Var = new x80(file.length(), (k1c) null, (f1c) null, (byte[]) null, (byte[]) null);
                                    } catch (Throwable th) {
                                        th = th;
                                        str = ereVar;
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            x80Var2 = x80Var;
                        }
                        bmf o = sVar.o(file, j, x80Var2);
                        o.u = !z;
                        o.h = i;
                        o.k = i;
                        o.i = i2;
                        o.l = i2;
                        o.t = tadVar;
                        ds6 ds6Var = new ds6(0, file.getAbsolutePath(), 0, true, 0, 0);
                        ds6Var.x = mu5Var.c;
                        ds6Var.y = mu5Var.d;
                        sVar.f.L(ds6Var, o, mu5Var.a, mu5Var.b, false, mu5Var.e);
                        ere ereVar2 = sVar.d0;
                        if (ereVar2 != null) {
                            ereVar2.d(false);
                        }
                        sVar.d0 = null;
                        MediaController.x().W(false);
                        if (sVar.h0) {
                            sVar.h0 = false;
                            sVar.W = null;
                        }
                    }
                    if (kt9Var.L) {
                        kt9Var.A();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public xs9(kt9 kt9Var, ht9 ht9Var, File file, long j, boolean z, int i, int i2, tad tadVar) {
        this.b = kt9Var;
        this.c = ht9Var;
        this.e = file;
        this.d = j;
        this.f = z;
        this.h = i;
        this.n = i2;
        this.r = tadVar;
    }
}
