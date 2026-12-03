package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class zpf {
    public static epd k;
    public static final wpd l;
    public final String a;
    public final String b;
    public final upf c;
    public final zoa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();
    public final HashMap j = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        l = new wpd(objArr);
    }

    public zpf(Context context, zoa zoaVar, upf upfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = xo2.a(context);
        this.d = zoaVar;
        this.c = upfVar;
        jqf.T();
        this.g = "subject-segmentation";
        hf9.I0();
        this.e = hf9.O0(new xk7(this, (byte) 9));
        hf9.I0();
        zoaVar.getClass();
        this.f = hf9.O0(new q8f(zoaVar, (byte) 4));
        wpd wpdVar = l;
        if (wpdVar.containsKey("subject-segmentation")) {
            i = xu3.d(context, (String) wpdVar.get("subject-segmentation"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(xpf xpfVar, xgf xgfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!d(xgfVar, elapsedRealtime)) {
            return;
        }
        this.i.put(xgfVar, Long.valueOf(elapsedRealtime));
        ttb.c(1, new de1(this, xpfVar.zza(), xgfVar, c(), (byte) 5));
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return r66.c.a(this.g);
    }

    public final boolean d(xgf xgfVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(xgfVar) == null || j - ((Long) hashMap.get(xgfVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
