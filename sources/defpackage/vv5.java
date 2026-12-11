package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class vv5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public vv5(int i, Bitmap bitmap) {
        f5f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        f5f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static vv5 a(int i, Bitmap bitmap) {
        tef a;
        String a2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        vv5 vv5Var = new vv5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (off.class) {
            a = off.a(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        hze hzeVar = hze.INPUT_IMAGE_CONSTRUCTION;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(hzeVar) != null && elapsedRealtime3 - ((Long) hashMap.get(hzeVar)).longValue() <= 30000) {
            return vv5Var;
        }
        hashMap.put(hzeVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = axe.BITMAP;
        obj.b = bye.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        kye kyeVar = new kye(obj);
        r0e r0eVar = new r0e((byte) 9);
        r0eVar.d = kyeVar;
        qec qecVar = new qec(r0eVar);
        if (task.isSuccessful()) {
            a2 = (String) task.getResult();
        } else {
            a2 = m86.c.a(a.g);
        }
        gwb.c(1, new b02(a, qecVar, a2));
        return vv5Var;
    }
}
