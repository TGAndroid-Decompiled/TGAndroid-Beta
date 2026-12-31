package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Trace;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.z;
public final class ys9 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public ys9(long j, long[] jArr) {
        this.a = (byte) 2;
        this.b = j;
        this.c = jArr;
    }

    @Override
    public final void run() {
        st9 c;
        boolean z;
        boolean z2;
        sw6 sw6Var;
        File file;
        long j;
        long j2;
        xr1 xr1Var;
        fx1 fx1Var;
        pw6 pw6Var;
        jeb jebVar;
        int i = 0;
        switch (this.a) {
            case 0:
                kt9 kt9Var = (kt9) this.c;
                long j3 = this.b;
                if (kt9Var.l0 == 4) {
                    kt9Var.W = j3;
                    long min = Math.min(kt9Var.t, j3);
                    kt9Var.N = min;
                    kt9Var.S = 0L;
                    kt9Var.T = min;
                    kt9Var.b.setSurfaceTextureListener(null);
                    kt9Var.b.setTransform(kt9Var.h);
                    o74 o74Var = new o74(kt9Var.a);
                    int i2 = bof.s0;
                    o74Var.b();
                    e84 a = o74Var.a();
                    kt9Var.e0 = a;
                    a.v1(kt9Var.b);
                    if (kt9Var.n == null) {
                        c = null;
                    } else {
                        int j4 = kt9Var.c0.j();
                        int i3 = kt9Var.c0.i();
                        c = st9.c(kt9Var.n.b(j4, i3), j4, i3, 90000);
                    }
                    if (c != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    kt9Var.j0 = z;
                    if (z) {
                        kt9Var.e0.r1(Collections.singletonList(new qr9(c, 0L, false)));
                    }
                    e84 e84Var = kt9Var.e0;
                    Uri fromFile = Uri.fromFile(kt9Var.d0);
                    lw6 lw6Var = new lw6();
                    ow6 ow6Var = new ow6();
                    List list = Collections.EMPTY_LIST;
                    mp4 mp4Var = vr5.b;
                    wd9 wd9Var = wd9.e;
                    qw6 qw6Var = new qw6();
                    tw6 tw6Var = tw6.d;
                    if (ow6Var.b != null && ow6Var.a == null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    a7i.q(z2);
                    if (fromFile != null) {
                        if (ow6Var.a != null) {
                            pw6Var = new pw6(ow6Var);
                        } else {
                            pw6Var = null;
                        }
                        sw6Var = new sw6(fromFile, null, pw6Var, null, list, null, wd9Var, -9223372036854775807L);
                    } else {
                        sw6Var = null;
                    }
                    e84Var.q0(new ww6("", new mw6(lw6Var), sw6Var, new rw6(qw6Var), ex6.M, tw6Var));
                    kt9Var.e0.n0(0);
                    kt9Var.e0.R(1.0f);
                    kt9Var.e0.y(kt9Var.k0);
                    kt9Var.e0.a();
                    kt9Var.e0.l1(kt9Var.S);
                    kt9Var.o.b("preview player prepared: durationMs=" + kt9Var.N + ", trim=" + kt9Var.S + ".." + kt9Var.T);
                    kt9Var.F(5);
                    lh3 lh3Var = kt9Var.d;
                    long j5 = kt9Var.N;
                    long j6 = kt9Var.S;
                    long j7 = kt9Var.T;
                    s sVar = (s) lh3Var.b;
                    sVar.T0 = false;
                    sVar.S0 = false;
                    sVar.R0 = false;
                    sVar.H.setProgress(((float) j5) / 60000.0f);
                    s sVar2 = (s) lh3Var.b;
                    sVar2.n0 = false;
                    sVar2.O.setAlpha(0.0f);
                    s sVar3 = (s) lh3Var.b;
                    if (sVar3.f0 == null) {
                        kt9 kt9Var2 = sVar3.W;
                        if (kt9Var2 == null) {
                            file = null;
                        } else {
                            kt9.E();
                            file = kt9Var2.d0;
                        }
                        if (file != null) {
                            s sVar4 = (s) lh3Var.b;
                            sVar4.e0 = sVar4.o(file, j5, null);
                            s sVar5 = (s) lh3Var.b;
                            bmf bmfVar = sVar5.e0;
                            if (j6 > 0) {
                                j = j6;
                            } else {
                                j = -1;
                            }
                            bmfVar.a = j;
                            if (j7 < j5) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            bmfVar.b = j2;
                            ws7.f(sVar5.n).k(164, Integer.valueOf(((s) lh3Var.b).r), ((s) lh3Var.b).e0, file.getAbsolutePath(), ((s) lh3Var.b).W.n(j5));
                            float max = (float) Math.max(1L, j5);
                            float f = ((float) j6) / max;
                            float f2 = ((float) j7) / max;
                            su5 su5Var = ((s) lh3Var.b).b;
                            if (su5Var != null && (xr1Var = ((xl1) su5Var).b.e0) != null && (fx1Var = xr1Var.j1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f));
                                fx1Var.b = max2;
                                fx1Var.c = Math.max(max2, Math.min(1.0f, f2));
                                fx1Var.invalidate();
                            }
                        }
                    }
                    kt9Var.z();
                    return;
                }
                return;
            case 1:
                pm.h3(new ys9(this.b, p4i.d((File) this.c)));
                return;
            case 2:
                long j8 = this.b;
                long[] jArr = (long[]) this.c;
                rt9.b.remove(Long.valueOf(j8));
                if (jArr != null) {
                    rt9.a.put(Long.valueOf(j8), jArr);
                    ArrayList arrayList = (ArrayList) rt9.c.remove(Long.valueOf(j8));
                    if (arrayList != null) {
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((Runnable) obj).run();
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                q6a q6aVar = (q6a) this.c;
                long j9 = this.b;
                HashSet hashSet = q6aVar.Y1;
                hashSet.remove(Long.valueOf(j9));
                q6aVar.S1.b(true, hashSet, new k6a(q6aVar, (byte) 4), null);
                q6aVar.e1(true, false);
                return;
            case 4:
                ((x0) this.c).a(Long.valueOf(this.b));
                return;
            case 5:
                j41.b0((n2b) this.c).I(2131624238, rf6.M0(2131750099, null), rf6.H(',', "Gift2Converted", (int) this.b)).k(true);
                return;
            case 6:
                j41.b0((t4b) this.c).I(2131624238, rf6.M0(2131750099, null), rf6.H(',', "Gift2ConvertedChannel", (int) this.b)).k(true);
                return;
            case 7:
                e l0 = t4b.l0(true, gg7.w1(((t8b) this.c).a).O0(Long.valueOf(-this.b)));
                e R = LaunchActivity.R();
                if (R != 0) {
                    neb nebVar = neb.K2;
                    if (nebVar != null && nebVar.d) {
                        ?? obj2 = new Object();
                        obj2.a = true;
                        R.showAsSheet(l0, obj2);
                        return;
                    }
                    R.presentFragment(l0);
                    return;
                }
                return;
            case 8:
                long j10 = this.b;
                wi7 wi7Var = ((e9b) this.c).b;
                SQLiteDatabase sQLiteDatabase = wi7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j10).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    wi7Var.p(th, true);
                    return;
                }
            case 9:
                ncb ncbVar = (ncb) this.c;
                long j11 = this.b;
                Context context = ncbVar.getContext();
                tcb tcbVar = ncbVar.d0;
                e eVar = tcbVar.i1;
                int i4 = tcb.W1;
                sk.P(context, eVar, tcbVar.K0, new g02(ncbVar, j11, (byte) 14));
                return;
            case 10:
                neb nebVar2 = (neb) this.c;
                long j12 = this.b;
                jeb jebVar2 = nebVar2.J;
                if (jebVar2 != null) {
                    jebVar2.f(true);
                    nebVar2.J = null;
                }
                feb febVar = nebVar2.y;
                if (febVar != null) {
                    jebVar = febVar.a(j12);
                } else {
                    jebVar = null;
                }
                nebVar2.J = jebVar;
                if (jebVar != null) {
                    nebVar2.N = jebVar.a;
                    nebVar2.r.c();
                    beb bebVar = nebVar2.l0;
                    boolean z3 = nebVar2.N;
                    if (!z3 && z3) {
                        i = -14737633;
                    }
                    bebVar.setBackgroundColor(i);
                    nebVar2.L.set(nebVar2.J.c);
                    jeb jebVar3 = nebVar2.J;
                    nebVar2.K = jebVar3.b;
                    jebVar3.e();
                    if (oia.o() > 1) {
                        a3i.e(360928);
                    }
                }
                nebVar2.y = null;
                Activity activity = nebVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).B0.post(new xcb(nebVar2, (byte) 6));
                    return;
                } else {
                    nebVar2.p(true);
                    return;
                }
            case 11:
                long j13 = this.b;
                hze hzeVar = ((oze) this.c).a;
                if (hzeVar != null) {
                    hzeVar.u(j13, false);
                    return;
                }
                return;
            case 12:
                ((VideoPlayerHolderBase) this.c).lambda$seekTo$11(this.b);
                return;
            default:
                z zVar = (z) this.c;
                long j14 = this.b;
                Trace.beginSection("WidgetSandbox:Destroy");
                try {
                    zVar.c.d(j14);
                    return;
                } finally {
                    Trace.endSection();
                }
        }
    }

    public ys9(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
