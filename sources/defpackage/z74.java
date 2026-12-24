package defpackage;
public final class z74 implements Runnable {
    public final byte a;
    public final float b;
    public final int c;
    public final Object d;

    public z74(Object obj, float f, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                p94 p94Var = ((a84) obj).J;
                try {
                    fi6 fi6Var = new fi6(p94Var.T.getContext(), 0, f);
                    fi6Var.a = i;
                    p94Var.U.v0(fi6Var);
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            default:
                xja xjaVar = (xja) obj;
                try {
                    fi6 fi6Var2 = new fi6(xjaVar.l0.getContext(), 0, f);
                    fi6Var2.a = i;
                    xjaVar.v0.v0(fi6Var2);
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
        }
    }
}
