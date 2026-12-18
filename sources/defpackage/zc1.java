package defpackage;
public final class zc1 implements n05 {
    public final byte a;
    public final Object b;

    public zc1(lw7 lw7Var, kw7 kw7Var) {
        this.a = (byte) 1;
        this.b = lw7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                i13 i13Var = (i13) obj3;
                ((z1) obj4).invoke((Throwable) obj);
                return fscVar;
            case 1:
                lw7 lw7Var = (lw7) obj4;
                Throwable th = (Throwable) obj;
                fsc fscVar2 = (fsc) obj2;
                i13 i13Var2 = (i13) obj3;
                lw7.h.set(lw7Var, null);
                lw7Var.f(null);
                return fscVar;
            default:
                Throwable th2 = (Throwable) obj;
                fsc fscVar3 = (fsc) obj2;
                i13 i13Var3 = (i13) obj3;
                ((gla) obj4).b();
                return fscVar;
        }
    }

    public zc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
