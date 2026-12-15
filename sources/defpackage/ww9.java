package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;
public final class ww9 implements Runnable {
    public final byte a;
    public final yw9 b;
    public final Size c;
    public final int d;
    public final boolean e;
    public final RuntimeException[] f;
    public final CountDownLatch h;

    public ww9(yw9 yw9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = yw9Var;
        this.c = size;
        this.d = i;
        this.e = z;
        this.f = runtimeExceptionArr;
        this.h = countDownLatch;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "LINEAR";
        CountDownLatch countDownLatch = this.h;
        RuntimeException[] runtimeExceptionArr = this.f;
        boolean z = this.e;
        int i = this.d;
        Size size = this.c;
        yw9 yw9Var = this.b;
        switch (b) {
            case 0:
                yw9Var.getClass();
                try {
                    try {
                        yw9Var.c = size;
                        yw9Var.l = i;
                        yw9Var.o = z;
                        SurfaceTexture surfaceTexture = yw9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = yw9Var.E;
                        if (i2 != 0) {
                            yw9Var.k(i2, i);
                        }
                        tw9 tw9Var = yw9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        if (i == yw9Var.g) {
                            str = "NEAREST";
                        }
                        sb.append(str);
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        tw9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        yw9Var.a = size;
                        yw9Var.b = size;
                        yw9Var.c = size;
                        yw9Var.j = i;
                        yw9Var.k = i;
                        yw9Var.l = i;
                        yw9Var.m = z;
                        yw9Var.n = z;
                        yw9Var.o = z;
                        SurfaceTexture surfaceTexture2 = yw9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = yw9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        yw9Var.k(yw9Var.D, yw9Var.k);
                        int i3 = yw9Var.E;
                        if (i3 != 0) {
                            yw9Var.k(i3, yw9Var.l);
                        }
                        ix9 ix9Var = yw9Var.N;
                        if (ix9Var != null) {
                            ix9Var.c = size;
                            ix9Var.d = i;
                            ix9Var.v();
                            ix9Var.B = false;
                            ix9Var.A = 0L;
                        }
                        tw9 tw9Var2 = yw9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        if (yw9Var.j == yw9Var.g) {
                            str = "NEAREST";
                        }
                        sb2.append(str);
                        tw9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}
