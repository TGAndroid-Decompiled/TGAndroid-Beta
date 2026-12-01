package defpackage;
public final class zbd implements zd0 {
    public final c35 a;

    public zbd(c35 c35Var) {
        this.a = c35Var;
    }

    @Override
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        rd9 rd9Var = this.a.y;
        rd9Var.sendMessage(rd9Var.obtainMessage(1, valueOf));
    }
}
