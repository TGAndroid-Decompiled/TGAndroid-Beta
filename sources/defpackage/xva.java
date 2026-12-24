package defpackage;
public final class xva extends awa {
    public final byte f;
    public final bwa g;

    public xva(bwa bwaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = bwaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        bwa bwaVar = this.g;
        switch (b) {
            case 0:
                sva svaVar = bwaVar.h;
                double atan2 = Math.atan2(svaVar.c - svaVar.j, svaVar.b - svaVar.i) + 3.141592653589793d;
                sva svaVar2 = bwaVar.h;
                double d = svaVar2.k / 5.5f;
                this.d = svaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = bwaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                sva svaVar3 = bwaVar.h;
                float f = svaVar3.c;
                this.d = svaVar3.b + svaVar3.d;
                this.e = f;
                return;
            case 2:
                sva svaVar4 = bwaVar.h;
                float min = Math.min(svaVar4.d, svaVar4.e);
                sva svaVar5 = bwaVar.h;
                this.d = (0.95105654f * min) + svaVar5.b;
                this.e = ((-0.309017f) * min) + svaVar5.c;
                return;
            case 3:
                sva svaVar6 = bwaVar.h;
                this.d = svaVar6.b;
                this.e = svaVar6.c - Math.abs(svaVar6.e);
                return;
            case 4:
                sva svaVar7 = bwaVar.h;
                float f2 = svaVar7.i;
                float f3 = svaVar7.j;
                svaVar7.i = f2;
                svaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                sva svaVar8 = bwaVar.h;
                this.d = svaVar8.b;
                this.e = svaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        bwa bwaVar = this.g;
        switch (b) {
            case 0:
                sva svaVar = bwaVar.h;
                double atan2 = Math.atan2(svaVar.c - svaVar.j, svaVar.b - svaVar.i) + 1.5707963267948966d;
                sva svaVar2 = bwaVar.h;
                sva svaVar3 = bwaVar.h;
                float f3 = svaVar3.b;
                float f4 = svaVar3.c;
                bwaVar.getClass();
                svaVar3.k = Math.min((phf.a(svaVar2.b, svaVar2.c, svaVar2.i, svaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                sva svaVar4 = bwaVar.h;
                float a = phf.a(svaVar4.b, svaVar4.c, f, f2);
                svaVar4.e = a;
                svaVar4.d = a;
                return;
            case 2:
                sva svaVar5 = bwaVar.h;
                float a2 = phf.a(svaVar5.b, svaVar5.c, f, f2);
                svaVar5.e = a2;
                svaVar5.d = a2;
                sva svaVar6 = bwaVar.h;
                svaVar6.h = (float) ((((float) Math.atan2(svaVar6.c - f2, f - svaVar6.b)) - 0.3141592653589793d) + svaVar6.h);
                a();
                return;
            case 3:
                sva svaVar7 = bwaVar.h;
                svaVar7.h = (float) ((((float) Math.atan2(svaVar7.c - f2, f - svaVar7.b)) - 1.5707963267948966d) + svaVar7.h);
                while (i < bwaVar.m.size()) {
                    awa awaVar = (awa) bwaVar.m.get(i);
                    if (awaVar instanceof zva) {
                        awaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                sva svaVar8 = bwaVar.h;
                svaVar8.i = f;
                svaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = svaVar8.c;
                float f6 = svaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = svaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - svaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + svaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = svaVar8.b;
                float f12 = svaVar8.d;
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
                svaVar8.i = f;
                svaVar8.j = f2;
                return;
        }
        while (i < bwaVar.m.size()) {
            awa awaVar2 = (awa) bwaVar.m.get(i);
            if (awaVar2 != this) {
                awaVar2.a();
            }
            i++;
        }
        sva svaVar9 = bwaVar.h;
        svaVar9.b = f;
        svaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public xva(bwa bwaVar, byte b) {
        this.f = b;
        this.g = bwaVar;
    }
}
