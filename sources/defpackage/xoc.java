package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class xoc extends TextureView implements TextureView.SurfaceTextureListener {
    public xpc a;
    public sj4 b;
    public final df9 c;
    public int d;
    public int e;
    public hib f;
    public woc h;
    public int n;
    public int r;
    public cn0 s;

    public xoc(xpc xpcVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = xpcVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        df9 df9Var = this.c;
        df9Var.a = f;
        df9Var.b = f2;
        df9Var.c = f3;
        df9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        hn0 hn0Var;
        sj4 sj4Var = this.b;
        if (sj4Var == null || (hn0Var = sj4Var.J) == null) {
            return null;
        }
        synchronized (hn0Var.n) {
            if (!hn0Var.q) {
                return null;
            }
            return hn0Var.p;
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
            sj4 sj4Var = new sj4(surfaceTexture, new h3c(this, (byte) 10), this.f, this.s, i, i2);
            this.b = sj4Var;
            sj4Var.f(this.n, this.r);
            sj4 sj4Var2 = this.b;
            cn0 cn0Var = this.s;
            hn0 hn0Var = sj4Var2.J;
            if (hn0Var != null) {
                cn0 cn0Var2 = hn0Var.t;
                if (cn0Var2 != null && cn0Var2.m != null) {
                    cn0Var2.m = null;
                }
                hn0Var.t = cn0Var;
                if (cn0Var != null && cn0Var.m != hn0Var) {
                    cn0Var.m = hn0Var;
                    cn0Var.d();
                }
            }
            int i4 = this.d;
            if (i4 != 0 && (i3 = this.e) != 0) {
                sj4 sj4Var3 = this.b;
                sj4Var3.getClass();
                sj4Var3.postRunnable(new oj4(sj4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            woc wocVar = this.h;
            if (wocVar != null) {
                wocVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        sj4 sj4Var = this.b;
        if (sj4Var != null) {
            sj4Var.postRunnable(new qj4(sj4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        sj4 sj4Var = this.b;
        if (sj4Var != null) {
            sj4Var.postRunnable(new oj4(sj4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new tlc(this, (byte) 1));
        }
    }

    public void setDelegate(woc wocVar) {
        this.h = wocVar;
        sj4 sj4Var = this.b;
        if (sj4Var != null) {
            if (wocVar == null) {
                sj4Var.c(null);
            } else {
                wocVar.a(sj4Var);
            }
        }
    }

    public void setHDRInfo(hib hibVar) {
        this.f = hibVar;
        sj4 sj4Var = this.b;
        if (sj4Var != null) {
            sj4Var.postRunnable(new si4(sj4Var, hibVar, (byte) 1));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        sj4 sj4Var = this.b;
        if (sj4Var != null) {
            int width = getWidth();
            int height = getHeight();
            hn0 hn0Var = sj4Var.J;
            if (hn0Var != null) {
                Matrix matrix2 = hn0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                hn0Var.c(matrix2);
                sj4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
