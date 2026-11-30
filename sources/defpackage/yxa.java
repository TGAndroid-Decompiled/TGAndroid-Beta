package defpackage;
public final class yxa implements Runnable {
    public final byte a;
    public final eya b;

    public yxa(eya eyaVar, byte b) {
        this.a = b;
        this.b = eyaVar;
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
        eya eyaVar = this.b;
        switch (b) {
            case 0:
                eyaVar.b();
                return;
            case 1:
                oya oyaVar = eyaVar.a;
                if (!eyaVar.u) {
                    eyaVar.v = false;
                    if (eyaVar.o) {
                        boolean z15 = true;
                        eyaVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - eyaVar.m)) / 1000.0f, 0.25f);
                        float f = eyaVar.n + min;
                        eyaVar.n = f;
                        aya ayaVar = eyaVar.j;
                        if (f > hl.S1(0.1f, 1.0f, eyaVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = ayaVar.f(z, min);
                        aya ayaVar2 = eyaVar.k;
                        if (eyaVar.n > hl.S1(0.1f, 1.0f, eyaVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = ayaVar2.f(z2, min);
                        float f4 = eyaVar.i.f(eyaVar.j.b(0.5f), min);
                        aya ayaVar3 = eyaVar.h;
                        if (eyaVar.j.b(0.5f) && eyaVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = ayaVar3.f(z3, min);
                        eyaVar.m = currentTimeMillis;
                        if (eyaVar.j.c() && eyaVar.i.c() && eyaVar.h.c() && !eyaVar.p) {
                            eyaVar.p = true;
                            hl.d3(new yxa(eyaVar, (byte) 2));
                        }
                        if (eyaVar.j.c() && eyaVar.i.c() && eyaVar.h.b(0.25f) && !eyaVar.q) {
                            eyaVar.q = true;
                            hl.d3(new yxa(eyaVar, (byte) 3));
                        }
                        jya jyaVar = eyaVar.b;
                        if (jyaVar != null) {
                            aya ayaVar4 = eyaVar.h;
                            zxa zxaVar = ayaVar4.b;
                            float f6 = ayaVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            zxa zxaVar2 = ayaVar4.i;
                            if (zxaVar == zxaVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            zxa zxaVar3 = ayaVar4.c;
                            if (zxaVar3 == zxaVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            zxa zxaVar4 = ayaVar4.d;
                            float f8 = f6 + 1.0f;
                            if (zxaVar4 == zxaVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            jyaVar.a(zxaVar, f7, z12, zxaVar3, f6, z13, zxaVar4, f8, z14);
                        }
                        jya jyaVar2 = eyaVar.c;
                        if (jyaVar2 != null) {
                            aya ayaVar5 = eyaVar.i;
                            zxa zxaVar5 = ayaVar5.b;
                            float f9 = ayaVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            zxa zxaVar6 = ayaVar5.i;
                            if (zxaVar5 == zxaVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            zxa zxaVar7 = ayaVar5.c;
                            if (zxaVar7 == zxaVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            zxa zxaVar8 = ayaVar5.d;
                            float f11 = f9 + 1.0f;
                            if (zxaVar8 == zxaVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            jyaVar2.a(zxaVar5, f10, z9, zxaVar7, f9, z10, zxaVar8, f11, z11);
                        }
                        jya jyaVar3 = eyaVar.d;
                        if (jyaVar3 != null) {
                            aya ayaVar6 = eyaVar.k;
                            zxa zxaVar9 = ayaVar6.b;
                            float f12 = ayaVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            zxa zxaVar10 = ayaVar6.i;
                            if (zxaVar9 == zxaVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            zxa zxaVar11 = ayaVar6.c;
                            if (zxaVar11 == zxaVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            zxa zxaVar12 = ayaVar6.d;
                            float f14 = f12 + 1.0f;
                            if (zxaVar12 == zxaVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            jyaVar3.a(zxaVar9, f13, z6, zxaVar11, f12, z7, zxaVar12, f14, z8);
                        }
                        oyaVar.g(0, ((dya) eyaVar.i.c).c, true);
                        hya hyaVar = oyaVar.c;
                        aya ayaVar7 = eyaVar.h;
                        zxa zxaVar13 = ayaVar7.b;
                        cya cyaVar = (cya) zxaVar13;
                        float f15 = ayaVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        zxa zxaVar14 = ayaVar7.i;
                        if (zxaVar13 == zxaVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        zxa zxaVar15 = ayaVar7.c;
                        cya cyaVar2 = (cya) zxaVar15;
                        if (zxaVar15 == zxaVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        zxa zxaVar16 = ayaVar7.d;
                        cya cyaVar3 = (cya) zxaVar16;
                        float f17 = f15 + 1.0f;
                        if (zxaVar16 != zxaVar14) {
                            z15 = false;
                        }
                        aya ayaVar8 = eyaVar.j;
                        float f18 = ayaVar8.e - f2;
                        hyaVar.a = cyaVar;
                        hyaVar.b = cyaVar2;
                        hyaVar.c = cyaVar3;
                        hyaVar.d = f16;
                        hyaVar.e = f15;
                        hyaVar.f = f17;
                        hyaVar.h = z4;
                        hyaVar.n = z5;
                        hyaVar.r = z15;
                        hyaVar.s = (bya) ayaVar8.b;
                        hyaVar.w = (bya) ayaVar8.c;
                        hyaVar.x = (bya) ayaVar8.d;
                        hyaVar.y = f18 - 1.0f;
                        hyaVar.E = f18;
                        hyaVar.F = f18 + 1.0f;
                        hyaVar.invalidate();
                        eyaVar.u = false;
                        eyaVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                eyaVar.o = false;
                eyaVar.a.c.c();
                dva dvaVar = eyaVar.r;
                if (dvaVar != null) {
                    dvaVar.run();
                    return;
                }
                return;
            default:
                dva dvaVar2 = eyaVar.s;
                if (dvaVar2 != null) {
                    dvaVar2.run();
                    return;
                }
                return;
        }
    }
}
