package defpackage;
public final class w13 implements Runnable {
    public final byte a;
    public final a23 b;
    public final f13 c;

    public w13(a23 a23Var, f13 f13Var, byte b) {
        this.a = b;
        this.b = a23Var;
        this.c = f13Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        a23 a23Var = this.b;
        switch (b) {
            case 0:
                q23 q23Var = a23Var.f;
                if (q23Var != null) {
                    q23Var.B(obj);
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
            default:
                q23 q23Var2 = a23Var.f;
                if (q23Var2 != null) {
                    if (obj == null) {
                        obj = new e13("No provider data returned", (byte) 2);
                    }
                    q23Var2.B(obj);
                    return;
                }
                us5.e("callback");
                throw null;
        }
    }
}
