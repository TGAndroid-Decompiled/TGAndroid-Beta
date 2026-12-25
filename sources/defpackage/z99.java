package defpackage;
public final class z99 implements fg4, wwc {
    public final dya a;

    public z99(dya dyaVar) {
        this.a = dyaVar;
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        dya dyaVar = this.a;
        dyaVar.j();
        if (num.intValue() == -1) {
            dyaVar.i(new y99(dyaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        this.a.o();
    }

    @Override
    public final void u0(float f, int i) {
    }
}
