package defpackage;
public final class x1b implements re {
    public final byte a;
    public final v4b b;

    public x1b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.X1();
                return;
            case 1:
                wrf.Y0(v4bVar.a, v4bVar.K0, v4bVar.getContext());
                return;
            default:
                v4bVar.X1();
                return;
        }
    }
}
