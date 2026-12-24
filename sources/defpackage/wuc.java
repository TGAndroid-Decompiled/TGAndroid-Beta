package defpackage;
public final class wuc extends zq {
    public final byte c;
    public final yuc d;
    public final df4 e;

    public wuc(yuc yucVar, df4 df4Var, byte b) {
        this.c = b;
        this.d = yucVar;
        this.e = df4Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        yuc yucVar = this.d;
        df4 df4Var = this.e;
        switch (b) {
            case 0:
                vuc vucVar = (vuc) df4Var;
                suc sucVar = yucVar.j3;
                if (sucVar == null) {
                    return vucVar.J;
                }
                htc G = sucVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return vucVar.J;
            default:
                vuc vucVar2 = (vuc) df4Var;
                suc sucVar2 = yucVar.j3;
                if (sucVar2 == null) {
                    return vucVar2.J;
                }
                htc G2 = sucVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return vucVar2.J;
        }
    }
}
