package defpackage;
public final class z1d implements ov3 {
    public final byte a;
    public final f2d b;

    public z1d(f2d f2dVar, byte b) {
        this.a = b;
        this.b = f2dVar;
    }

    @Override
    public final void a(jza jzaVar, float f, float f2) {
        byte b = this.a;
        f2d f2dVar = this.b;
        switch (b) {
            case 0:
                f2dVar.c.setScaleX(f);
                f2dVar.c.setScaleY(f);
                return;
            default:
                f2dVar.Q = f2;
                return;
        }
    }
}
