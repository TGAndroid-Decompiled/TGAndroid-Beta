package defpackage;
public final class ya9 implements hg4, eyc {
    public final dza a;

    public ya9(dza dzaVar) {
        this.a = dzaVar;
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        dza dzaVar = this.a;
        dzaVar.j();
        if (num.intValue() == -1) {
            dzaVar.i(new xa9(dzaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        this.a.o();
    }

    @Override
    public final void v0(float f, int i) {
    }
}
