package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class wo0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public wo0(gg7 gg7Var, qv0 qv0Var, ho0 ho0Var) {
        this.a = (byte) 3;
        this.b = gg7Var;
        this.c = qv0Var;
        this.d = ho0Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                pm.h3(new vd7(jxbVar, (yjf) obj3, tLObject, (gg7) obj, (yjf) obj2, (byte) 2));
                return;
            case 1:
                pm.h3(new vd7(jxbVar, (yjf) ((x0) obj3), tLObject, (gg7) obj, (yjf) ((se7) obj2), (byte) 3));
                return;
            case 2:
                kp0 kp0Var = (kp0) obj3;
                gg7 gg7Var = (gg7) obj;
                np0 np0Var = (np0) obj2;
                if (jxbVar != null) {
                    pm.h3(new e20(kp0Var, jxbVar, (byte) 13));
                    return;
                } else if (tLObject != null) {
                    gg7Var.d4((g8d) tLObject, false);
                    pm.h3(new mz(np0Var, (byte) 20));
                    return;
                } else {
                    return;
                }
            case 3:
                pm.h3(new vd7(tLObject, (gg7) obj, (qv0) obj3, (ho0) obj2, jxbVar));
                return;
            case 4:
                pm.h3(new ic7((zp0) obj3, (CountDownLatch) obj2, tLObject, (sp0) obj, (byte) 11));
                return;
            case 5:
                pm.h3(new ic7((zp0) obj3, (CountDownLatch) obj2, tLObject, (sp0) obj, (byte) 10));
                return;
            case 6:
                pm.h3(new ic7((k61) obj3, tLObject, (sy0) obj2, (wu0) obj, (byte) 14));
                return;
            case 7:
                pm.h3(new vd7((ww0) obj3, jxbVar, (String) obj2, (m2c) obj, tLObject, (byte) 5));
                return;
            case 8:
                pm.h3(new vd7((ww0) obj3, tLObject, (String[]) obj2, jxbVar, (bf) obj));
                return;
            case 9:
                pm.h3(new ic7((x51) obj3, tLObject, (lnb) obj2, (fw1) obj, (byte) 16));
                return;
            case 10:
                pm.h3(new vd7((e) ((yf1) obj3), (String) obj2, jxbVar, tLObject, (TLMethod) ((qvd) obj), (byte) 13));
                return;
            case 11:
                final yf1 yf1Var = (yf1) obj3;
                final bf bfVar = (bf) obj2;
                kzd kzdVar = (kzd) obj;
                yf1Var.getClass();
                if (jxbVar == null) {
                    pm.h3(new zv0(yf1Var, bfVar, (s8d) tLObject, (byte) 15));
                    return;
                } else if ("USERNAME_NOT_MODIFIED".equals(jxbVar.text)) {
                    pm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            bf bfVar2 = bfVar;
                            yf1 yf1Var2 = yf1Var;
                            yf1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        bfVar2.dismiss();
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                    yf1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        bfVar2.dismiss();
                                    } catch (Exception e2) {
                                        qe4.g(e2, true);
                                    }
                                    yf1Var2.t0();
                                    return;
                            }
                        }
                    });
                    return;
                } else if (!"USERNAME_PURCHASE_AVAILABLE".equals(jxbVar.text) && !"USERNAME_INVALID".equals(jxbVar.text)) {
                    pm.h3(new ic7(yf1Var, bfVar, jxbVar, kzdVar, (byte) 22));
                    return;
                } else {
                    pm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            bf bfVar2 = bfVar;
                            yf1 yf1Var2 = yf1Var;
                            yf1Var2.getClass();
                            switch (b2) {
                                case 0:
                                    try {
                                        bfVar2.dismiss();
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                    yf1Var2.finishFragment();
                                    return;
                                default:
                                    try {
                                        bfVar2.dismiss();
                                    } catch (Exception e2) {
                                        qe4.g(e2, true);
                                    }
                                    yf1Var2.t0();
                                    return;
                            }
                        }
                    });
                    return;
                }
            case 12:
                pm.h3(new ic7((sh1) obj3, (CountDownLatch) obj2, tLObject, (ph1) obj, (byte) 26));
                return;
            case 13:
                pm.h3(new ic7((sh1) obj3, (CountDownLatch) obj2, tLObject, (ph1) obj, (byte) 25));
                return;
            case 14:
                pm.h3(new vd7((e) ((ej1) obj3), (String) obj2, jxbVar, tLObject, (TLMethod) ((y1e) obj), (byte) 16));
                return;
            case 15:
                pm.h3(new ic7((wu1) obj3, (tq1) obj2, tLObject, (nv0) obj, (byte) 28));
                return;
            case 16:
                wu1 wu1Var = (wu1) obj3;
                y8e y8eVar = (y8e) obj;
                pm.h3(new qj0((bf[]) obj2, (byte) 3));
                if (jxbVar == null) {
                    wu1Var.getMessagesController().d4((g8d) tLObject, false);
                    return;
                } else {
                    pm.h3(new qo1(wu1Var, jxbVar, y8eVar, (byte) 1));
                    return;
                }
            case 17:
                wu1 wu1Var2 = (wu1) obj3;
                long[] jArr = (long[]) obj;
                pm.r((wo1) obj2);
                wu1Var2.A5.k.voiceTranscriptionRated = true;
                wu1Var2.getMessagesStorage().j2(z77.E0(wu1Var2.A5.k), wu1Var2.A5.j1(), wu1Var2.A5.k);
                zn1 zn1Var = new zn1(wu1Var2, (byte) 24);
                long j = 0;
                if (jArr[0] > 0) {
                    j = Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0]));
                }
                pm.i3(zn1Var, j);
                return;
            case 18:
                pm.h3(new vd7((e) ((ga2) obj3), (String) obj2, jxbVar, tLObject, (TLMethod) ((y1e) obj), (byte) 22));
                return;
            case 19:
                pm.h3(new qo1((mg2) obj3, (hub) obj2, (jnb) obj, (byte) 23));
                return;
            case 20:
                pm.h3(new vd7((zw2) obj3, jxbVar, tLObject, (ArrayList) obj2, (cbe) obj, (byte) 26));
                return;
            case 21:
                jl3 jl3Var = (jl3) obj3;
                jl3Var.getClass();
                pm.h3(new vd7((ss7) jl3Var, (Object) tLObject, (Object) ((t8d) obj2), (Object) ((elb) obj), jxbVar, (byte) 27));
                return;
            case 22:
                pm.h3(new pi3((jl3) obj3, (mkb) obj2, (LaunchActivity) obj, (byte) 1));
                return;
            case 23:
                pm.h3(new wo1((uw1) obj3, (bf[]) obj2, tLObject, (jt2) obj, (byte) 13));
                return;
            case 24:
                pm.h3(new wo1((r34) obj3, (gce) obj2, tLObject, (Runnable) obj, (byte) 14));
                return;
            case 25:
                pm.h3(new ih4((rj4) obj3, (bf) obj2, (mf7) obj, (byte) 4));
                return;
            case 26:
                pm.h3(new ih4((vp4) obj3, (e) obj2, (ArrayList) obj, (byte) 5));
                return;
            case 27:
                pm.h3(new t05((i15) obj3, tLObject, (t8d) obj2, (elb) obj, jxbVar, (byte) 1));
                return;
            case 28:
                rd5 rd5Var = (rd5) obj3;
                iqb iqbVar = (iqb) obj2;
                h4c h4cVar = (h4c) obj;
                if (tLObject != null) {
                    g8d g8dVar = (g8d) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < g8dVar.updates.size()) {
                            a2d a2dVar = g8dVar.updates.get(i);
                            if (a2dVar instanceof i4d) {
                                pm.h3(new wo1(rd5Var, iqbVar, h4cVar, (i4d) a2dVar, (byte) 29));
                            } else {
                                i++;
                            }
                        }
                    }
                    gg7.w1(rd5Var.m1.a).d4(g8dVar, false);
                    return;
                }
                pm.h3(new b85(rd5Var, jxbVar, (byte) 4));
                return;
            default:
                pm.h3(new t05((rd5) obj3, (bf) obj2, tLObject, (vje) obj, jxbVar));
                return;
        }
    }

    public wo0(yjf yjfVar, gg7 gg7Var, yjf yjfVar2, byte b) {
        this.a = b;
        this.c = yjfVar;
        this.b = gg7Var;
        this.d = yjfVar2;
    }

    public wo0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
