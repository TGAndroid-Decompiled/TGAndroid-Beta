package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class xof {
    public static v8g j;
    public static final qxd k;
    public final String a;
    public final String b;
    public final dof c;
    public final f1b d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new qxd(objArr);
    }

    public xof(Context context, f1b f1bVar, dof dofVar, String str) {
        int i;
        this.a = context.getPackageName();
        this.b = yr2.a(context);
        this.d = f1bVar;
        this.c = dofVar;
        mqf.A4();
        this.g = str;
        bw6.b0();
        this.e = bw6.g0(new au7(this, (byte) 5));
        bw6.b0();
        f1bVar.getClass();
        this.f = bw6.g0(new mof(f1bVar, (byte) 0));
        qxd qxdVar = k;
        if (qxdVar.containsKey(str)) {
            i = pz3.d(context, (String) qxdVar.get(str), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
