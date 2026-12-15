package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.Components.r;
public final class wx9 implements Runnable {
    public final byte a;
    public final iy9 b;
    public final long c;

    public wx9(iy9 iy9Var, long j, byte b) {
        this.a = b;
        this.b = iy9Var;
        this.c = j;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        gz6 gz6Var;
        iz6 iz6Var;
        File file;
        long j;
        long j2;
        ws1 ws1Var;
        erc ercVar;
        fz6 fz6Var;
        switch (this.a) {
            case 0:
                iy9 iy9Var = this.b;
                long j3 = this.c;
                if (iy9Var.b0 == 6) {
                    iy9Var.J = j3;
                    iy9Var.P = 0L;
                    iy9Var.L = 0L;
                    iy9Var.M = j3;
                    iy9Var.x(2);
                    iy9Var.l.X(iy9Var.V, iy9Var.J * 1000, iy9Var.s);
                    return;
                }
                return;
            default:
                iy9 iy9Var2 = this.b;
                long j4 = this.c;
                if (iy9Var2.b0 == 4) {
                    iy9Var2.P = j4;
                    long min = Math.min(iy9Var2.r, j4);
                    iy9Var2.J = min;
                    iy9Var2.L = 0L;
                    iy9Var2.M = min;
                    iy9Var2.b.setSurfaceTextureListener(null);
                    iy9Var2.b.setTransform(iy9Var2.h);
                    e94 e94Var = new e94(iy9Var2.a);
                    int i = xpc.m0;
                    o7f.p(!e94Var.A);
                    e94Var.C = false;
                    r94 a = e94Var.a();
                    iy9Var2.X = a;
                    a.s1(iy9Var2.b);
                    r94 r94Var = iy9Var2.X;
                    Uri fromFile = Uri.fromFile(iy9Var2.W);
                    bz6 bz6Var = new bz6();
                    ez6 ez6Var = new ez6();
                    List list = Collections.EMPTY_LIST;
                    zu5 zu5Var = bv5.b;
                    li9 li9Var = li9.e;
                    gz6 gz6Var2 = new gz6();
                    jz6 jz6Var = jz6.d;
                    if (ez6Var.b != null && ez6Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    o7f.p(z);
                    if (fromFile != null) {
                        if (ez6Var.a != null) {
                            fz6Var = new fz6(ez6Var);
                        } else {
                            fz6Var = null;
                        }
                        c = 1;
                        gz6Var = gz6Var2;
                        iz6Var = new iz6(fromFile, null, fz6Var, null, list, null, li9Var, -9223372036854775807L);
                    } else {
                        c = 1;
                        gz6Var = gz6Var2;
                        iz6Var = null;
                    }
                    r94Var.q0(new nz6("", new cz6(bz6Var), iz6Var, new hz6(gz6Var), vz6.M, jz6Var));
                    iy9Var2.X.n0(0);
                    iy9Var2.X.R(1.0f);
                    iy9Var2.X.y(iy9Var2.a0);
                    iy9Var2.X.a();
                    iy9Var2.X.k1(iy9Var2.L);
                    iy9Var2.m.b("preview player prepared: durationMs=" + iy9Var2.J + ", trim=" + iy9Var2.L + ".." + iy9Var2.M);
                    iy9Var2.x(5);
                    xl4 xl4Var = iy9Var2.d;
                    long j5 = iy9Var2.J;
                    long j6 = iy9Var2.L;
                    long j7 = iy9Var2.M;
                    ((r) xl4Var.b).x.setProgress(((float) j5) / 60000.0f);
                    r rVar = (r) xl4Var.b;
                    rVar.l0 = false;
                    rVar.J.setAlpha(0.0f);
                    r rVar2 = (r) xl4Var.b;
                    if (rVar2.W == null) {
                        iy9 iy9Var3 = rVar2.Q;
                        if (iy9Var3 == null) {
                            file = null;
                        } else {
                            iy9.v();
                            file = iy9Var3.W;
                        }
                        if (file != null) {
                            r rVar3 = (r) xl4Var.b;
                            rVar3.V = rVar3.i(file, j5, null);
                            r rVar4 = (r) xl4Var.b;
                            bpc bpcVar = rVar4.V;
                            if (j6 > 0) {
                                j = j6;
                            } else {
                                j = -1;
                            }
                            bpcVar.a = j;
                            if (j7 < j5) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            bpcVar.b = j2;
                            uv7 f = uv7.f(rVar4.h);
                            Integer valueOf = Integer.valueOf(((r) xl4Var.b).n);
                            bpc bpcVar2 = ((r) xl4Var.b).V;
                            String absolutePath = file.getAbsolutePath();
                            ArrayList arrayList = new ArrayList();
                            Object[] objArr = new Object[4];
                            objArr[0] = valueOf;
                            objArr[c] = bpcVar2;
                            objArr[2] = absolutePath;
                            objArr[3] = arrayList;
                            f.k(164, objArr);
                            float max = (float) Math.max(1L, j5);
                            float f2 = ((float) j6) / max;
                            float f3 = ((float) j7) / max;
                            nx5 nx5Var = ((r) xl4Var.b).b;
                            if (nx5Var != null && (ws1Var = ((om1) nx5Var).b.a0) != null && (ercVar = ws1Var.g1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f2));
                                ercVar.b = max2;
                                ercVar.c = Math.max(max2, Math.min(1.0f, f3));
                                ercVar.invalidate();
                            }
                        }
                    }
                    iy9Var2.r();
                    return;
                }
                return;
        }
    }
}
