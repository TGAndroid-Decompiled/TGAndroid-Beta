package defpackage;

import java.util.Collections;
import java.util.List;
public final class wt3 implements fw3 {
    public final byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public wt3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new y4c[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override
    public final void b(n08 n08Var) {
        y4c[] y4cVarArr;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (n08Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (n08Var.A() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                            return;
                        }
                    }
                    if (this.d == 1) {
                        if (n08Var.a() == 0) {
                            z = false;
                        } else {
                            if (n08Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                            return;
                        }
                    }
                    int i = n08Var.b;
                    int a = n08Var.a();
                    for (y4c y4cVar : (y4c[]) this.g) {
                        n08Var.N(i);
                        y4cVar.e(a, n08Var);
                    }
                    this.e += a;
                    return;
                }
                return;
            default:
                n08 n08Var2 = (n08) this.f;
                ((y4c) this.g).getClass();
                if (this.b) {
                    int a2 = n08Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(n08Var.a, n08Var.b, n08Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            n08Var2.N(0);
                            if (73 == n08Var2.A() && 68 == n08Var2.A() && 51 == n08Var2.A()) {
                                n08Var2.O(3);
                                this.d = n08Var2.z() + 10;
                            } else {
                                rid.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((y4c) this.g).e(min2, n08Var);
                    this.e += min2;
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        switch (this.a) {
            case 0:
                this.b = false;
                this.c = -9223372036854775807L;
                return;
            default:
                this.b = false;
                this.c = -9223372036854775807L;
                return;
        }
    }

    @Override
    public final void e() {
        int i;
        boolean z = true;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    kze.p(z);
                    for (y4c y4cVar : (y4c[]) this.g) {
                        y4cVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                ((y4c) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    kze.p(z);
                    ((y4c) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    return;
                }
                return;
        }
    }

    @Override
    public final void f() {
        byte b = this.a;
    }

    @Override
    public final void g(int i, long j) {
        int i2 = i & 4;
        switch (this.a) {
            case 0:
                if (i2 != 0) {
                    this.b = true;
                    this.c = j;
                    this.e = 0;
                    this.d = 2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    this.b = true;
                    this.c = j;
                    this.d = 0;
                    this.e = 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void h(j94 j94Var, m9c m9cVar) {
        switch (this.a) {
            case 0:
                y4c[] y4cVarArr = (y4c[]) this.g;
                for (int i = 0; i < y4cVarArr.length; i++) {
                    l9c l9cVar = (l9c) ((List) this.f).get(i);
                    m9cVar.a();
                    m9cVar.b();
                    y4c e0 = j94Var.e0(m9cVar.d, 3);
                    mp4 mp4Var = new mp4();
                    m9cVar.b();
                    mp4Var.a = m9cVar.e;
                    mp4Var.r = hi7.n("video/mp2t");
                    mp4Var.s = hi7.n("application/dvbsubs");
                    mp4Var.v = Collections.singletonList(l9cVar.b);
                    mp4Var.d = l9cVar.a;
                    yqb.v(mp4Var, e0);
                    y4cVarArr[i] = e0;
                }
                return;
            default:
                m9cVar.a();
                m9cVar.b();
                y4c e02 = j94Var.e0(m9cVar.d, 5);
                this.g = e02;
                mp4 mp4Var2 = new mp4();
                m9cVar.b();
                mp4Var2.a = m9cVar.e;
                mp4Var2.r = hi7.n("video/mp2t");
                mp4Var2.s = hi7.n("application/id3");
                yqb.v(mp4Var2, e02);
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public wt3() {
        this.a = (byte) 1;
        this.f = new n08(10);
        this.c = -9223372036854775807L;
    }
}
