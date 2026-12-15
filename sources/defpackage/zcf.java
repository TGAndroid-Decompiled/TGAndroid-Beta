package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class zcf {
    public static ywf j;
    public static final mld k;
    public final String a;
    public final String b;
    public final fcf c;
    public final ssa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new mld(objArr);
    }

    public zcf(Context context, ssa ssaVar, fcf fcfVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = tp2.a(context);
        this.d = ssaVar;
        this.c = fcfVar;
        oef.l();
        this.g = str;
        ui9.O();
        this.e = ui9.T(new fn7(this, (byte) 5));
        ui9.O();
        ssaVar.getClass();
        this.f = ui9.T(new ocf(ssaVar, (byte) 0));
        mld mldVar = k;
        if (mldVar.containsKey(str)) {
            i = tv3.d(context, (String) mldVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
