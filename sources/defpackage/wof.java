package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class wof {
    public static bod k;
    public static final tod l;
    public final String a;
    public final String b;
    public final rof c;
    public final hoa d;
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
        l = new tod(objArr);
    }

    public wof(Context context, hoa hoaVar, rof rofVar) {
        int i;
        this.a = context.getPackageName();
        this.b = ko2.a(context);
        this.d = hoaVar;
        this.c = rofVar;
        gpf.T();
        this.g = "subject-segmentation";
        xl6.I0();
        this.e = xl6.O0(new ek7(this, (byte) 9));
        xl6.I0();
        hoaVar.getClass();
        this.f = xl6.O0(new n7f(hoaVar, (byte) 4));
        tod todVar = l;
        if (todVar.containsKey("subject-segmentation")) {
            i = du3.d(context, (String) todVar.get("subject-segmentation"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(uof uofVar, uff uffVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!d(uffVar, elapsedRealtime)) {
            return;
        }
        this.i.put(uffVar, Long.valueOf(elapsedRealtime));
        ksb.c(1, new rd1(this, uofVar.zza(), uffVar, c(), (byte) 5));
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return x56.c.a(this.g);
    }

    public final boolean d(uff uffVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(uffVar) == null || j - ((Long) hashMap.get(uffVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
