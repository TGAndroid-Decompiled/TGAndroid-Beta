package defpackage;

import android.webkit.GeolocationPermissions;
public final class xx0 implements my2 {
    public final byte a;
    public final dy0 b;
    public final GeolocationPermissions.Callback c;
    public final String d;

    public xx0(dy0 dy0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = dy0Var;
        this.c = callback;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        dy0 dy0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (dy0Var.a != null) {
                    dy0Var.a = null;
                    if (bool.booleanValue()) {
                        xx0 xx0Var = new xx0(dy0Var, callback, str, (byte) 1);
                        boolean z = ly0.U0;
                        dy0Var.e.U.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, xx0Var);
                        return;
                    }
                    callback.invoke(str, false, false);
                    return;
                }
                return;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    dy0Var.e.U.a0 = true;
                    return;
                }
                return;
        }
    }
}
