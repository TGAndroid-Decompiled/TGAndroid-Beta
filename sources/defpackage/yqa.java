package defpackage;
public final class yqa implements Runnable {
    public final byte a;
    public final tra b;

    public yqa(tra traVar, byte b) {
        this.a = b;
        this.b = traVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tra traVar = this.b;
        switch (b) {
            case 0:
                traVar.setVisibility(8);
                return;
            default:
                traVar.setVisibility(8);
                return;
        }
    }
}
