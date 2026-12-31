package defpackage;
public final class w0g implements qu3 {
    public final byte a;
    public final b1g b;

    public w0g(b1g b1gVar, byte b) {
        this.a = b;
        this.b = b1gVar;
    }

    @Override
    public final void a(ata ataVar, float f, float f2) {
        byte b = this.a;
        b1g b1gVar = this.b;
        switch (b) {
            case 0:
                b1gVar.c.setScaleX(f);
                b1gVar.c.setScaleY(f);
                return;
            default:
                b1gVar.T = f2;
                return;
        }
    }
}
