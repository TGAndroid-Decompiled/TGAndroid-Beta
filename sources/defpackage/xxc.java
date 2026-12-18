package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class xxc extends TextureView implements TextureView.SurfaceTextureListener {
    public b0d a;
    public gn4 b;
    public final yl9 c;
    public int d;
    public int e;
    public zpb f;
    public wxc h;
    public int n;
    public int r;
    public tn0 s;

    public xxc(b0d b0dVar, Context context) {
        super(context);
        this.c = new Object();
        this.a = b0dVar;
        setSurfaceTextureListener(this);
    }

    public final void a(float f, float f2, float f3, float f4) {
        yl9 yl9Var = this.c;
        yl9Var.a = f;
        yl9Var.b = f2;
        yl9Var.c = f3;
        yl9Var.d = f4;
    }

    public Bitmap getUiBlurBitmap() {
        yn0 yn0Var;
        gn4 gn4Var = this.b;
        if (gn4Var == null || (yn0Var = gn4Var.M) == null) {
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
            gn4 gn4Var = new gn4(surfaceTexture, new t6c(this, (byte) 16), this.f, this.s, i, i2);
            this.b = gn4Var;
            gn4Var.f(this.n, this.r);
            gn4 gn4Var2 = this.b;
            tn0 tn0Var = this.s;
            yn0 yn0Var = gn4Var2.M;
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
                gn4 gn4Var3 = this.b;
                gn4Var3.getClass();
                gn4Var3.postRunnable(new cn4(gn4Var3, i4, i3, (byte) 0));
            }
            this.b.b(true, true, false);
            wxc wxcVar = this.h;
            if (wxcVar != null) {
                wxcVar.a(this.b);
            }
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        gn4 gn4Var = this.b;
        if (gn4Var != null) {
            gn4Var.postRunnable(new en4(gn4Var, (byte) 0));
            this.b = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        gn4 gn4Var = this.b;
        if (gn4Var != null) {
            gn4Var.postRunnable(new cn4(gn4Var, i, i2, (byte) 1));
            this.b.b(false, true, false);
            this.b.postRunnable(new noc(this, (byte) 10));
        }
    }

    public void setDelegate(wxc wxcVar) {
        this.h = wxcVar;
        gn4 gn4Var = this.b;
        if (gn4Var != null) {
            if (wxcVar == null) {
                gn4Var.c(null);
            } else {
                wxcVar.a(gn4Var);
            }
        }
    }

    public void setHDRInfo(zpb zpbVar) {
        this.f = zpbVar;
        gn4 gn4Var = this.b;
        if (gn4Var != null) {
            gn4Var.postRunnable(new hm4(gn4Var, zpbVar, (byte) 4));
        }
    }

    @Override
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        gn4 gn4Var = this.b;
        if (gn4Var != null) {
            int width = getWidth();
            int height = getHeight();
            yn0 yn0Var = gn4Var.M;
            if (yn0Var != null) {
                Matrix matrix2 = yn0Var.v;
                matrix.invert(matrix2);
                float f = width;
                float f2 = height;
                matrix2.preScale(f, f2);
                matrix2.postScale(1.0f / f, 1.0f / f2);
                yn0Var.c(matrix2);
                gn4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
