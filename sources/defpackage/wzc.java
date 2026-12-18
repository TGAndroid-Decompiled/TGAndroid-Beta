package defpackage;

import android.content.Context;
import java.nio.ByteBuffer;
public final class wzc extends gh3 {
    public final b0d d;

    public wzc(b0d b0dVar, Context context) {
        super(context);
        this.d = b0dVar;
    }

    @Override
    public final te3 d(Context context) {
        u40 u40Var = new u40(context, (byte) 2);
        ?? obj = new Object();
        obj.f = this.d;
        ?? obj2 = new Object();
        obj2.d = new float[0];
        obj2.e = (byte) 3;
        obj2.c = new float[513];
        obj2.a = new float[1024];
        obj2.b = new float[1024];
        int[] iArr = new int[1024];
        obj2.f = iArr;
        iArr[0] = 0;
        int i = 512;
        int i2 = 1;
        while (i2 < 1024) {
            for (int i3 = 0; i3 < i2; i3++) {
                int[] iArr2 = obj2.f;
                iArr2[i3 + i2] = iArr2[i3] + i;
            }
            i2 <<= 1;
            i >>= 1;
        }
        obj2.g = new float[1024];
        obj2.h = new float[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            double d = (-3.1415927f) / i4;
            obj2.g[i4] = (float) Math.sin(d);
            obj2.h[i4] = (float) Math.cos(d);
        }
        obj.c = obj2;
        obj.d = new float[1024];
        obj.a = 0;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(8192);
        obj.e = allocateDirect;
        allocateDirect.position(0);
        u40Var.d = new re3(new g40[]{new sk1(obj)});
        return u40Var.b();
    }
}
