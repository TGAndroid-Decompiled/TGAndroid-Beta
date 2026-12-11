package defpackage;
public final class xi6 implements Runnable {
    public final byte a;
    public final dj6 b;
    public final Integer c;

    public xi6(dj6 dj6Var, Integer num, byte b) {
        this.a = b;
        this.b = dj6Var;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Integer num = this.c;
        dj6 dj6Var = this.b;
        switch (b) {
            case 0:
                if (!dj6Var.b.isEmpty()) {
                    am.f3(new xi6(dj6Var, num, (byte) 1));
                    return;
                }
                return;
            default:
                dj6Var.getNotificationCenter().k(79, num);
                return;
        }
    }
}
