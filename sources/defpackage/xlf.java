package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class xlf extends TextureView implements TextureView.SurfaceTextureListener {
    public bof a;
    public ci4 b;
    public final pa9 c;
    public int d;
    public int e;
    public abb f;
    public wlf h;
    public int n;
    public int r;
    public nn0 s;

    public xlf(bof bofVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = bofVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        pa9 pa9Var = this.c;
        pa9Var.a = f;
        pa9Var.b = f2;
        pa9Var.c = f3;
        pa9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        sn0 sn0Var;
        ci4 ci4Var = this.b;
        if (ci4Var == null || (sn0Var = ci4Var.M) == null) {
            return null;
        }
        synchronized (sn0Var.n) {
            if (!sn0Var.q) {
                return null;
            }
            return sn0Var.p;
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
            ci4 ci4Var = new ci4(surfaceTexture, new i9b(this, (byte) 27), this.f, this.s, i, i2);
            this.b = ci4Var;
            ci4Var.f(this.n, this.r);
            ci4 ci4Var2 = this.b;
            nn0 nn0Var = this.s;
            sn0 sn0Var = ci4Var2.M;
            if (sn0Var != null) {
                nn0 nn0Var2 = sn0Var.t;
                if (nn0Var2 != null && nn0Var2.m != null) {
                    nn0Var2.m = null;
                }
                sn0Var.t = nn0Var;
                if (nn0Var != null && nn0Var.m != sn0Var) {
                    nn0Var.m = sn0Var;
                    nn0Var.d();
                }
            }
            int i4 = this.d;
            if (i4 != 0 && (i3 = this.e) != 0) {
                ci4 ci4Var3 = this.b;
                ci4Var3.getClass();
                ci4Var3.postRunnable(new zh4(ci4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            wlf wlfVar = this.h;
            if (wlfVar != null) {
                wlfVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ci4 ci4Var = this.b;
        if (ci4Var != null) {
            ci4Var.postRunnable(new ai4(ci4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ci4 ci4Var = this.b;
        if (ci4Var != null) {
            ci4Var.postRunnable(new zh4(ci4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new u8f(this, (byte) 18));
        }
    }

    public void setDelegate(wlf wlfVar) {
        this.h = wlfVar;
        ci4 ci4Var = this.b;
        if (ci4Var != null) {
            if (wlfVar == null) {
                ci4Var.c(null);
            } else {
                wlfVar.a(ci4Var);
            }
        }
    }

    public void setHDRInfo(abb abbVar) {
        this.f = abbVar;
        ci4 ci4Var = this.b;
        if (ci4Var != null) {
            ci4Var.postRunnable(new hh4(ci4Var, abbVar, (byte) 5));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        ci4 ci4Var = this.b;
        if (ci4Var != null) {
            int width = getWidth();
            int height = getHeight();
            sn0 sn0Var = ci4Var.M;
            if (sn0Var != null) {
                Matrix matrix2 = sn0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                sn0Var.c(matrix2);
                ci4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
