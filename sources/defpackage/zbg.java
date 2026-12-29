package defpackage;
public final class zbg extends gr2 {
    public final byte f;
    public final ir2 h;

    public zbg(ir2 ir2Var, byte b) {
        super(ir2Var, (byte) 0);
        this.f = b;
        this.h = ir2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        ir2 ir2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = ir2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new ndg(ir2Var, i);
            default:
                Object[] objArr2 = ir2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
