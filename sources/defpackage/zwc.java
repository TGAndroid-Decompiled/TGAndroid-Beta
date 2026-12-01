package defpackage;
public final class zwc implements yt3 {
    public final byte a;
    public final fxc b;

    public zwc(fxc fxcVar, byte b) {
        this.a = b;
        this.b = fxcVar;
    }

    @Override
    public final void a(qua quaVar, float f, float f2) {
        byte b = this.a;
        fxc fxcVar = this.b;
        switch (b) {
            case 0:
                fxcVar.c.setScaleX(f);
                fxcVar.c.setScaleY(f);
                return;
            default:
                fxcVar.Q = f2;
                return;
        }
    }
}
