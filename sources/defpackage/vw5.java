package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class vw5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public vw5(int i, Bitmap bitmap) {
        n7f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        n7f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static vw5 a(int i, Bitmap bitmap) {
        zgf b;
        String a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        vw5 vw5Var = new vw5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (uhf.class) {
            b = uhf.b(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        o1f o1fVar = o1f.INPUT_IMAGE_CONSTRUCTION;
        Task task = b.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = b.i;
        if (hashMap.get(o1fVar) != null && elapsedRealtime3 - ((Long) hashMap.get(o1fVar)).longValue() <= 30000) {
            return vw5Var;
        }
        hashMap.put(o1fVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = hze.BITMAP;
        obj.b = i0f.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        r0f r0fVar = new r0f(obj);
        dyd dydVar = new dyd((byte) 10);
        dydVar.d = r0fVar;
        ugc ugcVar = new ugc(dydVar);
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = n96.c.a(b.g);
        }
        n4c.c(1, new b02(b, ugcVar, a));
        return vw5Var;
    }
}
