package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class waf {
    public static vuf j;
    public static final hjd k;
    public final String a;
    public final String b;
    public final baf c;
    public final uqa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new hjd(objArr);
    }

    public waf(Context context, uqa uqaVar, baf bafVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = cp2.a(context);
        this.d = uqaVar;
        this.c = bafVar;
        lcf.o();
        this.g = str;
        in6.u0();
        this.e = in6.G0(new pl7(this, (byte) 5));
        in6.u0();
        uqaVar.getClass();
        this.f = in6.G0(new laf(uqaVar, (byte) 0));
        hjd hjdVar = k;
        if (hjdVar.containsKey(str)) {
            i = dv3.d(context, (String) hjdVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
