package defpackage;
public final class ywa implements Runnable {
    public final byte a;
    public final exa b;

    public ywa(exa exaVar, byte b) {
        this.a = b;
        this.b = exaVar;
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
        exa exaVar = this.b;
        switch (b) {
            case 0:
                exaVar.b();
                return;
            case 1:
                oxa oxaVar = exaVar.a;
                if (!exaVar.u) {
                    exaVar.v = false;
                    if (exaVar.o) {
                        boolean z15 = true;
                        exaVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - exaVar.m)) / 1000.0f, 0.25f);
                        float f = exaVar.n + min;
                        exaVar.n = f;
                        axa axaVar = exaVar.j;
                        if (f > hm.R1(0.1f, 1.0f, exaVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = axaVar.f(z, min);
                        axa axaVar2 = exaVar.k;
                        if (exaVar.n > hm.R1(0.1f, 1.0f, exaVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = axaVar2.f(z2, min);
                        float f4 = exaVar.i.f(exaVar.j.b(0.5f), min);
                        axa axaVar3 = exaVar.h;
                        if (exaVar.j.b(0.5f) && exaVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = axaVar3.f(z3, min);
                        exaVar.m = currentTimeMillis;
                        if (exaVar.j.c() && exaVar.i.c() && exaVar.h.c() && !exaVar.p) {
                            exaVar.p = true;
                            hm.c3(new ywa(exaVar, (byte) 2));
                        }
                        if (exaVar.j.c() && exaVar.i.c() && exaVar.h.b(0.25f) && !exaVar.q) {
                            exaVar.q = true;
                            hm.c3(new ywa(exaVar, (byte) 3));
                        }
                        jxa jxaVar = exaVar.b;
                        if (jxaVar != null) {
                            axa axaVar4 = exaVar.h;
                            zwa zwaVar = axaVar4.b;
                            float f6 = axaVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            zwa zwaVar2 = axaVar4.i;
                            if (zwaVar == zwaVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            zwa zwaVar3 = axaVar4.c;
                            if (zwaVar3 == zwaVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            zwa zwaVar4 = axaVar4.d;
                            float f8 = f6 + 1.0f;
                            if (zwaVar4 == zwaVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            jxaVar.a(zwaVar, f7, z12, zwaVar3, f6, z13, zwaVar4, f8, z14);
                        }
                        jxa jxaVar2 = exaVar.c;
                        if (jxaVar2 != null) {
                            axa axaVar5 = exaVar.i;
                            zwa zwaVar5 = axaVar5.b;
                            float f9 = axaVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            zwa zwaVar6 = axaVar5.i;
                            if (zwaVar5 == zwaVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            zwa zwaVar7 = axaVar5.c;
                            if (zwaVar7 == zwaVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            zwa zwaVar8 = axaVar5.d;
                            float f11 = f9 + 1.0f;
                            if (zwaVar8 == zwaVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            jxaVar2.a(zwaVar5, f10, z9, zwaVar7, f9, z10, zwaVar8, f11, z11);
                        }
                        jxa jxaVar3 = exaVar.d;
                        if (jxaVar3 != null) {
                            axa axaVar6 = exaVar.k;
                            zwa zwaVar9 = axaVar6.b;
                            float f12 = axaVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            zwa zwaVar10 = axaVar6.i;
                            if (zwaVar9 == zwaVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            zwa zwaVar11 = axaVar6.c;
                            if (zwaVar11 == zwaVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            zwa zwaVar12 = axaVar6.d;
                            float f14 = f12 + 1.0f;
                            if (zwaVar12 == zwaVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            jxaVar3.a(zwaVar9, f13, z6, zwaVar11, f12, z7, zwaVar12, f14, z8);
                        }
                        oxaVar.g(0, ((dxa) exaVar.i.c).c, true);
                        hxa hxaVar = oxaVar.c;
                        axa axaVar7 = exaVar.h;
                        zwa zwaVar13 = axaVar7.b;
                        cxa cxaVar = (cxa) zwaVar13;
                        float f15 = axaVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        zwa zwaVar14 = axaVar7.i;
                        if (zwaVar13 == zwaVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        zwa zwaVar15 = axaVar7.c;
                        cxa cxaVar2 = (cxa) zwaVar15;
                        if (zwaVar15 == zwaVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        zwa zwaVar16 = axaVar7.d;
                        cxa cxaVar3 = (cxa) zwaVar16;
                        float f17 = f15 + 1.0f;
                        if (zwaVar16 != zwaVar14) {
                            z15 = false;
                        }
                        axa axaVar8 = exaVar.j;
                        float f18 = axaVar8.e - f2;
                        hxaVar.a = cxaVar;
                        hxaVar.b = cxaVar2;
                        hxaVar.c = cxaVar3;
                        hxaVar.d = f16;
                        hxaVar.e = f15;
                        hxaVar.f = f17;
                        hxaVar.h = z4;
                        hxaVar.n = z5;
                        hxaVar.r = z15;
                        hxaVar.s = (bxa) axaVar8.b;
                        hxaVar.w = (bxa) axaVar8.c;
                        hxaVar.x = (bxa) axaVar8.d;
                        hxaVar.y = f18 - 1.0f;
                        hxaVar.E = f18;
                        hxaVar.F = f18 + 1.0f;
                        hxaVar.invalidate();
                        exaVar.u = false;
                        exaVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                exaVar.o = false;
                exaVar.a.c.c();
                eua euaVar = exaVar.r;
                if (euaVar != null) {
                    euaVar.run();
                    return;
                }
                return;
            default:
                eua euaVar2 = exaVar.s;
                if (euaVar2 != null) {
                    euaVar2.run();
                    return;
                }
                return;
        }
    }
}
