package defpackage;
public final class wz5 implements uu2 {
    public final byte a;
    public final re8 b;

    public wz5(re8 re8Var, byte b) {
        this.a = b;
        this.b = re8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        re8 re8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                re8Var.m0(num);
                return;
            default:
                re8Var.l0(num);
                return;
        }
    }
}
