package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class zl0 implements uz6 {
    public Context a;

    public zl0(Context context) {
        this.a = context.getApplicationContext();
    }

    public final xa3 a() {
        Context context = this.a;
        if (context != null) {
            ?? obj = new Object();
            obj.a = lw3.a(s0e.a);
            v9 v9Var = new v9(context);
            obj.b = v9Var;
            obj.c = lw3.a(new yi4(v9Var, new a73(v9Var, (byte) 0), (byte) 14));
            v9 v9Var2 = obj.b;
            obj.d = new ap8(v9Var2, (byte) 15);
            nd9 a = lw3.a(new yi4(obj.d, lw3.a(new a73(v9Var2, (byte) 1)), (byte) 26));
            obj.e = a;
            mqf mqfVar = new mqf((byte) 26);
            v9 v9Var3 = obj.b;
            xg8 xg8Var = new xg8(v9Var3, a, mqfVar, false, (byte) 9);
            nd9 nd9Var = obj.a;
            nd9 nd9Var2 = obj.c;
            obj.f = lw3.a(new xg8(new pq2(nd9Var, nd9Var2, xg8Var, a, a, (byte) 4), new ov2(v9Var3, nd9Var2, a, xg8Var, nd9Var, a, a), new qqa(nd9Var, a, xg8Var, a, (byte) 21), false, (byte) 17));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }

    @Override
    public final vz6 b(fr frVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = lt7.h(((gx4) frVar.c).t);
            b2e.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(swc.M(h)));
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
