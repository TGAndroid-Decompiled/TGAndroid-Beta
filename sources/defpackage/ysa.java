package defpackage;
public final class ysa implements Runnable {
    public final byte a;
    public final tta b;

    public ysa(tta ttaVar, byte b) {
        this.a = b;
        this.b = ttaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tta ttaVar = this.b;
        switch (b) {
            case 0:
                ttaVar.setVisibility(8);
                return;
            default:
                ttaVar.setVisibility(8);
                return;
        }
    }
}
