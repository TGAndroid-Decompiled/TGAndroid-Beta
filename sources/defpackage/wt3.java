package defpackage;

import java.util.Collections;
import java.util.List;
public final class wt3 implements kw3 {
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
        this.g = new a7c[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override
    public final void b(m28 m28Var) {
        a7c[] a7cVarArr;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (m28Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (m28Var.A() != 32) {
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
                        if (m28Var.a() == 0) {
                            z = false;
                        } else {
                            if (m28Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                            return;
                        }
                    }
                    int i = m28Var.b;
                    int a = m28Var.a();
                    for (a7c a7cVar : (a7c[]) this.g) {
                        m28Var.N(i);
                        a7cVar.e(a, m28Var);
                    }
                    this.e += a;
                    return;
                }
                return;
            default:
                m28 m28Var2 = (m28) this.f;
                ((a7c) this.g).getClass();
                if (this.b) {
                    int a2 = m28Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(m28Var.a, m28Var.b, m28Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            m28Var2.N(0);
                            if (73 == m28Var2.A() && 68 == m28Var2.A() && 51 == m28Var2.A()) {
                                m28Var2.O(3);
                                this.d = m28Var2.z() + 10;
                            } else {
                                ald.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((a7c) this.g).e(min2, m28Var);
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
                    x1f.p(z);
                    for (a7c a7cVar : (a7c[]) this.g) {
                        a7cVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                ((a7c) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    x1f.p(z);
                    ((a7c) this.g).a(this.c, 1, this.d, 0, null);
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
    public final void h(n94 n94Var, nbc nbcVar) {
        switch (this.a) {
            case 0:
                a7c[] a7cVarArr = (a7c[]) this.g;
                for (int i = 0; i < a7cVarArr.length; i++) {
                    mbc mbcVar = (mbc) ((List) this.f).get(i);
                    nbcVar.a();
                    nbcVar.b();
                    a7c c0 = n94Var.c0(nbcVar.d, 3);
                    jq4 jq4Var = new jq4();
                    nbcVar.b();
                    jq4Var.a = nbcVar.e;
                    jq4Var.r = pj7.n("video/mp2t");
                    jq4Var.s = pj7.n("application/dvbsubs");
                    jq4Var.v = Collections.singletonList(mbcVar.b);
                    jq4Var.d = mbcVar.a;
                    nsb.w(jq4Var, c0);
                    a7cVarArr[i] = c0;
                }
                return;
            default:
                nbcVar.a();
                nbcVar.b();
                a7c c02 = n94Var.c0(nbcVar.d, 5);
                this.g = c02;
                jq4 jq4Var2 = new jq4();
                nbcVar.b();
                jq4Var2.a = nbcVar.e;
                jq4Var2.r = pj7.n("video/mp2t");
                jq4Var2.s = pj7.n("application/id3");
                nsb.w(jq4Var2, c02);
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public wt3() {
        this.a = (byte) 1;
        this.f = new m28(10);
        this.c = -9223372036854775807L;
    }
}
