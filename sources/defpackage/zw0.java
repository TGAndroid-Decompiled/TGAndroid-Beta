package defpackage;

import android.webkit.GeolocationPermissions;
public final class zw0 implements lx2 {
    public final byte a;
    public final fx0 b;
    public final GeolocationPermissions.Callback c;
    public final String d;

    public zw0(fx0 fx0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = fx0Var;
        this.c = callback;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        fx0 fx0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (fx0Var.a != null) {
                    fx0Var.a = null;
                    if (bool.booleanValue()) {
                        zw0 zw0Var = new zw0(fx0Var, callback, str, (byte) 1);
                        boolean z = nx0.U0;
                        fx0Var.e.U.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, zw0Var);
                        return;
                    }
                    callback.invoke(str, false, false);
                    return;
                }
                return;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    fx0Var.e.U.a0 = true;
                    return;
                }
                return;
        }
    }
}
