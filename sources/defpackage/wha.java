package defpackage;
public final class wha extends yha {
    public final byte f;
    public final vha g;
    public final zha h;

    public wha(zha zhaVar, vha vhaVar, byte b) {
        this.f = b;
        this.h = zhaVar;
        this.g = vhaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        zha zhaVar = this.h;
        switch (b) {
            case 0:
                qha qhaVar = zhaVar.h;
                float f = qhaVar.i;
                float f2 = qhaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                qha qhaVar2 = zhaVar.h;
                float f3 = qhaVar2.d;
                float f4 = qhaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        vha vhaVar = this.g;
        zha zhaVar = this.h;
        switch (b) {
            case 0:
                qha qhaVar = zhaVar.h;
                qhaVar.i = f;
                qhaVar.j = f2;
                this.d = f;
                this.e = f2;
                vhaVar.a();
                return;
            default:
                qha qhaVar2 = zhaVar.h;
                qhaVar2.d = f;
                qhaVar2.e = f2;
                this.d = f;
                this.e = f2;
                vhaVar.a();
                return;
        }
    }
}
