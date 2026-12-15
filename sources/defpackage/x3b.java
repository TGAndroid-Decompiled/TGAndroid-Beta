package defpackage;
public final class x3b implements Runnable {
    public final byte a;
    public final d4b b;

    public x3b(d4b d4bVar, byte b) {
        this.a = b;
        this.b = d4bVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        byte b = this.a;
        d4b d4bVar = this.b;
        switch (b) {
            case 0:
                d4bVar.b();
                return;
            case 1:
                o4b o4bVar = d4bVar.a;
                if (!d4bVar.u) {
                    d4bVar.v = false;
                    if (d4bVar.o) {
                        boolean z15 = true;
                        d4bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - d4bVar.m)) / 1000.0f, 0.25f);
                        float f = d4bVar.n + min;
                        d4bVar.n = f;
                        z3b z3bVar = d4bVar.j;
                        if (f > bm.U1(0.1f, 1.0f, d4bVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = z3bVar.f(z, min);
                        z3b z3bVar2 = d4bVar.k;
                        if (d4bVar.n > bm.U1(0.1f, 1.0f, d4bVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = z3bVar2.f(z2, min);
                        float f4 = d4bVar.i.f(d4bVar.j.b(0.5f), min);
                        z3b z3bVar3 = d4bVar.h;
                        if (d4bVar.j.b(0.5f) && d4bVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = z3bVar3.f(z3, min);
                        d4bVar.m = currentTimeMillis;
                        if (d4bVar.j.c() && d4bVar.i.c() && d4bVar.h.c() && !d4bVar.p) {
                            d4bVar.p = true;
                            bm.f3(new x3b(d4bVar, (byte) 2));
                        }
                        if (d4bVar.j.c() && d4bVar.i.c() && d4bVar.h.b(0.25f) && !d4bVar.q) {
                            d4bVar.q = true;
                            bm.f3(new x3b(d4bVar, (byte) 3));
                        }
                        i4b i4bVar = d4bVar.b;
                        if (i4bVar != null) {
                            z3b z3bVar4 = d4bVar.h;
                            y3b y3bVar = z3bVar4.b;
                            float f6 = z3bVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            y3b y3bVar2 = z3bVar4.i;
                            if (y3bVar == y3bVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            y3b y3bVar3 = z3bVar4.c;
                            if (y3bVar3 == y3bVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            y3b y3bVar4 = z3bVar4.d;
                            float f8 = f6 + 1.0f;
                            if (y3bVar4 == y3bVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            i4bVar.a(y3bVar, f7, z12, y3bVar3, f6, z13, y3bVar4, f8, z14);
                        }
                        i4b i4bVar2 = d4bVar.c;
                        if (i4bVar2 != null) {
                            z3b z3bVar5 = d4bVar.i;
                            y3b y3bVar5 = z3bVar5.b;
                            float f9 = z3bVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            y3b y3bVar6 = z3bVar5.i;
                            if (y3bVar5 == y3bVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            y3b y3bVar7 = z3bVar5.c;
                            if (y3bVar7 == y3bVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            y3b y3bVar8 = z3bVar5.d;
                            float f11 = f9 + 1.0f;
                            if (y3bVar8 == y3bVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            i4bVar2.a(y3bVar5, f10, z9, y3bVar7, f9, z10, y3bVar8, f11, z11);
                        }
                        i4b i4bVar3 = d4bVar.d;
                        if (i4bVar3 != null) {
                            z3b z3bVar6 = d4bVar.k;
                            y3b y3bVar9 = z3bVar6.b;
                            float f12 = z3bVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            y3b y3bVar10 = z3bVar6.i;
                            if (y3bVar9 == y3bVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            y3b y3bVar11 = z3bVar6.c;
                            if (y3bVar11 == y3bVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            y3b y3bVar12 = z3bVar6.d;
                            float f14 = f12 + 1.0f;
                            if (y3bVar12 == y3bVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            i4bVar3.a(y3bVar9, f13, z6, y3bVar11, f12, z7, y3bVar12, f14, z8);
                        }
                        o4bVar.g(0, ((c4b) d4bVar.i.c).c, true);
                        g4b g4bVar = o4bVar.c;
                        z3b z3bVar7 = d4bVar.h;
                        y3b y3bVar13 = z3bVar7.b;
                        b4b b4bVar = (b4b) y3bVar13;
                        float f15 = z3bVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        y3b y3bVar14 = z3bVar7.i;
                        if (y3bVar13 == y3bVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        y3b y3bVar15 = z3bVar7.c;
                        b4b b4bVar2 = (b4b) y3bVar15;
                        if (y3bVar15 == y3bVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        y3b y3bVar16 = z3bVar7.d;
                        b4b b4bVar3 = (b4b) y3bVar16;
                        float f17 = f15 + 1.0f;
                        if (y3bVar16 != y3bVar14) {
                            z15 = false;
                        }
                        z3b z3bVar8 = d4bVar.j;
                        float f18 = z3bVar8.e - f2;
                        g4bVar.a = b4bVar;
                        g4bVar.b = b4bVar2;
                        g4bVar.c = b4bVar3;
                        g4bVar.d = f16;
                        g4bVar.e = f15;
                        g4bVar.f = f17;
                        g4bVar.h = z4;
                        g4bVar.n = z5;
                        g4bVar.r = z15;
                        g4bVar.s = (a4b) z3bVar8.b;
                        g4bVar.w = (a4b) z3bVar8.c;
                        g4bVar.x = (a4b) z3bVar8.d;
                        g4bVar.y = f18 - 1.0f;
                        g4bVar.E = f18;
                        g4bVar.F = f18 + 1.0f;
                        g4bVar.invalidate();
                        d4bVar.u = false;
                        d4bVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                d4bVar.o = false;
                d4bVar.a.c.c();
                a1b a1bVar = d4bVar.r;
                if (a1bVar != null) {
                    a1bVar.run();
                    return;
                }
                return;
            default:
                a1b a1bVar2 = d4bVar.s;
                if (a1bVar2 != null) {
                    a1bVar2.run();
                    return;
                }
                return;
        }
    }
}
