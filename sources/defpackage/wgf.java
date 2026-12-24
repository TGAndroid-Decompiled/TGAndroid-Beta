package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class wgf {
    public static u0g j;
    public static final hpd k;
    public final String a;
    public final String b;
    public final cgf c;
    public final pua d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new hpd(objArr);
    }

    public wgf(Context context, pua puaVar, cgf cgfVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = rp2.a(context);
        this.d = puaVar;
        this.c = cgfVar;
        lif.m();
        this.g = str;
        cq6.Q();
        this.e = cq6.V(new no7(this, (byte) 5));
        cq6.Q();
        puaVar.getClass();
        this.f = cq6.V(new lgf(puaVar, (byte) 0));
        hpd hpdVar = k;
        if (hpdVar.containsKey(str)) {
            i = xv3.d(context, (String) hpdVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
