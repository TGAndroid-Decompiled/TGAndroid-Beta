package defpackage;
public final class y3b implements Runnable {
    public final byte a;
    public final e4b b;

    public y3b(e4b e4bVar, byte b) {
        this.a = b;
        this.b = e4bVar;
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
        e4b e4bVar = this.b;
        switch (b) {
            case 0:
                e4bVar.b();
                return;
            case 1:
                p4b p4bVar = e4bVar.a;
                if (!e4bVar.u) {
                    e4bVar.v = false;
                    if (e4bVar.o) {
                        boolean z15 = true;
                        e4bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - e4bVar.m)) / 1000.0f, 0.25f);
                        float f = e4bVar.n + min;
                        e4bVar.n = f;
                        a4b a4bVar = e4bVar.j;
                        if (f > bm.U1(0.1f, 1.0f, e4bVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = a4bVar.f(z, min);
                        a4b a4bVar2 = e4bVar.k;
                        if (e4bVar.n > bm.U1(0.1f, 1.0f, e4bVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = a4bVar2.f(z2, min);
                        float f4 = e4bVar.i.f(e4bVar.j.b(0.5f), min);
                        a4b a4bVar3 = e4bVar.h;
                        if (e4bVar.j.b(0.5f) && e4bVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = a4bVar3.f(z3, min);
                        e4bVar.m = currentTimeMillis;
                        if (e4bVar.j.c() && e4bVar.i.c() && e4bVar.h.c() && !e4bVar.p) {
                            e4bVar.p = true;
                            bm.f3(new y3b(e4bVar, (byte) 2));
                        }
                        if (e4bVar.j.c() && e4bVar.i.c() && e4bVar.h.b(0.25f) && !e4bVar.q) {
                            e4bVar.q = true;
                            bm.f3(new y3b(e4bVar, (byte) 3));
                        }
                        j4b j4bVar = e4bVar.b;
                        if (j4bVar != null) {
                            a4b a4bVar4 = e4bVar.h;
                            z3b z3bVar = a4bVar4.b;
                            float f6 = a4bVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            z3b z3bVar2 = a4bVar4.i;
                            if (z3bVar == z3bVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            z3b z3bVar3 = a4bVar4.c;
                            if (z3bVar3 == z3bVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            z3b z3bVar4 = a4bVar4.d;
                            float f8 = f6 + 1.0f;
                            if (z3bVar4 == z3bVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            j4bVar.a(z3bVar, f7, z12, z3bVar3, f6, z13, z3bVar4, f8, z14);
                        }
                        j4b j4bVar2 = e4bVar.c;
                        if (j4bVar2 != null) {
                            a4b a4bVar5 = e4bVar.i;
                            z3b z3bVar5 = a4bVar5.b;
                            float f9 = a4bVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            z3b z3bVar6 = a4bVar5.i;
                            if (z3bVar5 == z3bVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            z3b z3bVar7 = a4bVar5.c;
                            if (z3bVar7 == z3bVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z3b z3bVar8 = a4bVar5.d;
                            float f11 = f9 + 1.0f;
                            if (z3bVar8 == z3bVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            j4bVar2.a(z3bVar5, f10, z9, z3bVar7, f9, z10, z3bVar8, f11, z11);
                        }
                        j4b j4bVar3 = e4bVar.d;
                        if (j4bVar3 != null) {
                            a4b a4bVar6 = e4bVar.k;
                            z3b z3bVar9 = a4bVar6.b;
                            float f12 = a4bVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            z3b z3bVar10 = a4bVar6.i;
                            if (z3bVar9 == z3bVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            z3b z3bVar11 = a4bVar6.c;
                            if (z3bVar11 == z3bVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z3b z3bVar12 = a4bVar6.d;
                            float f14 = f12 + 1.0f;
                            if (z3bVar12 == z3bVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            j4bVar3.a(z3bVar9, f13, z6, z3bVar11, f12, z7, z3bVar12, f14, z8);
                        }
                        p4bVar.g(0, ((d4b) e4bVar.i.c).c, true);
                        h4b h4bVar = p4bVar.c;
                        a4b a4bVar7 = e4bVar.h;
                        z3b z3bVar13 = a4bVar7.b;
                        c4b c4bVar = (c4b) z3bVar13;
                        float f15 = a4bVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        z3b z3bVar14 = a4bVar7.i;
                        if (z3bVar13 == z3bVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z3b z3bVar15 = a4bVar7.c;
                        c4b c4bVar2 = (c4b) z3bVar15;
                        if (z3bVar15 == z3bVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        z3b z3bVar16 = a4bVar7.d;
                        c4b c4bVar3 = (c4b) z3bVar16;
                        float f17 = f15 + 1.0f;
                        if (z3bVar16 != z3bVar14) {
                            z15 = false;
                        }
                        a4b a4bVar8 = e4bVar.j;
                        float f18 = a4bVar8.e - f2;
                        h4bVar.a = c4bVar;
                        h4bVar.b = c4bVar2;
                        h4bVar.c = c4bVar3;
                        h4bVar.d = f16;
                        h4bVar.e = f15;
                        h4bVar.f = f17;
                        h4bVar.h = z4;
                        h4bVar.n = z5;
                        h4bVar.r = z15;
                        h4bVar.s = (b4b) a4bVar8.b;
                        h4bVar.w = (b4b) a4bVar8.c;
                        h4bVar.x = (b4b) a4bVar8.d;
                        h4bVar.y = f18 - 1.0f;
                        h4bVar.E = f18;
                        h4bVar.F = f18 + 1.0f;
                        h4bVar.invalidate();
                        e4bVar.u = false;
                        e4bVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                e4bVar.o = false;
                e4bVar.a.c.c();
                b1b b1bVar = e4bVar.r;
                if (b1bVar != null) {
                    b1bVar.run();
                    return;
                }
                return;
            default:
                b1b b1bVar2 = e4bVar.s;
                if (b1bVar2 != null) {
                    b1bVar2.run();
                    return;
                }
                return;
        }
    }
}
