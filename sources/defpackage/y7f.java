package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class y7f {
    public static wrf j;
    public static final kgd k;
    public final String a;
    public final String b;
    public final e7f c;
    public final hoa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new kgd(objArr);
    }

    public y7f(Context context, hoa hoaVar, e7f e7fVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = ko2.a(context);
        this.d = hoaVar;
        this.c = e7fVar;
        n9f.p();
        this.g = str;
        xl6.I0();
        this.e = xl6.O0(new ek7(this, (byte) 5));
        xl6.I0();
        hoaVar.getClass();
        this.f = xl6.O0(new n7f(hoaVar, (byte) 0));
        kgd kgdVar = k;
        if (kgdVar.containsKey(str)) {
            i = du3.d(context, (String) kgdVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
