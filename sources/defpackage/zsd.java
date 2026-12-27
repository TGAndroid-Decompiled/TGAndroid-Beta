package defpackage;
public final class zsd implements qhe {
    public final byte a;
    public final jud b;

    public zsd(jud judVar, byte b) {
        this.a = b;
        this.b = judVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jud judVar = this.b;
        switch (b) {
            case 0:
                judVar.s1 = ((Float) obj).floatValue();
                judVar.C0.invalidate();
                judVar.f1();
                return;
            case 1:
                judVar.a2 = (opc) obj;
                judVar.Z1 = true;
                judVar.u1(true);
                judVar.Y1 = false;
                return;
            default:
                judVar.g1((uj1) obj);
                return;
        }
    }
}
