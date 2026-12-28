package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class z9f extends TextureView implements TextureView.SurfaceTextureListener {
    public ccf a;
    public lk4 b;
    public final ie9 c;
    public int d;
    public int e;
    public jgb f;
    public y9f h;
    public int n;
    public int r;
    public tn0 s;

    public z9f(ccf ccfVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = ccfVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        ie9 ie9Var = this.c;
        ie9Var.a = f;
        ie9Var.b = f2;
        ie9Var.c = f3;
        ie9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        yn0 yn0Var;
        lk4 lk4Var = this.b;
        if (lk4Var == null || (yn0Var = lk4Var.M) == null) {
            return null;
        }
        synchronized (yn0Var.n) {
            if (!yn0Var.q) {
                return null;
            }
            return yn0Var.p;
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
            lk4 lk4Var = new lk4(surfaceTexture, new uce(this, (byte) 21), this.f, this.s, i, i2);
            this.b = lk4Var;
            lk4Var.f(this.n, this.r);
            lk4 lk4Var2 = this.b;
            tn0 tn0Var = this.s;
            yn0 yn0Var = lk4Var2.M;
            if (yn0Var != null) {
                tn0 tn0Var2 = yn0Var.t;
                if (tn0Var2 != null && tn0Var2.m != null) {
                    tn0Var2.m = null;
                }
                yn0Var.t = tn0Var;
                if (tn0Var != null && tn0Var.m != yn0Var) {
                    tn0Var.m = yn0Var;
                    tn0Var.d();
                }
            }
            int i4 = this.d;
            if (i4 != 0 && (i3 = this.e) != 0) {
                lk4 lk4Var3 = this.b;
                lk4Var3.getClass();
                lk4Var3.postRunnable(new ik4(lk4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            y9f y9fVar = this.h;
            if (y9fVar != null) {
                y9fVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        lk4 lk4Var = this.b;
        if (lk4Var != null) {
            lk4Var.postRunnable(new jk4(lk4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        lk4 lk4Var = this.b;
        if (lk4Var != null) {
            lk4Var.postRunnable(new ik4(lk4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new dwe(this, (byte) 14));
        }
    }

    public void setDelegate(y9f y9fVar) {
        this.h = y9fVar;
        lk4 lk4Var = this.b;
        if (lk4Var != null) {
            if (y9fVar == null) {
                lk4Var.c(null);
            } else {
                y9fVar.a(lk4Var);
            }
        }
    }

    public void setHDRInfo(jgb jgbVar) {
        this.f = jgbVar;
        lk4 lk4Var = this.b;
        if (lk4Var != null) {
            lk4Var.postRunnable(new mj4(lk4Var, jgbVar, (byte) 5));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        lk4 lk4Var = this.b;
        if (lk4Var != null) {
            int width = getWidth();
            int height = getHeight();
            yn0 yn0Var = lk4Var.M;
            if (yn0Var != null) {
                Matrix matrix2 = yn0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                yn0Var.c(matrix2);
                lk4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
