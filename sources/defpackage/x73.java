package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
public final class x73 {
    public Context a;

    public final y73 a() {
        Context context = this.a;
        if (context != null) {
            ?? obj = new Object();
            obj.a = xr3.a(nmd.a);
            ad3 ad3Var = new ad3(context, (byte) 16);
            obj.b = ad3Var;
            obj.c = xr3.a(new et4(ad3Var, new d43(ad3Var, (byte) 0), (byte) 10));
            ad3 ad3Var2 = obj.b;
            obj.d = new sg9(ad3Var2, (byte) 5);
            u39 a = xr3.a(new et4(obj.d, xr3.a(new d43(ad3Var2, (byte) 1)), (byte) 26));
            obj.e = a;
            lff lffVar = new lff((byte) 25);
            ad3 ad3Var3 = obj.b;
            ou9 ou9Var = new ou9(ad3Var3, a, lffVar, (byte) 3);
            u39 u39Var = obj.a;
            u39 u39Var2 = obj.c;
            obj.f = xr3.a(new ou9(new vn2(u39Var, u39Var2, ou9Var, a, a, (byte) 4), new j5c(ad3Var3, u39Var2, a, ou9Var, u39Var, a, a), new z6d(u39Var, a, ou9Var, a, (byte) 19), (byte) 10));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }

    public final PackageInfo b(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }
}
