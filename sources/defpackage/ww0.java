package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ww0 implements pic {
    public final byte a;
    public final ux0 b;

    public ww0(ux0 ux0Var, byte b) {
        this.a = b;
        this.b = ux0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ux0 ux0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                mx0 mx0Var = ux0Var.E;
                if (mx0Var != null) {
                    if (bool.booleanValue()) {
                        mx0Var.Q = System.currentTimeMillis();
                        mx0Var.v("main_button_pressed", null);
                        return;
                    }
                    mx0Var.Q = System.currentTimeMillis();
                    mx0Var.v("secondary_button_pressed", null);
                    return;
                }
                return;
            default:
                ol.d3(new w30(ux0Var, (TLRPC.UserFull) obj, (byte) 20));
                return;
        }
    }
}
