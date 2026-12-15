package defpackage;
public final class yfb implements Runnable {
    public final byte a;
    public final agb b;

    public yfb(agb agbVar, byte b) {
        this.a = b;
        this.b = agbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        agb agbVar = this.b;
        switch (b) {
            case 0:
                agbVar.e();
                return;
            default:
                agbVar.b();
                return;
        }
    }
}
