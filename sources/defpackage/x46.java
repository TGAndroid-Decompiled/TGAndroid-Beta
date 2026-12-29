package defpackage;
public final class x46 implements pv2 {
    public final byte a;
    public final jm8 b;

    public x46(jm8 jm8Var, byte b) {
        this.a = b;
        this.b = jm8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        jm8 jm8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                jm8Var.g0(num);
                return;
            default:
                jm8Var.f0(num);
                return;
        }
    }
}
