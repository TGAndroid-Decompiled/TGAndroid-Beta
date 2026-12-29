package defpackage;
public final class x7g implements nf0 {
    public final a85 a;

    public x7g(a85 a85Var) {
        this.a = a85Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        yi9 yi9Var = this.a.y;
        yi9Var.sendMessage(yi9Var.obtainMessage(1, valueOf));
    }
}
