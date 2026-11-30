package defpackage;

import java.util.Collections;
import java.util.List;
public final class xs3 implements jv3 {
    public final byte a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public xs3(List list) {
        this.a = (byte) 0;
        this.f = list;
        this.g = new o4c[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override
    public final void b(b08 b08Var) {
        o4c[] o4cVarArr;
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (b08Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (b08Var.A() != 32) {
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
                        if (b08Var.a() == 0) {
                            z = false;
                        } else {
                            if (b08Var.A() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                            return;
                        }
                    }
                    int i = b08Var.b;
                    int a = b08Var.a();
                    for (o4c o4cVar : (o4c[]) this.g) {
                        b08Var.N(i);
                        o4cVar.e(a, b08Var);
                    }
                    this.e += a;
                    return;
                }
                return;
            default:
                b08 b08Var2 = (b08) this.f;
                ((o4c) this.g).getClass();
                if (this.b) {
                    int a2 = b08Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int min = Math.min(a2, 10 - i2);
                        System.arraycopy(b08Var.a, b08Var.b, b08Var2.a, this.e, min);
                        if (this.e + min == 10) {
                            b08Var2.N(0);
                            if (73 == b08Var2.A() && 68 == b08Var2.A() && 51 == b08Var2.A()) {
                                b08Var2.O(3);
                                this.d = b08Var2.z() + 10;
                            } else {
                                bid.f("Id3Reader", "Discarding invalid ID3 tag");
                                this.b = false;
                                return;
                            }
                        }
                    }
                    int min2 = Math.min(a2, this.d - this.e);
                    ((o4c) this.g).e(min2, b08Var);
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
                    yye.p(z);
                    for (o4c o4cVar : (o4c[]) this.g) {
                        o4cVar.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                    return;
                }
                return;
            default:
                ((o4c) this.g).getClass();
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    if (this.c == -9223372036854775807L) {
                        z = false;
                    }
                    yye.p(z);
                    ((o4c) this.g).a(this.c, 1, this.d, 0, null);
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
    public final void h(p84 p84Var, b9c b9cVar) {
        switch (this.a) {
            case 0:
                o4c[] o4cVarArr = (o4c[]) this.g;
                for (int i = 0; i < o4cVarArr.length; i++) {
                    a9c a9cVar = (a9c) ((List) this.f).get(i);
                    b9cVar.a();
                    b9cVar.b();
                    o4c e0 = p84Var.e0(b9cVar.d, 3);
                    hp4 hp4Var = new hp4();
                    b9cVar.b();
                    hp4Var.a = b9cVar.e;
                    hp4Var.r = lh7.n("video/mp2t");
                    hp4Var.s = lh7.n("application/dvbsubs");
                    hp4Var.v = Collections.singletonList(a9cVar.b);
                    hp4Var.d = a9cVar.a;
                    mqb.v(hp4Var, e0);
                    o4cVarArr[i] = e0;
                }
                return;
            default:
                b9cVar.a();
                b9cVar.b();
                o4c e02 = p84Var.e0(b9cVar.d, 5);
                this.g = e02;
                hp4 hp4Var2 = new hp4();
                b9cVar.b();
                hp4Var2.a = b9cVar.e;
                hp4Var2.r = lh7.n("video/mp2t");
                hp4Var2.s = lh7.n("application/id3");
                mqb.v(hp4Var2, e02);
                return;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    public xs3() {
        this.a = (byte) 1;
        this.f = new b08(10);
        this.c = -9223372036854775807L;
    }
}
