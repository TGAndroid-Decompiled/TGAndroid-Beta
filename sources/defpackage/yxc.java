package defpackage;
public final class yxc implements su3 {
    public final byte a;
    public final eyc b;

    public yxc(eyc eycVar, byte b) {
        this.a = b;
        this.b = eycVar;
    }

    @Override
    public final void a(mva mvaVar, float f, float f2) {
        byte b = this.a;
        eyc eycVar = this.b;
        switch (b) {
            case 0:
                eycVar.c.setScaleX(f);
                eycVar.c.setScaleY(f);
                return;
            default:
                eycVar.Q = f2;
                return;
        }
    }
}
