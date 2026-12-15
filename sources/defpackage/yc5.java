package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import java.io.File;
public final class yc5 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public yc5(int i, int[] iArr, uj5 uj5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = uj5Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc5.a():void");
    }

    private final void b() {
        vl8 vl8Var = (vl8) this.c;
        Uri uri = (Uri) this.d;
        int i = this.b;
        vl8Var.getClass();
        try {
            File file = new File(uri.getPath());
            int i2 = ilc.t0;
            Point point = bm.q;
            fn fnVar = new fn(file, true, 0L, 0, null, null, null, 0L, i2, false, point.x, point.y, null, 0, true);
            Bitmap q = fnVar.q(0L, false);
            fnVar.u();
            bm.f3(new yc5(vl8Var, i, q, (byte) 28));
        } catch (Throwable th) {
            cg4.g(th, true);
            bm.f3(new il8(vl8Var, (byte) 3));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc5.run():void");
    }

    public yc5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public yc5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
