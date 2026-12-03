package defpackage;
public final class wza implements Runnable {
    public final byte a;
    public final c0b b;

    public wza(c0b c0bVar, byte b) {
        this.a = b;
        this.b = c0bVar;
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
        c0b c0bVar = this.b;
        switch (b) {
            case 0:
                c0bVar.b();
                return;
            case 1:
                m0b m0bVar = c0bVar.a;
                if (!c0bVar.u) {
                    c0bVar.v = false;
                    if (c0bVar.o) {
                        boolean z15 = true;
                        c0bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - c0bVar.m)) / 1000.0f, 0.25f);
                        float f = c0bVar.n + min;
                        c0bVar.n = f;
                        yza yzaVar = c0bVar.j;
                        if (f > pl.T1(0.1f, 1.0f, c0bVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = yzaVar.f(z, min);
                        yza yzaVar2 = c0bVar.k;
                        if (c0bVar.n > pl.T1(0.1f, 1.0f, c0bVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = yzaVar2.f(z2, min);
                        float f4 = c0bVar.i.f(c0bVar.j.b(0.5f), min);
                        yza yzaVar3 = c0bVar.h;
                        if (c0bVar.j.b(0.5f) && c0bVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = yzaVar3.f(z3, min);
                        c0bVar.m = currentTimeMillis;
                        if (c0bVar.j.c() && c0bVar.i.c() && c0bVar.h.c() && !c0bVar.p) {
                            c0bVar.p = true;
                            pl.e3(new wza(c0bVar, (byte) 2));
                        }
                        if (c0bVar.j.c() && c0bVar.i.c() && c0bVar.h.b(0.25f) && !c0bVar.q) {
                            c0bVar.q = true;
                            pl.e3(new wza(c0bVar, (byte) 3));
                        }
                        h0b h0bVar = c0bVar.b;
                        if (h0bVar != null) {
                            yza yzaVar4 = c0bVar.h;
                            xza xzaVar = yzaVar4.b;
                            float f6 = yzaVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            xza xzaVar2 = yzaVar4.i;
                            if (xzaVar == xzaVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            xza xzaVar3 = yzaVar4.c;
                            if (xzaVar3 == xzaVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            xza xzaVar4 = yzaVar4.d;
                            float f8 = f6 + 1.0f;
                            if (xzaVar4 == xzaVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            h0bVar.a(xzaVar, f7, z12, xzaVar3, f6, z13, xzaVar4, f8, z14);
                        }
                        h0b h0bVar2 = c0bVar.c;
                        if (h0bVar2 != null) {
                            yza yzaVar5 = c0bVar.i;
                            xza xzaVar5 = yzaVar5.b;
                            float f9 = yzaVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            xza xzaVar6 = yzaVar5.i;
                            if (xzaVar5 == xzaVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            xza xzaVar7 = yzaVar5.c;
                            if (xzaVar7 == xzaVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            xza xzaVar8 = yzaVar5.d;
                            float f11 = f9 + 1.0f;
                            if (xzaVar8 == xzaVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            h0bVar2.a(xzaVar5, f10, z9, xzaVar7, f9, z10, xzaVar8, f11, z11);
                        }
                        h0b h0bVar3 = c0bVar.d;
                        if (h0bVar3 != null) {
                            yza yzaVar6 = c0bVar.k;
                            xza xzaVar9 = yzaVar6.b;
                            float f12 = yzaVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            xza xzaVar10 = yzaVar6.i;
                            if (xzaVar9 == xzaVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            xza xzaVar11 = yzaVar6.c;
                            if (xzaVar11 == xzaVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            xza xzaVar12 = yzaVar6.d;
                            float f14 = f12 + 1.0f;
                            if (xzaVar12 == xzaVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            h0bVar3.a(xzaVar9, f13, z6, xzaVar11, f12, z7, xzaVar12, f14, z8);
                        }
                        m0bVar.g(0, ((b0b) c0bVar.i.c).c, true);
                        f0b f0bVar = m0bVar.c;
                        yza yzaVar7 = c0bVar.h;
                        xza xzaVar13 = yzaVar7.b;
                        a0b a0bVar = (a0b) xzaVar13;
                        float f15 = yzaVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        xza xzaVar14 = yzaVar7.i;
                        if (xzaVar13 == xzaVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        xza xzaVar15 = yzaVar7.c;
                        a0b a0bVar2 = (a0b) xzaVar15;
                        if (xzaVar15 == xzaVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        xza xzaVar16 = yzaVar7.d;
                        a0b a0bVar3 = (a0b) xzaVar16;
                        float f17 = f15 + 1.0f;
                        if (xzaVar16 != xzaVar14) {
                            z15 = false;
                        }
                        yza yzaVar8 = c0bVar.j;
                        float f18 = yzaVar8.e - f2;
                        f0bVar.a = a0bVar;
                        f0bVar.b = a0bVar2;
                        f0bVar.c = a0bVar3;
                        f0bVar.d = f16;
                        f0bVar.e = f15;
                        f0bVar.f = f17;
                        f0bVar.h = z4;
                        f0bVar.n = z5;
                        f0bVar.r = z15;
                        f0bVar.s = (zza) yzaVar8.b;
                        f0bVar.w = (zza) yzaVar8.c;
                        f0bVar.x = (zza) yzaVar8.d;
                        f0bVar.y = f18 - 1.0f;
                        f0bVar.E = f18;
                        f0bVar.F = f18 + 1.0f;
                        f0bVar.invalidate();
                        c0bVar.u = false;
                        c0bVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                c0bVar.o = false;
                c0bVar.a.c.c();
                bxa bxaVar = c0bVar.r;
                if (bxaVar != null) {
                    bxaVar.run();
                    return;
                }
                return;
            default:
                bxa bxaVar2 = c0bVar.s;
                if (bxaVar2 != null) {
                    bxaVar2.run();
                    return;
                }
                return;
        }
    }
}
