package defpackage;
public final class w46 implements ov2 {
    public final byte a;
    public final rk8 b;

    public w46(rk8 rk8Var, byte b) {
        this.a = b;
        this.b = rk8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        rk8 rk8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                rk8Var.g0(num);
                return;
            default:
                rk8Var.f0(num);
                return;
        }
    }
}
