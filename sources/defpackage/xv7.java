package defpackage;
public final class xv7 implements h66, gb1 {
    public final c66 a;
    public final as4 b;
    public yv7 c;
    public final zv7 d;

    public xv7(zv7 zv7Var, c66 c66Var, as4 as4Var) {
        as4Var.getClass();
        this.d = zv7Var;
        this.a = c66Var;
        this.b = as4Var;
        c66Var.a(this);
    }

    @Override
    public final void b(k66 k66Var, a66 a66Var) {
        if (a66Var == a66.ON_START) {
            zv7 zv7Var = this.d;
            js jsVar = zv7Var.b;
            as4 as4Var = this.b;
            jsVar.addLast(as4Var);
            yv7 yv7Var = new yv7(zv7Var, as4Var);
            as4Var.b.add(yv7Var);
            zv7Var.c();
            as4Var.c = new m13(0, zv7Var, zv7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = yv7Var;
        } else if (a66Var == a66.ON_STOP) {
            yv7 yv7Var2 = this.c;
            if (yv7Var2 != null) {
                yv7Var2.cancel();
            }
        } else if (a66Var == a66.ON_DESTROY) {
            cancel();
        }
    }

    @Override
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        yv7 yv7Var = this.c;
        if (yv7Var != null) {
            yv7Var.cancel();
        }
        this.c = null;
    }
}
