package defpackage;
public final class ya6 implements my2 {
    public final byte a;
    public final fs8 b;

    public ya6(fs8 fs8Var, byte b) {
        this.a = b;
        this.b = fs8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        fs8 fs8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                fs8Var.h0(num);
                return;
            default:
                fs8Var.g0(num);
                return;
        }
    }
}
