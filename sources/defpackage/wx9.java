package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;
public final class wx9 implements Runnable {
    public final byte a;
    public final yx9 b;
    public final Size c;
    public final int d;
    public final boolean e;
    public final RuntimeException[] f;
    public final CountDownLatch h;

    public wx9(yx9 yx9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = yx9Var;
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
        yx9 yx9Var = this.b;
        switch (b) {
            case 0:
                yx9Var.getClass();
                try {
                    try {
                        yx9Var.m = size;
                        yx9Var.v = i;
                        yx9Var.y = z;
                        SurfaceTexture surfaceTexture = yx9Var.H;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = yx9Var.O;
                        if (i2 != 0) {
                            yx9Var.B(i2, i);
                        }
                        lx9 lx9Var = yx9Var.s;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        if (i == yx9Var.q) {
                            str = "NEAREST";
                        }
                        sb.append(str);
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        lx9Var.b(sb.toString());
                    } catch (RuntimeException e) {
                        runtimeExceptionArr[0] = e;
                    }
                    return;
                } finally {
                }
            default:
                try {
                    try {
                        yx9Var.k = size;
                        yx9Var.l = size;
                        yx9Var.m = size;
                        yx9Var.t = i;
                        yx9Var.u = i;
                        yx9Var.v = i;
                        yx9Var.w = z;
                        yx9Var.x = z;
                        yx9Var.y = z;
                        SurfaceTexture surfaceTexture2 = yx9Var.F;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = yx9Var.H;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        yx9Var.B(yx9Var.N, yx9Var.u);
                        int i3 = yx9Var.O;
                        if (i3 != 0) {
                            yx9Var.B(i3, yx9Var.v);
                        }
                        hy9 hy9Var = yx9Var.X;
                        if (hy9Var != null) {
                            hy9Var.D(size, i);
                        }
                        lx9 lx9Var2 = yx9Var.s;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        if (yx9Var.t == yx9Var.q) {
                            str = "NEAREST";
                        }
                        sb2.append(str);
                        lx9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}
