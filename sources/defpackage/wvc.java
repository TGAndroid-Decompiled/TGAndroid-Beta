package defpackage;
public final class wvc implements Runnable {
    public final byte a;
    public final ewc b;

    public wvc(ewc ewcVar, byte b) {
        this.a = b;
        this.b = ewcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ewc ewcVar = this.b;
        switch (b) {
            case 0:
                ewcVar.S1.O(true);
                return;
            default:
                ewcVar.S1.O(false);
                return;
        }
    }
}
