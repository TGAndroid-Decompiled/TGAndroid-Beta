package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
public final class xlc implements my {
    public final int a;
    public final j04 b;
    public final av2 c;
    public final qlc d;
    public final pvf e;
    public final ui3 f;
    public final pp2 g;
    public final LogSessionId h;
    public long i;
    public final ylc j;

    public xlc(ylc ylcVar, int i, av2 av2Var, qlc qlcVar, pvf pvfVar, ui3 ui3Var, pp2 pp2Var, LogSessionId logSessionId) {
        this.j = ylcVar;
        this.a = i;
        this.b = (j04) ((k04) av2Var.b.get(i)).a.get(0);
        this.c = av2Var;
        this.d = qlcVar;
        this.e = pvfVar;
        this.f = ui3Var;
        this.g = pp2Var;
        this.h = logSessionId;
    }

    @Override
    public final void a(td4 td4Var) {
        this.j.c(td4Var);
    }

    public final void b(ew4 ew4Var) {
        boolean z;
        boolean z2;
        ew4 ew4Var2;
        long j;
        int i;
        boolean z3;
        boolean z4;
        String str = ew4Var.t;
        int b = xnf.b(str);
        ylc ylcVar = this.j;
        p97 p97Var = ylcVar.d;
        zpa zpaVar = ylcVar.l;
        if (((j9a) ((SparseArray) zpaVar.c).get(b)) == null) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        SparseArray sparseArray = ((vlc) ((ArrayList) zpaVar.b).get(this.a)).a;
        String str2 = ovc.a;
        if (sparseArray.indexOfKey(b) >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        nif.q(z2);
        ew4 ew4Var3 = (ew4) sparseArray.get(b);
        boolean i2 = ns7.i(str);
        pp2 pp2Var = this.g;
        av2 av2Var = this.c;
        if (i2) {
            zpaVar.Y(1, new k50(ew4Var3, ew4Var, this.d, this.b, av2Var.d.a, this.e, p97Var, ylcVar.n, pp2Var, this.h));
            return;
        }
        if (ns7.m(str)) {
            if (this.d.d == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            rp2 rp2Var = ew4Var3.L;
            if (rp2Var == null || !rp2Var.f()) {
                rp2Var = rp2.h;
            }
            if (z4 && rp2.h(rp2Var)) {
                rp2Var = rp2.h;
            }
            dw4 a = ew4Var3.a();
            a.K = rp2Var;
            ew4Var2 = new ew4(a);
        } else if (ns7.k(str)) {
            dw4 a2 = ew4Var.a();
            rp2 rp2Var2 = ew4Var.L;
            if (rp2Var2 == null || !rp2Var2.f()) {
                rp2Var2 = rp2.h;
            }
            a2.K = rp2Var2;
            ew4Var2 = new ew4(a2);
        } else {
            throw td4.d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
        }
        Context context = ylcVar.a;
        jsf jsfVar = av2Var.c;
        uz5 uz5Var = av2Var.d.b;
        qw7 qw7Var = ylcVar.n;
        t6c t6cVar = new t6c(this, (byte) 7);
        ew4 ew4Var4 = ew4Var2;
        long j2 = ylcVar.g;
        ArrayList arrayList = (ArrayList) zpaVar.b;
        if (arrayList.size() < 2) {
            j = j2;
            i = 2;
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < arrayList.size()) {
                long j3 = j2;
                if (((vlc) arrayList.get(i3)).a.indexOfKey(2) >= 0) {
                    i4++;
                }
                i3++;
                j2 = j3;
            }
            j = j2;
            i = 2;
            if (i4 > 1) {
                z3 = true;
                zpaVar.Y(i, new p0d(context, ew4Var4, this.d, jsfVar, uz5Var, this.f, p97Var, qw7Var, t6cVar, pp2Var, j, z3, ylcVar.t, this.h));
            }
        }
        z3 = false;
        zpaVar.Y(i, new p0d(context, ew4Var4, this.d, jsfVar, uz5Var, this.f, p97Var, qw7Var, t6cVar, pp2Var, j, z3, ylcVar.t, this.h));
    }

    @Override
    public final void c(int i) {
        if (i <= 0) {
            a(td4.a(1001, new IllegalStateException("AssetLoader instances must provide at least 1 track.")));
            return;
        }
        synchronized (this.j.k) {
            zpa zpaVar = this.j.l;
            ((vlc) ((ArrayList) zpaVar.b).get(this.a)).b = i;
        }
    }

    @Override
    public final g9a d(ew4 ew4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        boolean z5;
        synchronized (this.j.k) {
            if (!this.j.l.H()) {
                return null;
            }
            final int b = xnf.b(ew4Var.t);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                z = true;
            } else {
                z = false;
            }
            nif.q(z);
            if (sparseBooleanArray.get(b)) {
                zpa zpaVar = this.j.l;
                ArrayList arrayList = (ArrayList) zpaVar.b;
                nif.p("Primary track can only be queried after all tracks are added.", zpaVar.H());
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        if (((vlc) arrayList.get(i2)).a.indexOfKey(b) >= 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 == this.a) {
                    b(ew4Var);
                }
            } else {
                e(b);
            }
            j9a j9aVar = (j9a) ((SparseArray) this.j.l.c).get(b);
            if (j9aVar == null) {
                return null;
            }
            final ng5 j = j9aVar.j(this.b, ew4Var, this.a);
            a78 a78Var = new a78() {
                @Override
                public final void c(j04 j04Var, long j2, ew4 ew4Var2, boolean z6) {
                    boolean z7;
                    xlc xlcVar = xlc.this;
                    int i3 = b;
                    ng5 ng5Var = j;
                    ylc ylcVar = xlcVar.j;
                    if (ylcVar.c) {
                        synchronized (ylcVar.k) {
                            boolean z8 = true;
                            if (((vlc) ((ArrayList) xlcVar.j.l.b).get(xlcVar.a)).a.size() <= 1 || i3 != 2) {
                                ((k04) xlcVar.c.b.get(xlcVar.a)).getClass();
                                if (j2 != -9223372036854775807L) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                nif.p("MediaItem duration required for sequence looping could not be extracted.", z7);
                                xlcVar.i += j2;
                                synchronized (xlcVar.j.p) {
                                    if (z6) {
                                        xlcVar.j.x--;
                                    }
                                    ylc ylcVar2 = xlcVar.j;
                                    if (ylcVar2.x != 0) {
                                        z8 = false;
                                    }
                                    long j3 = xlcVar.i;
                                    long j4 = ylcVar2.w;
                                    if (j3 > j4 || z8) {
                                        ylcVar2.w = Math.max(j3, j4);
                                        for (int i4 = 0; i4 < xlcVar.j.j.size(); i4++) {
                                            ((fpa) xlcVar.j.j.get(i4)).getClass();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ng5Var.c(j04Var, j2, ew4Var2, z6);
                }
            };
            HashMap hashMap = ((fpa) this.j.j.get(this.a)).h;
            if (b != 1 && b != 2) {
                z2 = false;
            } else {
                z2 = true;
            }
            nif.f(z2);
            if (hashMap.get(Integer.valueOf(b)) == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            nif.f(z3);
            hashMap.put(Integer.valueOf(b), a78Var);
            SparseIntArray sparseIntArray = (SparseIntArray) this.j.l.e;
            String str = ovc.a;
            if (sparseIntArray.indexOfKey(b) >= 0) {
                i = sparseIntArray.get(b) + 1;
            } else {
                i = 1;
            }
            sparseIntArray.put(b, i);
            zpa zpaVar2 = this.j.l;
            ArrayList arrayList2 = (ArrayList) zpaVar2.b;
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((vlc) arrayList2.get(i4)).a.indexOfKey(b) >= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    i3++;
                }
            }
            if (((SparseIntArray) zpaVar2.e).get(b) == i3) {
                this.j.e();
                this.j.i.c(2, j9aVar).b();
            }
            return j;
        }
    }

    public final void e(int i) {
        boolean z;
        ylc ylcVar = this.j;
        zpa zpaVar = ylcVar.l;
        boolean z2 = false;
        if (((j9a) ((SparseArray) zpaVar.c).get(i)) == null) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        uz5 uz5Var = this.c.b;
        int i2 = this.a;
        nif.e("Gaps can not be transmuxed.", !((k04) uz5Var.get(i2)).a());
        SparseArray sparseArray = ((vlc) ((ArrayList) zpaVar.b).get(i2)).a;
        String str = ovc.a;
        if (sparseArray.indexOfKey(i) >= 0) {
            z2 = true;
        }
        nif.q(z2);
        zpaVar.Y(i, new e94((ew4) sparseArray.get(i), this.d, ylcVar.n, this.g, ylcVar.g));
    }

    @Override
    public final boolean g(int i, ew4 ew4Var) {
        boolean z;
        boolean h;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int b = xnf.b(ew4Var.t);
        synchronized (this.j.k) {
            zpa zpaVar = this.j.l;
            int i2 = this.a;
            zpaVar.getClass();
            int b2 = xnf.b(ew4Var.t);
            SparseArray sparseArray = ((vlc) ((ArrayList) zpaVar.b).get(i2)).a;
            boolean z6 = false;
            if (sparseArray.indexOfKey(b2) >= 0) {
                z = true;
            } else {
                z = false;
            }
            nif.q(!z);
            sparseArray.put(b2, ew4Var);
            if (this.j.l.H()) {
                ArrayList arrayList = (ArrayList) this.j.l.b;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    SparseArray sparseArray2 = ((vlc) arrayList.get(i5)).a;
                    if (sparseArray2.indexOfKey(1) >= 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        i3 = 1;
                    }
                    if (sparseArray2.indexOfKey(2) >= 0) {
                        i4 = 1;
                    }
                }
                int i6 = i3 + i4;
                qw7 qw7Var = this.j.n;
                if (qw7Var.m != 2) {
                    if (qw7Var.d.size() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    nif.p("The track count cannot be changed after adding track formats.", z4);
                    qw7Var.s = i6;
                }
                ((AtomicInteger) this.g.e).set(i6);
            }
            h = h(i, ew4Var);
            if (!h && xnf.b(ew4Var.t) == 2) {
                qw7 qw7Var2 = this.j.n;
                float c = xnf.c(ew4Var, this.b.f.b);
                if (c == 90.0f || c == 180.0f || c == 270.0f) {
                    int round = 360 - Math.round(c);
                    if (qw7Var2.d.size() != 0 && qw7Var2.r != round) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    nif.p("The additional rotation cannot be changed after adding track formats.", z3);
                    qw7Var2.r = round;
                }
            }
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (h == sparseBooleanArray.get(b)) {
                    z6 = true;
                }
                nif.q(z6);
            } else {
                sparseBooleanArray.put(b, h);
            }
        }
        return h;
    }

    public final boolean h(int r10, defpackage.ew4 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xlc.h(int, ew4):boolean");
    }

    @Override
    public final void f(long j) {
    }
}
