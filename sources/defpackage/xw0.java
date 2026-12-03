package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xw0 implements qic {
    public final byte a;
    public final vx0 b;

    public xw0(vx0 vx0Var, byte b) {
        this.a = b;
        this.b = vx0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        vx0 vx0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                nx0 nx0Var = vx0Var.E;
                if (nx0Var != null) {
                    if (bool.booleanValue()) {
                        nx0Var.Q = System.currentTimeMillis();
                        nx0Var.v("main_button_pressed", null);
                        return;
                    }
                    nx0Var.Q = System.currentTimeMillis();
                    nx0Var.v("secondary_button_pressed", null);
                    return;
                }
                return;
            default:
                pl.e3(new x30(vx0Var, (TLRPC.UserFull) obj, (byte) 20));
                return;
        }
    }
}
