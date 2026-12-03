package defpackage;
public final class vza implements Runnable {
    public final byte a;
    public final b0b b;

    public vza(b0b b0bVar, byte b) {
        this.a = b;
        this.b = b0bVar;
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
        b0b b0bVar = this.b;
        switch (b) {
            case 0:
                b0bVar.b();
                return;
            case 1:
                l0b l0bVar = b0bVar.a;
                if (!b0bVar.u) {
                    b0bVar.v = false;
                    if (b0bVar.o) {
                        boolean z15 = true;
                        b0bVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - b0bVar.m)) / 1000.0f, 0.25f);
                        float f = b0bVar.n + min;
                        b0bVar.n = f;
                        xza xzaVar = b0bVar.j;
                        if (f > ol.S1(0.1f, 1.0f, b0bVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = xzaVar.f(z, min);
                        xza xzaVar2 = b0bVar.k;
                        if (b0bVar.n > ol.S1(0.1f, 1.0f, b0bVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = xzaVar2.f(z2, min);
                        float f4 = b0bVar.i.f(b0bVar.j.b(0.5f), min);
                        xza xzaVar3 = b0bVar.h;
                        if (b0bVar.j.b(0.5f) && b0bVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = xzaVar3.f(z3, min);
                        b0bVar.m = currentTimeMillis;
                        if (b0bVar.j.c() && b0bVar.i.c() && b0bVar.h.c() && !b0bVar.p) {
                            b0bVar.p = true;
                            ol.d3(new vza(b0bVar, (byte) 2));
                        }
                        if (b0bVar.j.c() && b0bVar.i.c() && b0bVar.h.b(0.25f) && !b0bVar.q) {
                            b0bVar.q = true;
                            ol.d3(new vza(b0bVar, (byte) 3));
                        }
                        g0b g0bVar = b0bVar.b;
                        if (g0bVar != null) {
                            xza xzaVar4 = b0bVar.h;
                            wza wzaVar = xzaVar4.b;
                            float f6 = xzaVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            wza wzaVar2 = xzaVar4.i;
                            if (wzaVar == wzaVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            wza wzaVar3 = xzaVar4.c;
                            if (wzaVar3 == wzaVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            wza wzaVar4 = xzaVar4.d;
                            float f8 = f6 + 1.0f;
                            if (wzaVar4 == wzaVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            g0bVar.a(wzaVar, f7, z12, wzaVar3, f6, z13, wzaVar4, f8, z14);
                        }
                        g0b g0bVar2 = b0bVar.c;
                        if (g0bVar2 != null) {
                            xza xzaVar5 = b0bVar.i;
                            wza wzaVar5 = xzaVar5.b;
                            float f9 = xzaVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            wza wzaVar6 = xzaVar5.i;
                            if (wzaVar5 == wzaVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            wza wzaVar7 = xzaVar5.c;
                            if (wzaVar7 == wzaVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            wza wzaVar8 = xzaVar5.d;
                            float f11 = f9 + 1.0f;
                            if (wzaVar8 == wzaVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            g0bVar2.a(wzaVar5, f10, z9, wzaVar7, f9, z10, wzaVar8, f11, z11);
                        }
                        g0b g0bVar3 = b0bVar.d;
                        if (g0bVar3 != null) {
                            xza xzaVar6 = b0bVar.k;
                            wza wzaVar9 = xzaVar6.b;
                            float f12 = xzaVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            wza wzaVar10 = xzaVar6.i;
                            if (wzaVar9 == wzaVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            wza wzaVar11 = xzaVar6.c;
                            if (wzaVar11 == wzaVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            wza wzaVar12 = xzaVar6.d;
                            float f14 = f12 + 1.0f;
                            if (wzaVar12 == wzaVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            g0bVar3.a(wzaVar9, f13, z6, wzaVar11, f12, z7, wzaVar12, f14, z8);
                        }
                        l0bVar.g(0, ((a0b) b0bVar.i.c).c, true);
                        e0b e0bVar = l0bVar.c;
                        xza xzaVar7 = b0bVar.h;
                        wza wzaVar13 = xzaVar7.b;
                        zza zzaVar = (zza) wzaVar13;
                        float f15 = xzaVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        wza wzaVar14 = xzaVar7.i;
                        if (wzaVar13 == wzaVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        wza wzaVar15 = xzaVar7.c;
                        zza zzaVar2 = (zza) wzaVar15;
                        if (wzaVar15 == wzaVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        wza wzaVar16 = xzaVar7.d;
                        zza zzaVar3 = (zza) wzaVar16;
                        float f17 = f15 + 1.0f;
                        if (wzaVar16 != wzaVar14) {
                            z15 = false;
                        }
                        xza xzaVar8 = b0bVar.j;
                        float f18 = xzaVar8.e - f2;
                        e0bVar.a = zzaVar;
                        e0bVar.b = zzaVar2;
                        e0bVar.c = zzaVar3;
                        e0bVar.d = f16;
                        e0bVar.e = f15;
                        e0bVar.f = f17;
                        e0bVar.h = z4;
                        e0bVar.n = z5;
                        e0bVar.r = z15;
                        e0bVar.s = (yza) xzaVar8.b;
                        e0bVar.w = (yza) xzaVar8.c;
                        e0bVar.x = (yza) xzaVar8.d;
                        e0bVar.y = f18 - 1.0f;
                        e0bVar.E = f18;
                        e0bVar.F = f18 + 1.0f;
                        e0bVar.invalidate();
                        b0bVar.u = false;
                        b0bVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                b0bVar.o = false;
                b0bVar.a.c.c();
                axa axaVar = b0bVar.r;
                if (axaVar != null) {
                    axaVar.run();
                    return;
                }
                return;
            default:
                axa axaVar2 = b0bVar.s;
                if (axaVar2 != null) {
                    axaVar2.run();
                    return;
                }
                return;
        }
    }
}
