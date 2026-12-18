package defpackage;
public final class xs2 extends zs2 {
    public final byte f;
    public final bt2 h;

    public xs2(bt2 bt2Var, byte b) {
        super(bt2Var);
        this.f = b;
        this.h = bt2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        bt2 bt2Var = this.h;
        switch (b) {
            case 0:
                return bt2Var.g(i);
            case 1:
                return new at2(bt2Var, i);
            default:
                return bt2Var.l(i);
        }
    }
}
