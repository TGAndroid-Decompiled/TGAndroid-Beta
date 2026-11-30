package defpackage;
public final class x9c implements ed {
    public final byte a;
    public final gac b;

    public x9c(gac gacVar, byte b) {
        this.a = b;
        this.b = gacVar;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        gac gacVar = this.b;
        switch (b) {
            case 0:
                gacVar.finishFragment();
                return;
            case 1:
                gacVar.F0();
                gacVar.finishFragment();
                return;
            case 2:
                gacVar.S = "";
                gacVar.I0(false);
                return;
            case 3:
                gacVar.m0();
                return;
            default:
                gacVar.s0();
                return;
        }
    }
}
