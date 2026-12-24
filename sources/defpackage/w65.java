package defpackage;
public final class w65 implements mz3 {
    public final byte a;
    public final z65 b;

    public w65(z65 z65Var, byte b) {
        this.a = b;
        this.b = z65Var;
    }

    @Override
    public final void a(g9b g9bVar, float f, float f2) {
        byte b = this.a;
        z65 z65Var = this.b;
        switch (b) {
            case 0:
                z65Var.b(f / 1000.0f);
                return;
            default:
                z65Var.b(Math.max(0.0f, f / 1000.0f));
                return;
        }
    }
}
