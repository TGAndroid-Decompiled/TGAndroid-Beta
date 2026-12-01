package defpackage;
public final class wwa implements ed {
    public final byte a;
    public final wza b;

    public wwa(wza wzaVar, byte b) {
        this.a = b;
        this.b = wzaVar;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                wzaVar.S1();
                return;
            case 1:
                cwc.N0(wzaVar.a, wzaVar.H0, wzaVar.getContext());
                return;
            default:
                wzaVar.S1();
                return;
        }
    }
}
