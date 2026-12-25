package defpackage;

import android.webkit.PermissionRequest;
public final class vx0 implements my2 {
    public final byte a;
    public final dy0 b;
    public final PermissionRequest c;
    public final String d;

    public vx0(dy0 dy0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = dy0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        dy0 dy0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (dy0Var.a != null) {
                    dy0Var.a = null;
                    if (bool.booleanValue()) {
                        vx0 vx0Var = new vx0(dy0Var, permissionRequest, str, (byte) 2);
                        boolean z = ly0.U0;
                        dy0Var.e.U.R(new String[]{"android.permission.RECORD_AUDIO"}, vx0Var);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 1:
                if (dy0Var.a != null) {
                    dy0Var.a = null;
                    if (bool.booleanValue()) {
                        vx0 vx0Var2 = new vx0(dy0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = ly0.U0;
                        dy0Var.e.U.R(new String[]{"android.permission.CAMERA"}, vx0Var2);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 2:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    dy0Var.e.U.a0 = true;
                    return;
                }
                permissionRequest.deny();
                return;
            default:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    dy0Var.e.U.a0 = true;
                    return;
                }
                permissionRequest.deny();
                return;
        }
    }
}
