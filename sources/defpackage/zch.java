package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class zch {
    public static drh j;
    public static final tth k;
    public final String a;
    public final String b;
    public final qch c;
    public final x1b d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new tth(objArr);
    }

    public zch(Context context, x1b x1bVar, qch qchVar) {
        int i;
        this.a = context.getPackageName();
        this.b = sr2.a(context);
        this.d = x1bVar;
        this.c = qchVar;
        ceh.I1();
        this.g = "vision-common";
        xv6.G();
        this.e = xv6.K(new ku7(this, (byte) 6));
        xv6.G();
        x1bVar.getClass();
        this.f = xv6.K(new b9h(x1bVar, (byte) 1));
        tth tthVar = k;
        if (tthVar.containsKey("vision-common")) {
            i = lz3.d(context, (String) tthVar.get("vision-common"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }
}
