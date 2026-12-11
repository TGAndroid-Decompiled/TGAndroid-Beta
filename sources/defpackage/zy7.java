package defpackage;
public final class zy7 implements w86, dc1 {
    public final r86 a;
    public final kt4 b;
    public az7 c;
    public final bz7 d;

    public zy7(bz7 bz7Var, r86 r86Var, kt4 kt4Var) {
        kt4Var.getClass();
        this.d = bz7Var;
        this.a = r86Var;
        this.b = kt4Var;
        r86Var.a(this);
    }

    @Override
    public final void b(z86 z86Var, p86 p86Var) {
        if (p86Var == p86.ON_START) {
            bz7 bz7Var = this.d;
            jt jtVar = bz7Var.b;
            kt4 kt4Var = this.b;
            jtVar.addLast(kt4Var);
            az7 az7Var = new az7(bz7Var, kt4Var);
            kt4Var.b.add(az7Var);
            bz7Var.c();
            kt4Var.c = new n23(0, bz7Var, bz7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = az7Var;
        } else if (p86Var == p86.ON_STOP) {
            az7 az7Var2 = this.c;
            if (az7Var2 != null) {
                az7Var2.cancel();
            }
        } else if (p86Var == p86.ON_DESTROY) {
            cancel();
        }
    }

    @Override
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        az7 az7Var = this.c;
        if (az7Var != null) {
            az7Var.cancel();
        }
        this.c = null;
    }
}
