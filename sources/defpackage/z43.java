package defpackage;
public final class z43 implements Runnable {
    public final byte a;
    public final b53 b;

    public z43(b53 b53Var, byte b) {
        this.a = b;
        this.b = b53Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b53 b53Var = this.b;
        switch (b) {
            case 0:
                n43 n43Var = b53Var.f;
                if (n43Var != null) {
                    n43Var.D(new a33("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
            default:
                n43 n43Var2 = b53Var.f;
                if (n43Var2 != null) {
                    n43Var2.D(new y33(new i1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
        }
    }
}
