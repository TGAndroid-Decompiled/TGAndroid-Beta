package defpackage;
public final class w16 implements lv2 {
    public final byte a;
    public final kh8 b;

    public w16(kh8 kh8Var, byte b) {
        this.a = b;
        this.b = kh8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        kh8 kh8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                kh8Var.o0(num);
                return;
            default:
                kh8Var.n0(num);
                return;
        }
    }
}
