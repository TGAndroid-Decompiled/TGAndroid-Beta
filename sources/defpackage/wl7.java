package defpackage;
public final class wl7 implements Runnable {
    public final byte a;
    public final cn7 b;
    public final yxb c;

    public wl7(cn7 cn7Var, yxb yxbVar, byte b) {
        this.a = b;
        this.b = cn7Var;
        this.c = yxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yxb yxbVar = this.c;
        cn7 cn7Var = this.b;
        switch (b) {
            case 0:
                ex7 notificationCenter = cn7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, yxbVar, 0, bool, bool);
                return;
            default:
                ex7 notificationCenter2 = cn7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, yxbVar, 0, bool2, bool2);
                return;
        }
    }
}
