package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class x26 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public x26(int i, Bitmap bitmap) {
        zkf.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        zkf.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static x26 a(int i, Bitmap bitmap) {
        ttf a;
        String a2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        x26 x26Var = new x26(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (nuf.class) {
            a = nuf.a(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        ief iefVar = ief.INPUT_IMAGE_CONSTRUCTION;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(iefVar) != null && elapsedRealtime3 - ((Long) hashMap.get(iefVar)).longValue() <= 30000) {
            return x26Var;
        }
        hashMap.put(iefVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = bcf.BITMAP;
        obj.b = cdf.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        ldf ldfVar = new ldf(obj);
        g5e g5eVar = new g5e((byte) 14);
        g5eVar.d = ldfVar;
        s8b s8bVar = new s8b(g5eVar);
        if (task.isSuccessful()) {
            a2 = (String) task.getResult();
        } else {
            a2 = ag6.c.a(a.g);
        }
        ide.a(1, new x12(a, s8bVar, a2));
        return x26Var;
    }
}
