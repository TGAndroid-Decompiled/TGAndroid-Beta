package defpackage;
public final class xha extends zha {
    public final byte f;
    public final wha g;
    public final aia h;

    public xha(aia aiaVar, wha whaVar, byte b) {
        this.f = b;
        this.h = aiaVar;
        this.g = whaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        aia aiaVar = this.h;
        switch (b) {
            case 0:
                rha rhaVar = aiaVar.h;
                float f = rhaVar.i;
                float f2 = rhaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                rha rhaVar2 = aiaVar.h;
                float f3 = rhaVar2.d;
                float f4 = rhaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        wha whaVar = this.g;
        aia aiaVar = this.h;
        switch (b) {
            case 0:
                rha rhaVar = aiaVar.h;
                rhaVar.i = f;
                rhaVar.j = f2;
                this.d = f;
                this.e = f2;
                whaVar.a();
                return;
            default:
                rha rhaVar2 = aiaVar.h;
                rhaVar2.d = f;
                rhaVar2.e = f2;
                this.d = f;
                this.e = f2;
                whaVar.a();
                return;
        }
    }
}
