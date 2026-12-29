package defpackage;
public final class wsf implements gw3 {
    public final byte a;
    public final btf b;

    public wsf(btf btfVar, byte b) {
        this.a = b;
        this.b = btfVar;
    }

    @Override
    public final void a(sza szaVar, float f, float f2) {
        byte b = this.a;
        btf btfVar = this.b;
        switch (b) {
            case 0:
                btfVar.c.setScaleX(f);
                btfVar.c.setScaleY(f);
                return;
            default:
                btfVar.T = f2;
                return;
        }
    }
}
