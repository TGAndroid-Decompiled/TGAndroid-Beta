package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class wz9 implements d11 {
    public final HandlerThread a;
    public final Handler b;
    public final a21 c;
    public final qz9 d;
    public final o11 e;
    public ea4 f;
    public vz9 g;
    public boolean h;
    public boolean l;
    public float i = 1.0f;
    public final ArrayDeque j = new ArrayDeque();
    public long k = -1;
    public int m = -1;
    public final ry9 n = new ry9(this, (byte) 2);
    public boolean o = true;
    public long p = -1;
    public long q = -1;

    public wz9(int i, h4c h4cVar, int i2, qz9 qz9Var) {
        this.d = qz9Var;
        HandlerThread handlerThread = new HandlerThread("RtmpStreamPlayer");
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        this.c = new a21(i, h4cVar, i2, true, new ig2(this, (byte) 5), new tb9(this, (byte) 18));
        this.e = new o11(this, false);
    }

    @Override
    public final void a(String str) {
        if (y21.a) {
            tg4.b("[RtmpStream] ".concat(str));
        }
    }

    @Override
    public final void b(float f) {
        ea4 ea4Var = this.f;
        if (ea4Var != null) {
            ea4Var.c(new zn8(f));
        }
    }

    @Override
    public final void c(k11 k11Var) {
        int i;
        boolean z;
        boolean z2;
        iz6 iz6Var;
        egi egiVar;
        fz6 fz6Var;
        ArrayDeque arrayDeque = this.j;
        if (this.f != null) {
            byte[] bArr = k11Var.c;
            int i2 = k11Var.b;
            long j = k11Var.a;
            qe0 a = qe0.a(k11Var.d, bArr);
            if (a != null && (i = a.c) > 0) {
                byte[] bArr2 = k11Var.c;
                int i3 = a.b;
                x61 x61Var = new x61(Arrays.copyOfRange(bArr2, i3, i + i3));
                e58 e58Var = new e58(new dm9((byte) 9), (byte) 25);
                Object obj = new Object();
                k4i k4iVar = new k4i((byte) 18);
                Uri parse = Uri.parse("tgstream://part/" + j);
                nz6 nz6Var = nz6.g;
                bz6 bz6Var = new bz6();
                ez6 ez6Var = new ez6();
                List list = Collections.EMPTY_LIST;
                xr4 xr4Var = dv5.b;
                oh9 oh9Var = oh9.e;
                gz6 gz6Var = new gz6();
                jz6 jz6Var = jz6.d;
                if (ez6Var.b != null && ez6Var.a == null) {
                    z = false;
                } else {
                    z = true;
                }
                evh.q(z);
                ev3 ev3Var = null;
                if (parse != null) {
                    if (ez6Var.a != null) {
                        fz6Var = new fz6(ez6Var);
                    } else {
                        fz6Var = null;
                    }
                    z2 = false;
                    iz6Var = new iz6(parse, null, fz6Var, null, list, null, oh9Var, -9223372036854775807L);
                } else {
                    z2 = false;
                    iz6Var = null;
                }
                nz6 nz6Var2 = new nz6("", new cz6(bz6Var), iz6Var, new hz6(gz6Var), vz6.M, jz6Var);
                nz6Var2.b.getClass();
                boolean z3 = z2;
                nz6Var2.b.getClass();
                fz6 fz6Var2 = nz6Var2.b.c;
                if (fz6Var2 == null) {
                    egiVar = ev3.u;
                } else {
                    synchronized (obj) {
                        if (!fz6Var2.equals(null)) {
                            ev3Var = bl2.j(fz6Var2);
                        }
                        ev3Var.getClass();
                        egiVar = ev3Var;
                    }
                }
                v49 v49Var = new v49(nz6Var2, x61Var, e58Var, egiVar, k4iVar, 1048576, null);
                if (i2 != this.m) {
                    StringBuilder sb = new StringBuilder("quality ");
                    du2.w(sb, this.m, " -> ", i2, " at ");
                    sb.append(j);
                    a(sb.toString());
                    this.m = i2;
                }
                boolean isEmpty = arrayDeque.isEmpty();
                ea4 ea4Var = this.f;
                ea4Var.B1();
                List singletonList = Collections.singletonList(v49Var);
                ea4Var.B1();
                ea4Var.Q0(ea4Var.p.size(), singletonList);
                arrayDeque.addLast(Long.valueOf(j));
                long j2 = 0;
                if (isEmpty) {
                    long j3 = this.k;
                    if (j3 >= 0) {
                        j2 = Math.max(0L, j3 - j);
                    }
                    this.k = -1L;
                    this.f.k1(z3 ? 1 : 0, j2, z3);
                    this.f.a();
                    return;
                } else if (this.l) {
                    this.l = z3;
                    this.f.k1(arrayDeque.size() - 1, 0L, z3);
                    return;
                } else {
                    return;
                }
            }
            a("bad part " + j);
        }
    }

    @Override
    public final void d(long j) {
        if (this.f == null) {
            return;
        }
        this.j.clear();
        this.f.t();
        this.k = j;
    }

    @Override
    public final void e(u01 u01Var) {
        this.c.b(u01Var);
    }

    @Override
    public final void f() {
        qz9 qz9Var = this.d;
        if (qz9Var != null) {
            qz9Var.onRejoinRequested();
        }
    }

    @Override
    public final long h() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final oi i(h11 h11Var, g11 g11Var) {
        return this.c.a(h11Var, g11Var);
    }

    @Override
    public final c11 j(Runnable runnable, long j) {
        pz9 pz9Var = new pz9(this, runnable, (byte) 0);
        this.b.postDelayed(pz9Var, Math.max(0L, j));
        return new dx9(this, pz9Var, (byte) 1);
    }

    public final void k(boolean z) {
        this.b.post(new dc8(this, z, (byte) 8));
    }

    public final void l(vz9 vz9Var, Runnable runnable) {
        if (!this.b.post(new d89(this, vz9Var, runnable, (byte) 17)) && runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final void g(long j, int i, long j2) {
    }
}
