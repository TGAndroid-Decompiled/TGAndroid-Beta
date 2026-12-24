package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class zl0 implements j07 {
    public Context a;

    public zl0(Context context) {
        this.a = context.getApplicationContext();
    }

    public final za3 a() {
        Context context = this.a;
        if (context != null) {
            ?? obj = new Object();
            obj.a = nw3.a(t1e.a);
            v9 v9Var = new v9(context);
            obj.b = v9Var;
            obj.c = nw3.a(new aj4(v9Var, new c73(v9Var, (byte) 0), (byte) 14));
            v9 v9Var2 = obj.b;
            obj.d = new zp8(v9Var2, (byte) 15);
            me9 a = nw3.a(new aj4(obj.d, nw3.a(new c73(v9Var2, (byte) 1)), (byte) 26));
            obj.e = a;
            vrf vrfVar = new vrf((byte) 26);
            v9 v9Var3 = obj.b;
            xh8 xh8Var = new xh8(v9Var3, a, vrfVar, false, (byte) 9);
            me9 me9Var = obj.a;
            me9 me9Var2 = obj.c;
            obj.f = nw3.a(new xh8(new rq2(me9Var, me9Var2, xh8Var, a, a, (byte) 4), new qv2(v9Var3, me9Var2, a, xh8Var, me9Var, a, a), new qra(me9Var, a, xh8Var, a, (byte) 21), false, (byte) 17));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }

    @Override
    public final k07 b(fr frVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = zt7.h(((ix4) frVar.c).t);
            j3e.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(ayc.M(h)));
            tz tzVar = new tz(new sz(h, (byte) 0), new sz(h, (byte) 1));
            tzVar.b = true;
            return tzVar.b(frVar);
        }
        return new Object().b(frVar);
    }

    public final PackageInfo c(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public zl0(Context context, boolean z) {
        this.a = context;
    }
}
