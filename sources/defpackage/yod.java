package defpackage;
public final class yod extends sr2 {
    public final byte f;
    public final ur2 h;

    public yod(ur2 ur2Var, byte b) {
        super(ur2Var, (byte) 0);
        this.f = b;
        this.h = ur2Var;
    }

    @Override
    public final Object b(int i) {
        byte b = this.f;
        ur2 ur2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = ur2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new pqd(ur2Var, i);
            default:
                Object[] objArr2 = ur2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
