package defpackage;
public final class wed implements se0 {
    public final m45 a;

    public wed(m45 m45Var) {
        this.a = m45Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        ag9 ag9Var = this.a.y;
        ag9Var.sendMessage(ag9Var.obtainMessage(1, valueOf));
    }
}
