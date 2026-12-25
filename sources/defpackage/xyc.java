package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class xyc extends TextureView implements TextureView.SurfaceTextureListener {
    public a1d a;
    public io4 b;
    public final sm9 c;
    public int d;
    public int e;
    public brb f;
    public wyc h;
    public int n;
    public int r;
    public so0 s;

    public xyc(a1d a1dVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = a1dVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        sm9 sm9Var = this.c;
        sm9Var.a = f;
        sm9Var.b = f2;
        sm9Var.c = f3;
        sm9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        xo0 xo0Var;
        io4 io4Var = this.b;
        if (io4Var == null || (xo0Var = io4Var.M) == null) {
            return null;
        }
        synchronized (xo0Var.n) {
            if (!xo0Var.q) {
                return null;
            }
            return xo0Var.p;
        }
    }

    public int getVideoHeight() {
        return this.e;
    }

    public int getVideoWidth() {
        return this.d;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        int i3;
        if (this.b == null && surfaceTexture != null && this.a != null) {
            io4 io4Var = new io4(surfaceTexture, new p0c(this, (byte) 21), this.f, this.s, i, i2);
            this.b = io4Var;
            io4Var.f(this.n, this.r);
            io4 io4Var2 = this.b;
            so0 so0Var = this.s;
            xo0 xo0Var = io4Var2.M;
            if (xo0Var != null) {
                so0 so0Var2 = xo0Var.t;
                if (so0Var2 != null && so0Var2.m != null) {
                    so0Var2.m = null;
                }
                xo0Var.t = so0Var;
                if (so0Var != null && so0Var.m != xo0Var) {
                    so0Var.m = xo0Var;
                    so0Var.d();
                }
            }
            int i4 = this.d;
            if (i4 != 0 && (i3 = this.e) != 0) {
                io4 io4Var3 = this.b;
                io4Var3.getClass();
                io4Var3.postRunnable(new fo4(io4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            wyc wycVar = this.h;
            if (wycVar != null) {
                wycVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        io4 io4Var = this.b;
        if (io4Var != null) {
            io4Var.postRunnable(new go4(io4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        io4 io4Var = this.b;
        if (io4Var != null) {
            io4Var.postRunnable(new fo4(io4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new ulc(this, (byte) 13));
        }
    }

    public void setDelegate(wyc wycVar) {
        this.h = wycVar;
        io4 io4Var = this.b;
        if (io4Var != null) {
            if (wycVar == null) {
                io4Var.c(null);
            } else {
                wycVar.a(io4Var);
            }
        }
    }

    public void setHDRInfo(brb brbVar) {
        this.f = brbVar;
        io4 io4Var = this.b;
        if (io4Var != null) {
            io4Var.postRunnable(new jn4(io4Var, brbVar, (byte) 5));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        io4 io4Var = this.b;
        if (io4Var != null) {
            int width = getWidth();
            int height = getHeight();
            xo0 xo0Var = io4Var.M;
            if (xo0Var != null) {
                Matrix matrix2 = xo0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                xo0Var.c(matrix2);
                io4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
