package defpackage;
public final class xv8 implements v94, lfc {
    public final xia a;

    public xv8(xia xiaVar) {
        this.a = xiaVar;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        this.a.l();
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        xia xiaVar = this.a;
        xiaVar.i();
        if (num.intValue() == -1) {
            xiaVar.h(new yv8(xiaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void X(float f, int i) {
    }
}
