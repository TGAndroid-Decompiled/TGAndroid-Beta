package defpackage;

import android.webkit.PermissionRequest;
public final class wx0 implements oy2 {
    public final byte a;
    public final ey0 b;
    public final PermissionRequest c;
    public final String d;

    public wx0(ey0 ey0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = ey0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        ey0 ey0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (ey0Var.a != null) {
                    ey0Var.a = null;
                    if (bool.booleanValue()) {
                        wx0 wx0Var = new wx0(ey0Var, permissionRequest, str, (byte) 2);
                        boolean z = my0.U0;
                        ey0Var.e.U.R(new String[]{"android.permission.RECORD_AUDIO"}, wx0Var);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 1:
                if (ey0Var.a != null) {
                    ey0Var.a = null;
                    if (bool.booleanValue()) {
                        wx0 wx0Var2 = new wx0(ey0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = my0.U0;
                        ey0Var.e.U.R(new String[]{"android.permission.CAMERA"}, wx0Var2);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 2:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    ey0Var.e.U.a0 = true;
                    return;
                }
                permissionRequest.deny();
                return;
            default:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    ey0Var.e.U.a0 = true;
                    return;
                }
                permissionRequest.deny();
                return;
        }
    }
}
