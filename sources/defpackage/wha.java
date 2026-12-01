package defpackage;
public final class wha extends zha {
    public final byte f;
    public final aia g;

    public wha(aia aiaVar, byte b, boolean z) {
        super(0);
        this.f = b;
        this.g = aiaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        aia aiaVar = this.g;
        switch (b) {
            case 0:
                rha rhaVar = aiaVar.h;
                double atan2 = Math.atan2(rhaVar.c - rhaVar.j, rhaVar.b - rhaVar.i) + 3.141592653589793d;
                rha rhaVar2 = aiaVar.h;
                double d = rhaVar2.k / 5.5f;
                this.d = rhaVar2.b + ((float) (Math.cos(atan2) * d));
                this.e = aiaVar.h.c + ((float) (Math.sin(atan2) * d));
                return;
            case 1:
                rha rhaVar3 = aiaVar.h;
                float f = rhaVar3.c;
                this.d = rhaVar3.b + rhaVar3.d;
                this.e = f;
                return;
            case 2:
                rha rhaVar4 = aiaVar.h;
                float min = Math.min(rhaVar4.d, rhaVar4.e);
                rha rhaVar5 = aiaVar.h;
                this.d = (0.95105654f * min) + rhaVar5.b;
                this.e = ((-0.309017f) * min) + rhaVar5.c;
                return;
            case 3:
                rha rhaVar6 = aiaVar.h;
                this.d = rhaVar6.b;
                this.e = rhaVar6.c - Math.abs(rhaVar6.e);
                return;
            case 4:
                rha rhaVar7 = aiaVar.h;
                float f2 = rhaVar7.i;
                float f3 = rhaVar7.j;
                rhaVar7.i = f2;
                rhaVar7.j = f3;
                this.d = f2;
                this.e = f3;
                return;
            default:
                rha rhaVar8 = aiaVar.h;
                this.d = rhaVar8.b;
                this.e = rhaVar8.c;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        int i = 0;
        aia aiaVar = this.g;
        switch (b) {
            case 0:
                rha rhaVar = aiaVar.h;
                double atan2 = Math.atan2(rhaVar.c - rhaVar.j, rhaVar.b - rhaVar.i) + 1.5707963267948966d;
                rha rhaVar2 = aiaVar.h;
                rha rhaVar3 = aiaVar.h;
                float f3 = rhaVar3.b;
                float f4 = rhaVar3.c;
                aiaVar.getClass();
                rhaVar3.k = Math.min((aze.a(rhaVar2.b, rhaVar2.c, rhaVar2.i, rhaVar2.j) * 5.5f) / 2.0f, Math.max(100.0f, (-((float) ((Math.cos(atan2) * (f4 - f2)) - (Math.sin(atan2) * (f3 - f))))) * 5.5f));
                a();
                return;
            case 1:
                this.d = f;
                this.e = f2;
                rha rhaVar4 = aiaVar.h;
                float a = aze.a(rhaVar4.b, rhaVar4.c, f, f2);
                rhaVar4.e = a;
                rhaVar4.d = a;
                return;
            case 2:
                rha rhaVar5 = aiaVar.h;
                float a2 = aze.a(rhaVar5.b, rhaVar5.c, f, f2);
                rhaVar5.e = a2;
                rhaVar5.d = a2;
                rha rhaVar6 = aiaVar.h;
                rhaVar6.h = (float) ((((float) Math.atan2(rhaVar6.c - f2, f - rhaVar6.b)) - 0.3141592653589793d) + rhaVar6.h);
                a();
                return;
            case 3:
                rha rhaVar7 = aiaVar.h;
                rhaVar7.h = (float) ((((float) Math.atan2(rhaVar7.c - f2, f - rhaVar7.b)) - 1.5707963267948966d) + rhaVar7.h);
                while (i < aiaVar.m.size()) {
                    zha zhaVar = (zha) aiaVar.m.get(i);
                    if (zhaVar instanceof yha) {
                        zhaVar.a();
                    }
                    i++;
                }
                return;
            case 4:
                rha rhaVar8 = aiaVar.h;
                rhaVar8.i = f;
                rhaVar8.j = f2;
                this.d = f;
                this.e = f2;
                float f5 = rhaVar8.c;
                float f6 = rhaVar8.e;
                float f7 = f5 - f6;
                int i2 = (f2 > f7 ? 1 : (f2 == f7 ? 0 : -1));
                if (i2 > 0 && f2 < f5 + f6) {
                    float f8 = rhaVar8.b;
                    if (f <= f8) {
                        float f9 = f8 - rhaVar8.d;
                        if (f > f9) {
                            this.d = f9;
                            f = f9;
                        }
                    }
                    if (f > f5) {
                        float f10 = f8 + rhaVar8.d;
                        if (f < f10) {
                            this.d = f10;
                            f = f10;
                        }
                    }
                }
                float f11 = rhaVar8.b;
                float f12 = rhaVar8.d;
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
                rhaVar8.i = f;
                rhaVar8.j = f2;
                return;
        }
        while (i < aiaVar.m.size()) {
            zha zhaVar2 = (zha) aiaVar.m.get(i);
            if (zhaVar2 != this) {
                zhaVar2.a();
            }
            i++;
        }
        rha rhaVar9 = aiaVar.h;
        rhaVar9.b = f;
        rhaVar9.c = f2;
        this.d = f;
        this.e = f2;
    }

    public wha(aia aiaVar, byte b) {
        this.f = b;
        this.g = aiaVar;
    }
}
