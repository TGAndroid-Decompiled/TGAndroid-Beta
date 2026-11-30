package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;
public final class yt9 implements Runnable {
    public final byte a;
    public final jv9 b;

    public yt9(jv9 jv9Var, byte b) {
        this.a = b;
        this.b = jv9Var;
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
        iv9 iv9Var;
        byte b = this.a;
        byte b2 = 2;
        jv9 jv9Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new yt9(jv9Var, (byte) 1));
                return;
            case 1:
                bu9.a0.remove(jv9Var);
                return;
            case 2:
                yz0 yz0Var = jv9Var.e;
                ArrayDeque arrayDeque = jv9Var.j;
                if (!jv9Var.h && jv9Var.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    iv9 iv9Var2 = jv9Var.g;
                    if (iv9Var2 != null && iv9Var2.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = -1;
                    if (z) {
                        jv9Var.p = -1L;
                    } else {
                        j2 = jv9Var.p;
                        if (j2 < 0) {
                            jv9Var.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    if (!z && elapsedRealtime - j2 >= 1500) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 != jv9Var.o) {
                        jv9Var.o = z2;
                        jv9Var.q = elapsedRealtime;
                        if (z2) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        jv9Var.c("video ".concat(str));
                        d74 d74Var = jv9Var.f;
                        if (z2 && (iv9Var = jv9Var.g) != null) {
                            surface = iv9Var.getSurface();
                        } else {
                            surface = null;
                        }
                        d74Var.r1(surface);
                        yz0Var.getClass();
                        if (!z2) {
                            b2 = 1;
                        }
                        yz0Var.E = b2;
                    }
                    int l0 = jv9Var.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        jv9Var.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = jv9Var.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, jv9Var.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    if (jv9Var.f.h() == 3 && jv9Var.f.s()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j3 = jv9Var.q;
                    if (j3 >= 0 && elapsedRealtime - j3 < 500) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (j >= 0 && (z3 || !z4)) {
                        yz0Var.p = j;
                        boolean z5 = yz0Var.q;
                        yz0Var.q = z3;
                        if (z3 && !yz0Var.t) {
                            yz0Var.t = true;
                            yz0Var.B();
                        }
                        if (yz0Var.c != 4 && yz0Var.g < 0 && yz0Var.f >= 0) {
                            if (z3) {
                                yz0Var.u = false;
                            } else if (yz0Var.t && !yz0Var.h && !yz0Var.u) {
                                yz0Var.h = true;
                                yz0Var.i++;
                                nz0 nz0Var = yz0Var.a;
                                StringBuilder o = tn8.o(j, "stall at ", ", buffered to ");
                                o.append(yz0Var.f);
                                nz0Var.c(o.toString());
                                yz0Var.E();
                                yz0Var.j();
                                yz0Var.w();
                            }
                            if (z3 && !z5 && yz0Var.h) {
                                yz0Var.h = false;
                            }
                            yz0Var.E();
                            yz0Var.j();
                            yz0Var.w();
                        } else {
                            yz0Var.E();
                        }
                    }
                    jv9Var.b.postDelayed(jv9Var.n, 100L);
                    return;
                }
                return;
            default:
                if (!jv9Var.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(sj8.c.a, 144179200);
                    qc3.a(200, 0, "bufferForPlaybackMs", "0");
                    qc3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    qc3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    qc3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    qc3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    qc3.a(200, 0, "bufferForPlaybackMs", "0");
                    qc3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    qc3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    qc3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    qc3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    qc3 qc3Var = new qc3(new cf0(), 1000, 1000, 30000, 30000, 200, 200, 200, 200, true, hashMap);
                    Context context = a.b;
                    q64 q64Var = new q64(context, new tc3(new ad3(a.b), (byte) 4), new a00(context, (byte) 1));
                    Looper looper = jv9Var.a.getLooper();
                    u0f.p(!q64Var.A);
                    looper.getClass();
                    q64Var.i = looper;
                    q64Var.b(qc3Var);
                    d74 a = q64Var.a();
                    jv9Var.f = a;
                    a.i0(new nz(3, 0, 1, 1, false, 0, true), false);
                    jv9Var.f.R(jv9Var.i);
                    jv9Var.f.m.a(new b30(jv9Var, (byte) 2));
                    iv9 iv9Var3 = jv9Var.g;
                    if (iv9Var3 != null && jv9Var.o) {
                        jv9Var.f.r1(iv9Var3.getSurface());
                    }
                    jv9Var.f.V(true);
                    yz0 yz0Var2 = jv9Var.e;
                    if (yz0Var2.c == 0) {
                        yz0Var2.a.c("start");
                        yz0Var2.y();
                    }
                    jv9Var.b.postDelayed(jv9Var.n, 100L);
                    return;
                }
                return;
        }
    }
}
