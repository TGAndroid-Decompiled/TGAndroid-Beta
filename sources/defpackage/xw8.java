package defpackage;
public final class xw8 implements d94, hgc {
    public final wja a;

    public xw8(wja wjaVar) {
        this.a = wjaVar;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        this.a.l();
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        wja wjaVar = this.a;
        wjaVar.i();
        if (num.intValue() == -1) {
            wjaVar.h(new yw8(wjaVar, (byte) 1), null);
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void X(float f, int i) {
    }
}
