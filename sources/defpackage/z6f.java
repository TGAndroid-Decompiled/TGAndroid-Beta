package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class z6f {
    public static xqf j;
    public static final kfd k;
    public final String a;
    public final String b;
    public final f6f c;
    public final ena d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new kfd(objArr);
    }

    public z6f(Context context, ena enaVar, f6f f6fVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = sn2.a(context);
        this.d = enaVar;
        this.c = f6fVar;
        o8f.p();
        this.g = str;
        al6.u();
        this.e = al6.F(new ej7(this, (byte) 5));
        al6.u();
        enaVar.getClass();
        this.f = al6.F(new o6f(enaVar, (byte) 0));
        kfd kfdVar = k;
        if (kfdVar.containsKey(str)) {
            i = jt3.d(context, (String) kfdVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
