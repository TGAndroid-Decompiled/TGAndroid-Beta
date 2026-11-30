package defpackage;
public final class zvc implements et3 {
    public final byte a;
    public final ewc b;

    public zvc(ewc ewcVar, byte b) {
        this.a = b;
        this.b = ewcVar;
    }

    @Override
    public final void a(pta ptaVar, float f, float f2) {
        byte b = this.a;
        ewc ewcVar = this.b;
        switch (b) {
            case 0:
                ewcVar.c.setScaleX(f);
                ewcVar.c.setScaleY(f);
                return;
            default:
                ewcVar.Q = f2;
                return;
        }
    }
}
