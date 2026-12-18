package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import j$.util.Objects;
import java.util.ArrayList;
public final class ylc {
    public int A;
    public boolean B;
    public final Context a;
    public final av2 b;
    public final boolean c;
    public final p97 d;
    public final y2a e;
    public final fzb f;
    public final long g;
    public final HandlerThread h;
    public final fzb i;
    public final ArrayList j;
    public final Object k;
    public final zpa l;
    public final ArrayList m;
    public final qw7 n;
    public final kv2 o;
    public final Object p;
    public final Object q;
    public final z40 r;
    public final Object s;
    public final hp9 t;
    public final boolean u;
    public boolean v;
    public long w;
    public int x;
    public RuntimeException y;
    public int z;

    public ylc(Context context, av2 av2Var, qlc qlcVar, pvf pvfVar, ui3 ui3Var, pf3 pf3Var, hp9 hp9Var, qw7 qw7Var, y2a y2aVar, pp2 pp2Var, fzb fzbVar, long j, LogSessionId logSessionId, boolean z) {
        this.a = context;
        this.b = av2Var;
        this.d = new p97(pf3Var, (byte) 16);
        this.t = hp9Var;
        this.e = y2aVar;
        this.f = fzbVar;
        this.g = j;
        this.n = qw7Var;
        this.u = z;
        StringBuilder p = wz8.p("Init ", Integer.toHexString(System.identityHashCode(this)), " [AndroidXMedia3/1.11.1] [");
        p.append(ovc.a);
        p.append("]");
        v0e.f("TransformerInternal", p.toString());
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.h = handlerThread;
        handlerThread.start();
        this.j = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.k = new Object();
        zpa zpaVar = new zpa(av2Var);
        uz5 uz5Var = av2Var.b;
        this.l = zpaVar;
        LogSessionId logSessionId2 = logSessionId;
        ke3 ke3Var = new ke3(context, new f63(new o97(context, (byte) 19)), logSessionId2);
        int i = 0;
        while (i < uz5Var.size()) {
            xlc xlcVar = new xlc(this, i, av2Var, qlcVar, pvfVar, ui3Var, pp2Var, logSessionId2);
            k04 k04Var = (k04) uz5Var.get(i);
            ArrayList arrayList = this.j;
            int i2 = qlcVar.d;
            boolean z2 = av2Var.f;
            ?? obj = new Object();
            obj.a = i2;
            obj.b = z2;
            ke3 ke3Var2 = ke3Var;
            arrayList.add(new fpa(k04Var, ke3Var2, obj, xlcVar, looper));
            this.x++;
            i++;
            logSessionId2 = logSessionId;
            ke3Var = ke3Var2;
        }
        this.c = this.x != uz5Var.size();
        this.p = new Object();
        this.o = new kv2();
        this.q = new Object();
        this.r = new Object();
        this.s = new Object();
        this.m = new ArrayList();
        this.i = new fzb(new Handler(looper, new fu3(this, (byte) 3)));
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ylc.a():void");
    }

    public final void b(int i, td4 td4Var) {
        boolean z;
        qw7 qw7Var;
        nz5 nz5Var = new nz5(4);
        for (int i2 = 0; i2 < this.j.size(); i2++) {
            fpa fpaVar = (fpa) this.j.get(i2);
            fpaVar.h();
            nz5Var.d(fpaVar.i.g());
        }
        int i3 = 1;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = this.B;
        td4 td4Var2 = null;
        if (!z2) {
            synchronized (this.s) {
                this.B = true;
            }
            v0e.f("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ovc.a + "] [" + h57.b() + "]");
            for (int i4 = 0; i4 < this.m.size(); i4++) {
                try {
                    ((j9a) this.m.get(i4)).o();
                } catch (RuntimeException e) {
                    if (td4Var2 == null) {
                        td4Var2 = td4.d(e);
                        this.y = e;
                    }
                }
            }
            for (int i5 = 0; i5 < this.j.size(); i5++) {
                try {
                    ((fpa) this.j.get(i5)).release();
                } catch (RuntimeException e2) {
                    if (td4Var2 == null) {
                        td4Var2 = td4.d(e2);
                        this.y = e2;
                    }
                }
            }
            try {
                qw7Var = this.n;
            } catch (RuntimeException e3) {
                if (td4Var2 == null) {
                    td4 d = td4.d(e3);
                    this.y = e3;
                    td4Var2 = d;
                }
            } catch (nw7 e4) {
                if (td4Var2 == null) {
                    td4Var2 = new td4("Muxer error", e4, 7001, 0);
                }
            }
            if (i != 0) {
                if (i != 1) {
                    i3 = 2;
                    if (i != 2) {
                        wzb.b(le9.l(i, "Unexpected end reason "));
                    }
                }
                qw7Var.b(i3);
                fzb fzbVar = this.i;
                HandlerThread handlerThread = this.h;
                Objects.requireNonNull(handlerThread);
                fzbVar.f(new stb(handlerThread, (byte) 26));
            }
            i3 = 0;
            qw7Var.b(i3);
            fzb fzbVar2 = this.i;
            HandlerThread handlerThread2 = this.h;
            Objects.requireNonNull(handlerThread2);
            fzbVar2.f(new stb(handlerThread2, (byte) 26));
        }
        if (z) {
            this.o.e();
            return;
        }
        if (td4Var == null) {
            td4Var = td4Var2;
        }
        if (td4Var != null) {
            if (z2) {
                v0e.h("TransformerInternal", "Export error after export ended", td4Var);
                return;
            }
            nif.q(this.f.a.post(new hsb(this, nz5Var, td4Var, (byte) 13)));
        } else if (!z2) {
            nif.q(this.f.a.post(new nic(this, nz5Var, (byte) 5)));
        }
    }

    public final void c(td4 td4Var) {
        synchronized (this.s) {
            if (this.B) {
                v0e.h("TransformerInternal", "Export error after export ended", td4Var);
                return;
            }
            e();
            this.i.d(td4Var, 4, 2, 0).b();
        }
    }

    public final void d() {
        if (this.B) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.j.size(); i3++) {
            ((k04) this.b.b.get(i3)).getClass();
            this.r.a = 0;
            int b = ((fpa) this.j.get(i3)).b(this.r);
            if (b != 2) {
                synchronized (this.q) {
                    this.z = b;
                    this.A = 0;
                }
                return;
            }
            i += this.r.a;
            i2++;
        }
        synchronized (this.q) {
            this.z = 2;
            this.A = i / i2;
        }
    }

    public final void e() {
        nif.p("Internal thread is dead.", this.h.isAlive());
    }
}
