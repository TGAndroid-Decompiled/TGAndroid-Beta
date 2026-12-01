package defpackage;
public final class zya implements Runnable {
    public final byte a;
    public final fza b;

    public zya(fza fzaVar, byte b) {
        this.a = b;
        this.b = fzaVar;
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
        fza fzaVar = this.b;
        switch (b) {
            case 0:
                fzaVar.b();
                return;
            case 1:
                pza pzaVar = fzaVar.a;
                if (!fzaVar.u) {
                    fzaVar.v = false;
                    if (fzaVar.o) {
                        boolean z15 = true;
                        fzaVar.u = true;
                        long currentTimeMillis = System.currentTimeMillis();
                        float min = Math.min(((float) (currentTimeMillis - fzaVar.m)) / 1000.0f, 0.25f);
                        float f = fzaVar.n + min;
                        fzaVar.n = f;
                        bza bzaVar = fzaVar.j;
                        if (f > gl.S1(0.1f, 1.0f, fzaVar.t)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = bzaVar.f(z, min);
                        bza bzaVar2 = fzaVar.k;
                        if (fzaVar.n > gl.S1(0.1f, 1.0f, fzaVar.t)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f3 = bzaVar2.f(z2, min);
                        float f4 = fzaVar.i.f(fzaVar.j.b(0.5f), min);
                        bza bzaVar3 = fzaVar.h;
                        if (fzaVar.j.b(0.5f) && fzaVar.i.b(0.5f)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float f5 = bzaVar3.f(z3, min);
                        fzaVar.m = currentTimeMillis;
                        if (fzaVar.j.c() && fzaVar.i.c() && fzaVar.h.c() && !fzaVar.p) {
                            fzaVar.p = true;
                            gl.d3(new zya(fzaVar, (byte) 2));
                        }
                        if (fzaVar.j.c() && fzaVar.i.c() && fzaVar.h.b(0.25f) && !fzaVar.q) {
                            fzaVar.q = true;
                            gl.d3(new zya(fzaVar, (byte) 3));
                        }
                        kza kzaVar = fzaVar.b;
                        if (kzaVar != null) {
                            bza bzaVar4 = fzaVar.h;
                            aza azaVar = bzaVar4.b;
                            float f6 = bzaVar4.e - f5;
                            float f7 = f6 - 1.0f;
                            aza azaVar2 = bzaVar4.i;
                            if (azaVar == azaVar2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            aza azaVar3 = bzaVar4.c;
                            if (azaVar3 == azaVar2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            aza azaVar4 = bzaVar4.d;
                            float f8 = f6 + 1.0f;
                            if (azaVar4 == azaVar2) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            kzaVar.a(azaVar, f7, z12, azaVar3, f6, z13, azaVar4, f8, z14);
                        }
                        kza kzaVar2 = fzaVar.c;
                        if (kzaVar2 != null) {
                            bza bzaVar5 = fzaVar.i;
                            aza azaVar5 = bzaVar5.b;
                            float f9 = bzaVar5.e - f4;
                            float f10 = f9 - 1.0f;
                            aza azaVar6 = bzaVar5.i;
                            if (azaVar5 == azaVar6) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            aza azaVar7 = bzaVar5.c;
                            if (azaVar7 == azaVar6) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            aza azaVar8 = bzaVar5.d;
                            float f11 = f9 + 1.0f;
                            if (azaVar8 == azaVar6) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            kzaVar2.a(azaVar5, f10, z9, azaVar7, f9, z10, azaVar8, f11, z11);
                        }
                        kza kzaVar3 = fzaVar.d;
                        if (kzaVar3 != null) {
                            bza bzaVar6 = fzaVar.k;
                            aza azaVar9 = bzaVar6.b;
                            float f12 = bzaVar6.e - f3;
                            float f13 = f12 - 1.0f;
                            aza azaVar10 = bzaVar6.i;
                            if (azaVar9 == azaVar10) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            aza azaVar11 = bzaVar6.c;
                            if (azaVar11 == azaVar10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            aza azaVar12 = bzaVar6.d;
                            float f14 = f12 + 1.0f;
                            if (azaVar12 == azaVar10) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            kzaVar3.a(azaVar9, f13, z6, azaVar11, f12, z7, azaVar12, f14, z8);
                        }
                        pzaVar.g(0, ((eza) fzaVar.i.c).c, true);
                        iza izaVar = pzaVar.c;
                        bza bzaVar7 = fzaVar.h;
                        aza azaVar13 = bzaVar7.b;
                        dza dzaVar = (dza) azaVar13;
                        float f15 = bzaVar7.e - f5;
                        float f16 = f15 - 1.0f;
                        aza azaVar14 = bzaVar7.i;
                        if (azaVar13 == azaVar14) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        aza azaVar15 = bzaVar7.c;
                        dza dzaVar2 = (dza) azaVar15;
                        if (azaVar15 == azaVar14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        aza azaVar16 = bzaVar7.d;
                        dza dzaVar3 = (dza) azaVar16;
                        float f17 = f15 + 1.0f;
                        if (azaVar16 != azaVar14) {
                            z15 = false;
                        }
                        bza bzaVar8 = fzaVar.j;
                        float f18 = bzaVar8.e - f2;
                        izaVar.a = dzaVar;
                        izaVar.b = dzaVar2;
                        izaVar.c = dzaVar3;
                        izaVar.d = f16;
                        izaVar.e = f15;
                        izaVar.f = f17;
                        izaVar.h = z4;
                        izaVar.n = z5;
                        izaVar.r = z15;
                        izaVar.s = (cza) bzaVar8.b;
                        izaVar.w = (cza) bzaVar8.c;
                        izaVar.x = (cza) bzaVar8.d;
                        izaVar.y = f18 - 1.0f;
                        izaVar.E = f18;
                        izaVar.F = f18 + 1.0f;
                        izaVar.invalidate();
                        fzaVar.u = false;
                        fzaVar.b();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                fzaVar.o = false;
                fzaVar.a.c.c();
                ewa ewaVar = fzaVar.r;
                if (ewaVar != null) {
                    ewaVar.run();
                    return;
                }
                return;
            default:
                ewa ewaVar2 = fzaVar.s;
                if (ewaVar2 != null) {
                    ewaVar2.run();
                    return;
                }
                return;
        }
    }
}
