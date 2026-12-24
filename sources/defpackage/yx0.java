package defpackage;

import android.webkit.GeolocationPermissions;
public final class yx0 implements oy2 {
    public final byte a;
    public final ey0 b;
    public final GeolocationPermissions.Callback c;
    public final String d;

    public yx0(ey0 ey0Var, GeolocationPermissions.Callback callback, String str, byte b) {
        this.a = b;
        this.b = ey0Var;
        this.c = callback;
        this.d = str;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        String str = this.d;
        GeolocationPermissions.Callback callback = this.c;
        ey0 ey0Var = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (ey0Var.a != null) {
                    ey0Var.a = null;
                    if (bool.booleanValue()) {
                        yx0 yx0Var = new yx0(ey0Var, callback, str, (byte) 1);
                        boolean z = my0.U0;
                        ey0Var.e.U.R(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, yx0Var);
                        return;
                    }
                    callback.invoke(str, false, false);
                    return;
                }
                return;
            default:
                callback.invoke(str, bool.booleanValue(), false);
                if (bool.booleanValue()) {
                    ey0Var.e.U.a0 = true;
                    return;
                }
                return;
        }
    }
}
