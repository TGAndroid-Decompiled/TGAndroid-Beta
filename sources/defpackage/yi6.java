package defpackage;
public final class yi6 implements Runnable {
    public final byte a;
    public final ej6 b;
    public final Integer c;

    public yi6(ej6 ej6Var, Integer num, byte b) {
        this.a = b;
        this.b = ej6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                if (!ej6Var.b.isEmpty()) {
                    bm.f3(new yi6(ej6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                ej6Var.getNotificationCenter().k(79, num);
                return;
        }
    }
}
