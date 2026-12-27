package defpackage;
public final class xq0 implements qhe {
    public final byte a;
    public final fr0 b;

    public xq0(fr0 fr0Var, byte b) {
        this.a = b;
        this.b = fr0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        fr0 fr0Var = this.b;
        switch (b) {
            case 0:
                fr0Var.Y = (uj1) obj;
                return;
            default:
                an.h3(new y20(fr0Var, (opc) obj, (byte) 17));
                return;
        }
    }
}
