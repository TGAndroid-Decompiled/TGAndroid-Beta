package defpackage;
public final class yv7 implements gb1 {
    public final as4 a;
    public final zv7 b;

    public yv7(zv7 zv7Var, as4 as4Var) {
        this.b = zv7Var;
        this.a = as4Var;
    }

    @Override
    public final void cancel() {
        zv7 zv7Var = this.b;
        js jsVar = zv7Var.b;
        as4 as4Var = this.a;
        jsVar.remove(as4Var);
        if (uu5.a(zv7Var.c, as4Var)) {
            as4Var.a();
            zv7Var.c = null;
        }
        as4Var.b.remove(this);
        qt4 qt4Var = as4Var.c;
        if (qt4Var != null) {
            qt4Var.invoke();
        }
        as4Var.c = null;
    }
}
