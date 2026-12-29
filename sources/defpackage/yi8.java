package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class yi8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final tn0 b;
    public final cj8 c;

    public yi8(cj8 cj8Var, boolean z, tn0 tn0Var) {
        this.c = cj8Var;
        this.a = z;
        this.b = tn0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        cj8 cj8Var = this.c;
        TextureView textureView = cj8Var.m0;
        if (cj8Var.p0 == null && surfaceTexture != null) {
            mk4 mk4Var = new mk4(surfaceTexture, cj8Var.G0, cj8Var.L0, cj8Var.A0, this.a, this.b, i, i2);
            cj8Var.p0 = mk4Var;
            if (!this.a) {
                mk4Var.f(cj8Var.N0, cj8Var.O0);
                mk4 mk4Var2 = cj8Var.p0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                yn0 yn0Var = mk4Var2.M;
                if (yn0Var != null) {
                    Matrix matrix = yn0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    yn0Var.c(matrix);
                    mk4Var2.b(false, false, false);
                }
            }
            cj8Var.p0.c(cj8Var);
            mk4 mk4Var3 = cj8Var.p0;
            mk4Var3.getClass();
            mk4Var3.postRunnable(new jk4(mk4Var3, i, i2, (byte) 1));
            cj8Var.p0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        cj8 cj8Var = this.c;
        mk4 mk4Var = cj8Var.p0;
        if (mk4Var != null) {
            mk4Var.postRunnable(new kk4(mk4Var, (byte) 0));
            cj8Var.p0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        cj8 cj8Var = this.c;
        mk4 mk4Var = cj8Var.p0;
        if (mk4Var != null) {
            mk4Var.postRunnable(new jk4(mk4Var, i, i2, (byte) 1));
            cj8Var.p0.b(false, true, false);
            cj8Var.p0.postRunnable(new zh8(this, (byte) 1));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
