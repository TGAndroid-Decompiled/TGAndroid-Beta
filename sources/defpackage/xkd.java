package defpackage;
public final class xkd implements ye0 {
    public final t65 a;

    public xkd(t65 t65Var) {
        this.a = t65Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        yj9 yj9Var = this.a.y;
        yj9Var.sendMessage(yj9Var.obtainMessage(1, valueOf));
    }
}
