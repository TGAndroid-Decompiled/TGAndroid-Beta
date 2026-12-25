package defpackage;
public final class vzd extends au2 {
    public final byte f;
    public final cu2 h;

    public vzd(cu2 cu2Var, byte b) {
        super(cu2Var, (char) 0);
        this.f = b;
        this.h = cu2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        cu2 cu2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = cu2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new t0e(cu2Var, i);
            default:
                Object[] objArr2 = cu2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
