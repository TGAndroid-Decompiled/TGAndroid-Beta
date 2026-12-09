package defpackage;
public final class wfc implements vd {
    public final byte a;
    public final fgc b;

    public wfc(fgc fgcVar, byte b) {
        this.a = b;
        this.b = fgcVar;
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        fgc fgcVar = this.b;
        switch (b) {
            case 0:
                fgcVar.finishFragment();
                return;
            case 1:
                fgcVar.G0();
                fgcVar.finishFragment();
                return;
            case 2:
                fgcVar.S = "";
                fgcVar.J0(false);
                return;
            case 3:
                fgcVar.o0();
                return;
            default:
                fgcVar.u0();
                return;
        }
    }
}
