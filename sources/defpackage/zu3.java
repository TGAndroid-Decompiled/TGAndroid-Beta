package defpackage;

import java.util.Collections;
import java.util.List;
public final class zu3 implements nx3 {
    public final byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public zu3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new jac[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override
    public final void b(z58 z58Var) {
        jac[] jacVarArr;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (z58Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (z58Var.A() != 32) {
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
                        if (z58Var.a() == 0) {
                            z = false;
                        } else {
                            if (z58Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                            return;
                        }
                    }
                    int i = z58Var.b;
                    int a = z58Var.a();
                    for (jac jacVar : (jac[]) this.g) {
                        z58Var.N(i);
                        jacVar.e(a, z58Var);
                    }
                    this.e += a;
                    return;
                }
                return;
            default:
                z58 z58Var2 = (z58) this.f;
                ((jac) this.g).getClass();
                if (this.b) {
                    int a2 = z58Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(z58Var.a, z58Var.b, z58Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            z58Var2.N(0);
                            if (73 == z58Var2.A() && 68 == z58Var2.A() && 51 == z58Var2.A()) {
                                z58Var2.O(3);
                                this.d = z58Var2.z() + 10;
                            } else {
                                ood.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((jac) this.g).e(min2, z58Var);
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
                    p5f.p(z);
                    for (jac jacVar : (jac[]) this.g) {
                        jacVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                ((jac) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    p5f.p(z);
                    ((jac) this.g).a(this.c, 1, this.d, 0, null);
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
    public final void h(oa4 oa4Var, yec yecVar) {
        switch (this.a) {
            case 0:
                jac[] jacVarArr = (jac[]) this.g;
                for (int i = 0; i < jacVarArr.length; i++) {
                    xec xecVar = (xec) ((List) this.f).get(i);
                    yecVar.a();
                    yecVar.b();
                    jac m0 = oa4Var.m0(yecVar.d, 3);
                    tr4 tr4Var = new tr4();
                    yecVar.b();
                    tr4Var.a = yecVar.e;
                    tr4Var.r = gm7.n("video/mp2t");
                    tr4Var.s = gm7.n("application/dvbsubs");
                    tr4Var.v = Collections.singletonList(xecVar.b);
                    tr4Var.d = xecVar.a;
                    kwb.v(tr4Var, m0);
                    jacVarArr[i] = m0;
                }
                return;
            default:
                yecVar.a();
                yecVar.b();
                jac m02 = oa4Var.m0(yecVar.d, 5);
                this.g = m02;
                tr4 tr4Var2 = new tr4();
                yecVar.b();
                tr4Var2.a = yecVar.e;
                tr4Var2.r = gm7.n("video/mp2t");
                tr4Var2.s = gm7.n("application/id3");
                kwb.v(tr4Var2, m02);
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public zu3() {
        this.a = (byte) 1;
        this.f = new z58(10);
        this.c = -9223372036854775807L;
    }
}
