package defpackage;
public final class w21 implements zt3 {
    public final byte a;
    public final z21 b;
    public final uu2 c;

    public w21(uu2 uu2Var, z21 z21Var, byte b) {
        this.a = b;
        this.c = uu2Var;
        this.b = z21Var;
    }

    @Override
    public final void a(qsa qsaVar, float f, float f2) {
        byte b = this.a;
        z21 z21Var = this.b;
        uu2 uu2Var = this.c;
        switch (b) {
            case 0:
                ((gx) uu2Var).accept(Float.valueOf(z21Var.getTranslationY()));
                return;
            default:
                ((z52) uu2Var).accept(Float.valueOf(z21Var.getTranslationY()));
                return;
        }
    }
}
