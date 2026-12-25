package defpackage;
public final class ydd implements kz3 {
    public final byte a;
    public final ded b;

    public ydd(ded dedVar, byte b) {
        this.a = b;
        this.b = dedVar;
    }

    @Override
    public final void a(h8b h8bVar, float f, float f2) {
        byte b = this.a;
        ded dedVar = this.b;
        switch (b) {
            case 0:
                dedVar.c.setScaleX(f);
                dedVar.c.setScaleY(f);
                return;
            default:
                dedVar.T = f2;
                return;
        }
    }
}
