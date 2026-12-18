package defpackage;
public final class x31 implements ey3 {
    public final byte a;
    public final a41 b;
    public final lx2 c;

    public x31(lx2 lx2Var, a41 a41Var, byte b) {
        this.a = b;
        this.c = lx2Var;
        this.b = a41Var;
    }

    @Override
    public final void a(j7b j7bVar, float f, float f2) {
        byte b = this.a;
        a41 a41Var = this.b;
        lx2 lx2Var = this.c;
        switch (b) {
            case 0:
                ((fx) lx2Var).accept(Float.valueOf(a41Var.getTranslationY()));
                return;
            default:
                ((r72) lx2Var).accept(Float.valueOf(a41Var.getTranslationY()));
                return;
        }
    }
}
