package defpackage;
public final class x41 implements mz3 {
    public final byte a;
    public final a51 b;
    public final oy2 c;

    public x41(oy2 oy2Var, a51 a51Var, byte b) {
        this.a = b;
        this.c = oy2Var;
        this.b = a51Var;
    }

    @Override
    public final void a(g9b g9bVar, float f, float f2) {
        byte b = this.a;
        a51 a51Var = this.b;
        oy2 oy2Var = this.c;
        switch (b) {
            case 0:
                ((gy) oy2Var).accept(Float.valueOf(a51Var.getTranslationY()));
                return;
            default:
                ((o82) oy2Var).accept(Float.valueOf(a51Var.getTranslationY()));
                return;
        }
    }
}
