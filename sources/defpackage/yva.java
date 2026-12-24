package defpackage;
public final class yva extends awa {
    public final byte f;
    public final xva g;
    public final bwa h;

    public yva(bwa bwaVar, xva xvaVar, byte b) {
        this.f = b;
        this.h = bwaVar;
        this.g = xvaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        bwa bwaVar = this.h;
        switch (b) {
            case 0:
                sva svaVar = bwaVar.h;
                float f = svaVar.i;
                float f2 = svaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                sva svaVar2 = bwaVar.h;
                float f3 = svaVar2.d;
                float f4 = svaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        xva xvaVar = this.g;
        bwa bwaVar = this.h;
        switch (b) {
            case 0:
                sva svaVar = bwaVar.h;
                svaVar.i = f;
                svaVar.j = f2;
                this.d = f;
                this.e = f2;
                xvaVar.a();
                return;
            default:
                sva svaVar2 = bwaVar.h;
                svaVar2.d = f;
                svaVar2.e = f2;
                this.d = f;
                this.e = f2;
                xvaVar.a();
                return;
        }
    }
}
