package defpackage;
public final class vw0 implements ubf {
    public final byte a;
    public final ox3 b;

    public vw0(ox3 ox3Var, byte b) {
        this.a = b;
        this.b = ox3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ox3 ox3Var = this.b;
        switch (b) {
            case 0:
                nm.x1(ox3Var);
                nm.i3((Runnable) obj, 80L);
                return;
            default:
                ox3Var.I(((Integer) obj).intValue());
                return;
        }
    }
}
