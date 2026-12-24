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
public final class yx9 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;

    public yx9(long j, long[] jArr) {
        this.a = (byte) 3;
        this.b = j;
        this.c = jArr;
    }

    @Override
    public final void run() {
        n7a c;
        boolean z;
        boolean z2;
        n67 n67Var;
        File file;
        long j;
        long j2;
        lu1 lu1Var;
        h02 h02Var;
        k67 k67Var;
        ovb ovbVar;
        int i = 0;
        switch (this.a) {
            case 0:
                ly9 ly9Var = (ly9) this.c;
                el.I(ly9Var.getParentActivity(), this.b, new dw8(ly9Var, (byte) 10), ly9Var.getResourceProvider());
                return;
            case 1:
                f7a f7aVar = (f7a) this.c;
                long j3 = this.b;
                if (f7aVar.k0 == 4) {
                    f7aVar.W = j3;
                    long min = Math.min(f7aVar.t, j3);
                    f7aVar.N = min;
                    f7aVar.S = 0L;
                    f7aVar.T = min;
                    f7aVar.b.setSurfaceTextureListener(null);
                    f7aVar.b.setTransform(f7aVar.h);
                    kd4 kd4Var = new kd4(f7aVar.a);
                    int i2 = m2d.s0;
                    kd4Var.b();
                    ae4 a = kd4Var.a();
                    f7aVar.e0 = a;
                    a.v1(f7aVar.b);
                    if (f7aVar.n == null) {
                        c = null;
                    } else {
                        int j4 = f7aVar.c0.j();
                        int i3 = f7aVar.c0.i();
                        c = n7a.c(f7aVar.n.a(j4, i3), j4, i3, 90000);
                    }
                    if (c != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    f7aVar.i0 = z;
                    if (z) {
                        f7aVar.e0.r1(Collections.singletonList(new l5a(c, 0L, false)));
                    }
                    ae4 ae4Var = f7aVar.e0;
                    Uri fromFile = Uri.fromFile(f7aVar.d0);
                    g67 g67Var = new g67();
                    j67 j67Var = new j67();
                    List list = Collections.EMPTY_LIST;
                    bw4 bw4Var = b16.b;
                    zq9 zq9Var = zq9.e;
                    l67 l67Var = new l67();
                    o67 o67Var = o67.d;
                    if (j67Var.b != null && j67Var.a == null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    alf.q(z2);
                    if (fromFile != null) {
                        if (j67Var.a != null) {
                            k67Var = new k67(j67Var);
                        } else {
                            k67Var = null;
                        }
                        n67Var = new n67(fromFile, null, k67Var, null, list, null, zq9Var, -9223372036854775807L);
                    } else {
                        n67Var = null;
                    }
                    ae4Var.q0(new s67("", new h67(g67Var), n67Var, new m67(l67Var), a77.M, o67Var));
                    f7aVar.e0.n0(0);
                    f7aVar.e0.R(1.0f);
                    f7aVar.e0.y(f7aVar.j0);
                    f7aVar.e0.d();
                    f7aVar.e0.l1(f7aVar.S);
                    f7aVar.o.b("preview player prepared: durationMs=" + f7aVar.N + ", trim=" + f7aVar.S + ".." + f7aVar.T);
                    f7aVar.D(5);
                    oo4 oo4Var = f7aVar.d;
                    long j5 = f7aVar.N;
                    long j6 = f7aVar.S;
                    long j7 = f7aVar.T;
                    ((s) oo4Var.b).y.setProgress(((float) j5) / 60000.0f);
                    s sVar = (s) oo4Var.b;
                    sVar.m0 = false;
                    sVar.N.setAlpha(0.0f);
                    s sVar2 = (s) oo4Var.b;
                    if (sVar2.e0 == null) {
                        f7a f7aVar2 = sVar2.V;
                        if (f7aVar2 == null) {
                            file = null;
                        } else {
                            f7a.C();
                            file = f7aVar2.d0;
                        }
                        if (file != null) {
                            s sVar3 = (s) oo4Var.b;
                            sVar3.d0 = sVar3.o(file, j5, null);
                            s sVar4 = (s) oo4Var.b;
                            n0d n0dVar = sVar4.d0;
                            if (j6 > 0) {
                                j = j6;
                            } else {
                                j = -1;
                            }
                            n0dVar.a = j;
                            if (j7 < j5) {
                                j2 = j7;
                            } else {
                                j2 = -1;
                            }
                            n0dVar.b = j2;
                            j38.f(sVar4.n).k(164, Integer.valueOf(((s) oo4Var.b).r), ((s) oo4Var.b).d0, file.getAbsolutePath(), ((s) oo4Var.b).V.m(j5));
                            float max = (float) Math.max(1L, j5);
                            float f = ((float) j6) / max;
                            float f2 = ((float) j7) / max;
                            x36 x36Var = ((s) oo4Var.b).b;
                            if (x36Var != null && (lu1Var = ((ho1) x36Var).b.e0) != null && (h02Var = lu1Var.j1) != null) {
                                float max2 = Math.max(0.0f, Math.min(1.0f, f));
                                h02Var.b = max2;
                                h02Var.c = Math.max(max2, Math.min(1.0f, f2));
                                h02Var.invalidate();
                            }
                        }
                    }
                    f7aVar.x();
                    return;
                }
                return;
            case 2:
                cn.g3(new yx9(this.b, sif.d((File) this.c)));
                return;
            case 3:
                long j8 = this.b;
                long[] jArr = (long[]) this.c;
                m7a.b.remove(Long.valueOf(j8));
                if (jArr != null) {
                    m7a.a.put(Long.valueOf(j8), jArr);
                    ArrayList arrayList = (ArrayList) m7a.c.remove(Long.valueOf(j8));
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
            case 4:
                gla glaVar = (gla) this.c;
                long j9 = this.b;
                HashSet hashSet = glaVar.Y1;
                hashSet.remove(Long.valueOf(j9));
                glaVar.S1.b(true, hashSet, new bla(glaVar, (byte) 4), null);
                glaVar.e1(true, false);
                return;
            case 5:
                ((x0) this.c).a(Long.valueOf(this.b));
                return;
            case 6:
                d61.b0((djb) this.c).I(2131624238, xo6.M0(2131750100, null), xo6.H(',', "Gift2Converted", (int) this.b)).k(true);
                return;
            case 7:
                d61.b0((llb) this.c).I(2131624238, xo6.M0(2131750100, null), xo6.H(',', "Gift2ConvertedChannel", (int) this.b)).k(true);
                return;
            case 8:
                e l0 = llb.l0(pq7.v1(((upb) this.c).a).N0(Long.valueOf(-this.b)), true);
                e R = LaunchActivity.R();
                if (R != 0) {
                    svb svbVar = svb.K2;
                    if (svbVar != null && svbVar.d) {
                        ?? obj2 = new Object();
                        obj2.a = true;
                        R.showAsSheet(l0, obj2);
                        return;
                    }
                    R.presentFragment(l0);
                    return;
                }
                return;
            case 9:
                long j10 = this.b;
                et7 et7Var = ((fqb) this.c).b;
                SQLiteDatabase sQLiteDatabase = et7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j10).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    et7Var.p(th, true);
                    return;
                }
            case 10:
                rtb rtbVar = (rtb) this.c;
                long j11 = this.b;
                Context context = rtbVar.getContext();
                wtb wtbVar = rtbVar.d0;
                e eVar = wtbVar.i1;
                int i4 = wtb.W1;
                el.P(context, eVar, wtbVar.K0, new l32(rtbVar, j11, (byte) 14));
                return;
            case 11:
                svb svbVar2 = (svb) this.c;
                long j12 = this.b;
                ovb ovbVar2 = svbVar2.J;
                if (ovbVar2 != null) {
                    ovbVar2.f(true);
                    svbVar2.J = null;
                }
                kvb kvbVar = svbVar2.y;
                if (kvbVar != null) {
                    ovbVar = kvbVar.b(j12);
                } else {
                    ovbVar = null;
                }
                svbVar2.J = ovbVar;
                if (ovbVar != null) {
                    svbVar2.N = ovbVar.a;
                    svbVar2.r.c();
                    gvb gvbVar = svbVar2.l0;
                    boolean z3 = svbVar2.N;
                    if (!z3 && z3) {
                        i = -14737633;
                    }
                    gvbVar.setBackgroundColor(i);
                    svbVar2.L.set(svbVar2.J.c);
                    ovb ovbVar3 = svbVar2.J;
                    svbVar2.K = ovbVar3.b;
                    ovbVar3.e();
                    if (yxa.o() > 1) {
                        ol6.e(360928);
                    }
                }
                svbVar2.y = null;
                Activity activity = svbVar2.b;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).B0.post(new bub(svbVar2, (byte) 6));
                    return;
                } else {
                    svbVar2.p(true);
                    return;
                }
            case 12:
                long j13 = this.b;
                ddc ddcVar = ((kdc) this.c).a;
                if (ddcVar != null) {
                    ddcVar.y(j13, false);
                    return;
                }
                return;
            case 13:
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

    public yx9(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
