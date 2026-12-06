package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;
public final class xu9 implements Runnable {
    public final byte a;
    public final zu9 b;
    public final Size c;
    public final int d;
    public final boolean e;
    public final RuntimeException[] f;
    public final CountDownLatch h;

    public xu9(zu9 zu9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = zu9Var;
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
        zu9 zu9Var = this.b;
        switch (b) {
            case 0:
                zu9Var.getClass();
                try {
                    try {
                        zu9Var.c = size;
                        zu9Var.l = i;
                        zu9Var.o = z;
                        SurfaceTexture surfaceTexture = zu9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = zu9Var.E;
                        if (i2 != 0) {
                            zu9Var.k(i2, i);
                        }
                        uu9 uu9Var = zu9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        if (i == zu9Var.g) {
                            str = "NEAREST";
                        }
                        sb.append(str);
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        uu9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        zu9Var.a = size;
                        zu9Var.b = size;
                        zu9Var.c = size;
                        zu9Var.j = i;
                        zu9Var.k = i;
                        zu9Var.l = i;
                        zu9Var.m = z;
                        zu9Var.n = z;
                        zu9Var.o = z;
                        SurfaceTexture surfaceTexture2 = zu9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = zu9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        zu9Var.k(zu9Var.D, zu9Var.k);
                        int i3 = zu9Var.E;
                        if (i3 != 0) {
                            zu9Var.k(i3, zu9Var.l);
                        }
                        jv9 jv9Var = zu9Var.N;
                        if (jv9Var != null) {
                            jv9Var.c = size;
                            jv9Var.d = i;
                            jv9Var.v();
                            jv9Var.B = false;
                            jv9Var.A = 0L;
                        }
                        uu9 uu9Var2 = zu9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        if (zu9Var.j == zu9Var.g) {
                            str = "NEAREST";
                        }
                        sb2.append(str);
                        uu9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}
