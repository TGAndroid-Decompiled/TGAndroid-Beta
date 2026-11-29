package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;
public final class zs9 implements Runnable {
    public final byte a;
    public final ku9 b;

    public zs9(ku9 ku9Var, byte b) {
        this.a = b;
        this.b = ku9Var;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        boolean z4;
        String str;
        Surface surface;
        ju9 ju9Var;
        byte b = this.a;
        byte b2 = 2;
        ku9 ku9Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new zs9(ku9Var, (byte) 1));
                return;
            case 1:
                ct9.a0.remove(ku9Var);
                return;
            case 2:
                x01 x01Var = ku9Var.e;
                ArrayDeque arrayDeque = ku9Var.j;
                if (!ku9Var.h && ku9Var.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    ju9 ju9Var2 = ku9Var.g;
                    if (ju9Var2 != null && ju9Var2.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = -1;
                    if (z) {
                        ku9Var.p = -1L;
                    } else {
                        j2 = ku9Var.p;
                        if (j2 < 0) {
                            ku9Var.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    if (!z && elapsedRealtime - j2 >= 1500) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 != ku9Var.o) {
                        ku9Var.o = z2;
                        ku9Var.q = elapsedRealtime;
                        if (z2) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        ku9Var.c("video ".concat(str));
                        v74 v74Var = ku9Var.f;
                        if (z2 && (ju9Var = ku9Var.g) != null) {
                            surface = ju9Var.getSurface();
                        } else {
                            surface = null;
                        }
                        v74Var.r1(surface);
                        x01Var.getClass();
                        if (!z2) {
                            b2 = 1;
                        }
                        x01Var.E = b2;
                    }
                    int l0 = ku9Var.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        ku9Var.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = ku9Var.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, ku9Var.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    if (ku9Var.f.h() == 3 && ku9Var.f.s()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j3 = ku9Var.q;
                    if (j3 >= 0 && elapsedRealtime - j3 < 500) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (j >= 0 && (z3 || !z4)) {
                        x01Var.p = j;
                        boolean z5 = x01Var.q;
                        x01Var.q = z3;
                        if (z3 && !x01Var.t) {
                            x01Var.t = true;
                            x01Var.B();
                        }
                        if (x01Var.c != 4 && x01Var.g < 0 && x01Var.f >= 0) {
                            if (z3) {
                                x01Var.u = false;
                            } else if (x01Var.t && !x01Var.h && !x01Var.u) {
                                x01Var.h = true;
                                x01Var.i++;
                                m01 m01Var = x01Var.a;
                                StringBuilder o = um8.o(j, "stall at ", ", buffered to ");
                                o.append(x01Var.f);
                                m01Var.c(o.toString());
                                x01Var.E();
                                x01Var.j();
                                x01Var.w();
                            }
                            if (z3 && !z5 && x01Var.h) {
                                x01Var.h = false;
                            }
                            x01Var.E();
                            x01Var.j();
                            x01Var.w();
                        } else {
                            x01Var.E();
                        }
                    }
                    ku9Var.b.postDelayed(ku9Var.n, 100L);
                    return;
                }
                return;
            default:
                if (!ku9Var.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(ti8.c.a, 144179200);
                    md3.a(200, 0, "bufferForPlaybackMs", "0");
                    md3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    md3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    md3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    md3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    md3.a(200, 0, "bufferForPlaybackMs", "0");
                    md3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    md3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    md3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    md3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    md3 md3Var = new md3(new cg0(), 1000, 1000, 30000, 30000, 200, 200, 200, 200, true, hashMap);
                    Context context = a.b;
                    j74 j74Var = new j74(context, new pd3(new wd3(a.b), (byte) 4), new a10(context, (byte) 1));
                    Looper looper = ku9Var.a.getLooper();
                    kze.p(!j74Var.A);
                    looper.getClass();
                    j74Var.i = looper;
                    j74Var.b(md3Var);
                    v74 a = j74Var.a();
                    ku9Var.f = a;
                    a.i0(new o00(3, 0, 1, 1, false, 0, true), false);
                    ku9Var.f.R(ku9Var.i);
                    ku9Var.f.m.a(new b40(ku9Var, (byte) 2));
                    ju9 ju9Var3 = ku9Var.g;
                    if (ju9Var3 != null && ku9Var.o) {
                        ku9Var.f.r1(ju9Var3.getSurface());
                    }
                    ku9Var.f.V(true);
                    x01 x01Var2 = ku9Var.e;
                    if (x01Var2.c == 0) {
                        x01Var2.a.c("start");
                        x01Var2.y();
                    }
                    ku9Var.b.postDelayed(ku9Var.n, 100L);
                    return;
                }
                return;
        }
    }
}
