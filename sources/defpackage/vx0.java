package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vx0 implements yvc {
    public final byte a;
    public final ty0 b;

    public vx0(ty0 ty0Var, byte b) {
        this.a = b;
        this.b = ty0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ty0 ty0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                ly0 ly0Var = ty0Var.H;
                if (ly0Var != null) {
                    if (bool.booleanValue()) {
                        ly0Var.T = System.currentTimeMillis();
                        ly0Var.v("main_button_pressed", null);
                        return;
                    }
                    ly0Var.T = System.currentTimeMillis();
                    ly0Var.v("secondary_button_pressed", null);
                    return;
                }
                return;
            default:
                cm.f3(new n40(ty0Var, (TLRPC.UserFull) obj, (byte) 22));
                return;
        }
    }
}
