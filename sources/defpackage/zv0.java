package defpackage;

import android.webkit.PermissionRequest;
public final class zv0 implements lv2 {
    public final byte a;
    public final hw0 b;
    public final PermissionRequest c;
    public final String d;

    public zv0(hw0 hw0Var, PermissionRequest permissionRequest, String str, byte b) {
        this.a = b;
        this.b = hw0Var;
        this.c = permissionRequest;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        PermissionRequest permissionRequest = this.c;
        hw0 hw0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (hw0Var.a != null) {
                    hw0Var.a = null;
                    if (bool.booleanValue()) {
                        zv0 zv0Var = new zv0(hw0Var, permissionRequest, str, (byte) 2);
                        boolean z = ow0.R0;
                        hw0Var.e.R.R(new String[]{"android.permission.RECORD_AUDIO"}, zv0Var);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 1:
                if (hw0Var.a != null) {
                    hw0Var.a = null;
                    if (bool.booleanValue()) {
                        zv0 zv0Var2 = new zv0(hw0Var, permissionRequest, str, (byte) 3);
                        boolean z2 = ow0.R0;
                        hw0Var.e.R.R(new String[]{"android.permission.CAMERA"}, zv0Var2);
                        return;
                    }
                    permissionRequest.deny();
                    return;
                }
                return;
            case 2:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    hw0Var.e.R.U = true;
                    return;
                }
                permissionRequest.deny();
                return;
            default:
                if (bool.booleanValue()) {
                    permissionRequest.grant(new String[]{str});
                    hw0Var.e.R.U = true;
                    return;
                }
                permissionRequest.deny();
                return;
        }
    }
}
