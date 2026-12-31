package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;
public final class xr9 implements Runnable {
    public final byte a;
    public final zr9 b;
    public final Size c;
    public final int d;
    public final boolean e;
    public final RuntimeException[] f;
    public final CountDownLatch h;

    public xr9(zr9 zr9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = zr9Var;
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
        zr9 zr9Var = this.b;
        switch (b) {
            case 0:
                zr9Var.getClass();
                try {
                    try {
                        zr9Var.m = size;
                        zr9Var.v = i;
                        zr9Var.y = z;
                        SurfaceTexture surfaceTexture = zr9Var.H;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = zr9Var.O;
                        if (i2 != 0) {
                            zr9Var.B(i2, i);
                        }
                        mr9 mr9Var = zr9Var.s;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        if (i == zr9Var.q) {
                            str = "NEAREST";
                        }
                        sb.append(str);
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        mr9Var.b(sb.toString());
                    } catch (RuntimeException e) {
                        runtimeExceptionArr[0] = e;
                    }
                    return;
                } finally {
                }
            default:
                try {
                    try {
                        zr9Var.k = size;
                        zr9Var.l = size;
                        zr9Var.m = size;
                        zr9Var.t = i;
                        zr9Var.u = i;
                        zr9Var.v = i;
                        zr9Var.w = z;
                        zr9Var.x = z;
                        zr9Var.y = z;
                        SurfaceTexture surfaceTexture2 = zr9Var.F;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = zr9Var.H;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        zr9Var.B(zr9Var.N, zr9Var.u);
                        int i3 = zr9Var.O;
                        if (i3 != 0) {
                            zr9Var.B(i3, zr9Var.v);
                        }
                        is9 is9Var = zr9Var.X;
                        if (is9Var != null) {
                            is9Var.D(size, i);
                        }
                        mr9 mr9Var2 = zr9Var.s;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        if (zr9Var.t == zr9Var.q) {
                            str = "NEAREST";
                        }
                        sb2.append(str);
                        mr9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}
