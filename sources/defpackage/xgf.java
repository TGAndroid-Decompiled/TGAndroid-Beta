package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class xgf {
    public static hsd k;
    public static final ftd l;
    public final String a;
    public final String b;
    public final lgf c;
    public final hqa d;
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
        l = new ftd(objArr);
    }

    public xgf(Context context, hqa hqaVar, lgf lgfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = yo2.a(context);
        this.d = hqaVar;
        this.c = lgfVar;
        lif.C0();
        this.g = "play-services-mlkit-image-labeling";
        ng9.H0();
        this.e = ng9.N0(new jl7(this, (byte) 7));
        ng9.H0();
        hqaVar.getClass();
        this.f = ng9.N0(new faf(hqaVar, (byte) 2));
        ftd ftdVar = l;
        if (ftdVar.containsKey("play-services-mlkit-image-labeling")) {
            i = zu3.d(context, (String) ftdVar.get("play-services-mlkit-image-labeling"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return c76.c.a(this.g);
    }

    public final boolean c(c6f c6fVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(c6fVar) == null || j - ((Long) hashMap.get(c6fVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
