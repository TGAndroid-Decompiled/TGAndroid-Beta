package defpackage;
public final class xwa implements ed {
    public final byte a;
    public final xza b;

    public xwa(xza xzaVar, byte b) {
        this.a = b;
        this.b = xzaVar;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                xzaVar.S1();
                return;
            case 1:
                dwc.O0(xzaVar.a, xzaVar.H0, xzaVar.getContext());
                return;
            default:
                xzaVar.S1();
                return;
        }
    }
}
