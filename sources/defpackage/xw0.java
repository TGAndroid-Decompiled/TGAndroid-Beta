package defpackage;

import android.webkit.PermissionRequest;
public final class xw0 implements lx2 {
    public final byte a;
    public final fx0 b;
    public final PermissionRequest c;
    public final String d;

    public xw0(fx0 fx0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = fx0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        fx0 fx0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (fx0Var.a != null) {
                    fx0Var.a = null;
                    if (bool.booleanValue()) {
                        xw0 xw0Var = new xw0(fx0Var, permissionRequest, str, (byte) 2);
                        boolean z = nx0.U0;
                        fx0Var.e.U.R(new String[]{"android.permission.RECORD_AUDIO"}, xw0Var);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 1:
                if (fx0Var.a != null) {
                    fx0Var.a = null;
                    if (bool.booleanValue()) {
                        xw0 xw0Var2 = new xw0(fx0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = nx0.U0;
                        fx0Var.e.U.R(new String[]{"android.permission.CAMERA"}, xw0Var2);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 2:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    fx0Var.e.U.a0 = true;
                    return;
                }
                permissionRequest.deny();
                return;
            default:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    fx0Var.e.U.a0 = true;
                    return;
                }
                permissionRequest.deny();
                return;
        }
    }
}
