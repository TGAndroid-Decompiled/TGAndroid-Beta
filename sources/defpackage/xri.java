package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class xri {
    public static jrg k;
    public static final bsg l;
    public final String a;
    public final String b;
    public final sri c;
    public final yla d;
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
        l = new bsg(objArr);
    }

    public xri(Context context, yla ylaVar, sri sriVar) {
        int i;
        this.a = context.getPackageName();
        this.b = qn2.a(context);
        this.d = ylaVar;
        this.c = sriVar;
        hsi.b1();
        this.g = "subject-segmentation";
        tm6.A();
        this.e = tm6.E(new gk7(this, (byte) 9));
        tm6.A();
        ylaVar.getClass();
        this.f = tm6.E(new rai(ylaVar, (byte) 4));
        bsg bsgVar = l;
        if (bsgVar.containsKey("subject-segmentation")) {
            i = vu3.d(context, (String) bsgVar.get("subject-segmentation"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(vri vriVar, xii xiiVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!d(xiiVar, elapsedRealtime)) {
            return;
        }
        this.i.put(xiiVar, Long.valueOf(elapsedRealtime));
        emg.a(1, new fe1(this, vriVar.zza(), xiiVar, c(), (byte) 5));
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return j66.c.a(this.g);
    }

    public final boolean d(xii xiiVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(xiiVar) == null || j - ((Long) hashMap.get(xiiVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
