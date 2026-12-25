package defpackage;
public final class xua extends ava {
    public final byte f;
    public final bva g;

    public xua(bva bvaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = bvaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        bva bvaVar = this.g;
        switch (b) {
            case 0:
                sua suaVar = bvaVar.h;
                double atan2 = Math.atan2(suaVar.c - suaVar.j, suaVar.b - suaVar.i) + 3.141592653589793d;
                sua suaVar2 = bvaVar.h;
                double d = suaVar2.k / 5.5f;
                this.d = suaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = bvaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                sua suaVar3 = bvaVar.h;
                float f = suaVar3.c;
                this.d = suaVar3.b + suaVar3.d;
                this.e = f;
                return;
            case 2:
                sua suaVar4 = bvaVar.h;
                float min = Math.min(suaVar4.d, suaVar4.e);
                sua suaVar5 = bvaVar.h;
                this.d = (0.95105654f * min) + suaVar5.b;
                this.e = ((-0.309017f) * min) + suaVar5.c;
                return;
            case 3:
                sua suaVar6 = bvaVar.h;
                this.d = suaVar6.b;
                this.e = suaVar6.c - Math.abs(suaVar6.e);
                return;
            case 4:
                sua suaVar7 = bvaVar.h;
                float f2 = suaVar7.i;
                float f3 = suaVar7.j;
                suaVar7.i = f2;
                suaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                sua suaVar8 = bvaVar.h;
                this.d = suaVar8.b;
                this.e = suaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        bva bvaVar = this.g;
        switch (b) {
            case 0:
                sua suaVar = bvaVar.h;
                double atan2 = Math.atan2(suaVar.c - suaVar.j, suaVar.b - suaVar.i) + 1.5707963267948966d;
                sua suaVar2 = bvaVar.h;
                sua suaVar3 = bvaVar.h;
                float f3 = suaVar3.b;
                float f4 = suaVar3.c;
                bvaVar.getClass();
                suaVar3.k = Math.min((hgf.a(suaVar2.b, suaVar2.c, suaVar2.i, suaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                sua suaVar4 = bvaVar.h;
                float a = hgf.a(suaVar4.b, suaVar4.c, f, f2);
                suaVar4.e = a;
                suaVar4.d = a;
                return;
            case 2:
                sua suaVar5 = bvaVar.h;
                float a2 = hgf.a(suaVar5.b, suaVar5.c, f, f2);
                suaVar5.e = a2;
                suaVar5.d = a2;
                sua suaVar6 = bvaVar.h;
                suaVar6.h = (float) ((((float) Math.atan2(suaVar6.c - f2, f - suaVar6.b)) - 0.3141592653589793d) + suaVar6.h);
                a();
                return;
            case 3:
                sua suaVar7 = bvaVar.h;
                suaVar7.h = (float) ((((float) Math.atan2(suaVar7.c - f2, f - suaVar7.b)) - 1.5707963267948966d) + suaVar7.h);
                while (i < bvaVar.m.size()) {
                    ava avaVar = (ava) bvaVar.m.get(i);
                    if (avaVar instanceof zua) {
                        avaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                sua suaVar8 = bvaVar.h;
                suaVar8.i = f;
                suaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = suaVar8.c;
                float f6 = suaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = suaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - suaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + suaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = suaVar8.b;
                float f12 = suaVar8.d;
                if (f > f11 - f12 && f < f11 + f12) {
                    if (f2 <= f5 && i2 > 0) {
                        this.e = f7;
                        f2 = f7;
                    } else if (f2 > f5) {
                        float f13 = f5 + f6;
                        if (f2 < f13) {
                            this.e = f13;
                            f2 = f13;
                        }
                    }
                }
                suaVar8.i = f;
                suaVar8.j = f2;
                return;
        }
        while (i < bvaVar.m.size()) {
            ava avaVar2 = (ava) bvaVar.m.get(i);
            if (avaVar2 != this) {
                avaVar2.a();
            }
            i++;
        }
        sua suaVar9 = bvaVar.h;
        suaVar9.b = f;
        suaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public xua(bva bvaVar, byte b) {
        this.f = b;
        this.g = bvaVar;
    }
}
