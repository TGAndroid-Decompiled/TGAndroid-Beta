package defpackage;
public final class wb1 implements xu4 {
    public final byte a;
    public final Object b;

    public wb1(on7 on7Var, nn7 nn7Var) {
        this.a = (byte) 1;
        this.b = on7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ux2 ux2Var = (ux2) obj3;
                ((z1) obj4).invoke((Throwable) obj);
                return fgfVar;
            case 1:
                on7 on7Var = (on7) obj4;
                Throwable th = (Throwable) obj;
                fgf fgfVar2 = (fgf) obj2;
                ux2 ux2Var2 = (ux2) obj3;
                on7.h.set(on7Var, null);
                on7Var.f(null);
                return fgfVar;
            default:
                Throwable th2 = (Throwable) obj;
                fgf fgfVar3 = (fgf) obj2;
                ux2 ux2Var3 = (ux2) obj3;
                ((f8a) obj4).b();
                return fgfVar;
        }
    }

    public wb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
