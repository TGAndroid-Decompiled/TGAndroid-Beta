package defpackage;
public final class x11 implements et3 {
    public final byte a;
    public final a21 b;
    public final yt2 c;

    public x11(yt2 yt2Var, a21 a21Var, byte b) {
        this.a = b;
        this.c = yt2Var;
        this.b = a21Var;
    }

    @Override
    public final void a(pta ptaVar, float f, float f2) {
        byte b = this.a;
        a21 a21Var = this.b;
        yt2 yt2Var = this.c;
        switch (b) {
            case 0:
                ((gw) yt2Var).accept(Float.valueOf(a21Var.getTranslationY()));
                return;
            default:
                ((d52) yt2Var).accept(Float.valueOf(a21Var.getTranslationY()));
                return;
        }
    }
}
