package defpackage;
public final class yta implements Runnable {
    public final byte a;
    public final jua b;

    public yta(jua juaVar, byte b) {
        this.a = b;
        this.b = juaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jua juaVar = this.b;
        switch (b) {
            case 0:
                juaVar.k0();
                return;
            case 1:
                g31.u(juaVar.getParentActivity(), qo6.M0(2131752077, null));
                return;
            default:
                juaVar.c.j3.O(true);
                return;
        }
    }
}
