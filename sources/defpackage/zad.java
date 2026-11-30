package defpackage;
public final class zad implements pd0 {
    public final e25 a;

    public zad(e25 e25Var) {
        this.a = e25Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        qc9 qc9Var = this.a.y;
        qc9Var.sendMessage(qc9Var.obtainMessage(1, valueOf));
    }
}
