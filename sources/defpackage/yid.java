package defpackage;
public final class yid extends er2 {
    public final byte f;
    public final gr2 h;

    public yid(gr2 gr2Var, byte b) {
        super(gr2Var, (byte) 0);
        this.f = b;
        this.h = gr2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        gr2 gr2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = gr2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new pkd(gr2Var, i);
            default:
                Object[] objArr2 = gr2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
