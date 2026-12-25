package defpackage;
public final class yua extends ava {
    public final byte f;
    public final xua g;
    public final bva h;

    public yua(bva bvaVar, xua xuaVar, byte b) {
        this.f = b;
        this.h = bvaVar;
        this.g = xuaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        bva bvaVar = this.h;
        switch (b) {
            case 0:
                sua suaVar = bvaVar.h;
                float f = suaVar.i;
                float f2 = suaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                sua suaVar2 = bvaVar.h;
                float f3 = suaVar2.d;
                float f4 = suaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        xua xuaVar = this.g;
        bva bvaVar = this.h;
        switch (b) {
            case 0:
                sua suaVar = bvaVar.h;
                suaVar.i = f;
                suaVar.j = f2;
                this.d = f;
                this.e = f2;
                xuaVar.a();
                return;
            default:
                sua suaVar2 = bvaVar.h;
                suaVar2.d = f;
                suaVar2.e = f2;
                this.d = f;
                this.e = f2;
                xuaVar.a();
                return;
        }
    }
}
