package defpackage;
public final class wj6 implements Runnable {
    public final byte a;
    public final ck6 b;
    public final Integer c;

    public wj6(ck6 ck6Var, Integer num, byte b) {
        this.a = b;
        this.b = ck6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        ck6 ck6Var = this.b;
        switch (b) {
            case 0:
                if (!ck6Var.b.isEmpty()) {
                    bm.f3(new wj6(ck6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                ck6Var.getNotificationCenter().k(79, num);
                return;
        }
    }
}
