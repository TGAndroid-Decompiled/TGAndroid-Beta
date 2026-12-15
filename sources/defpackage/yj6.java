package defpackage;
public final class yj6 implements Runnable {
    public final byte a;
    public final ek6 b;
    public final Integer c;

    public yj6(ek6 ek6Var, Integer num, byte b) {
        this.a = b;
        this.b = ek6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        ek6 ek6Var = this.b;
        switch (b) {
            case 0:
                if (!ek6Var.b.isEmpty()) {
                    bm.f3(new yj6(ek6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                ek6Var.getNotificationCenter().k(79, num);
                return;
        }
    }
}
