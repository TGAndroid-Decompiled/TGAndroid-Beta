package defpackage;
public final class ywa implements Runnable {
    public final byte a;
    public final axa b;

    public ywa(axa axaVar, byte b) {
        this.a = b;
        this.b = axaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        axa axaVar = this.b;
        switch (b) {
            case 0:
                axaVar.W0 = false;
                if (!axaVar.Z0 && axaVar.X0) {
                    axaVar.y(true);
                    return;
                }
                return;
            case 1:
                axaVar.W0 = false;
                return;
            case 2:
                axaVar.Z0 = false;
                if (!axaVar.W0 && axaVar.X0) {
                    axaVar.y(true);
                    return;
                }
                return;
            default:
                axaVar.Z0 = false;
                return;
        }
    }
}
