package defpackage;
public final class zv7 implements c66, d66 {
    public final bw0 a;

    public zv7(bw0 bw0Var) {
        this.a = bw0Var;
    }

    @Override
    public final void a(String str) {
        nm.h3(new lv7(this.a, str, (byte) 2));
    }

    @Override
    public final void l(Exception exc) {
        nm.h3(new kv7(this.a, (byte) 3));
    }
}
