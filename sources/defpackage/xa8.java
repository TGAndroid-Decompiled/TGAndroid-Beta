package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class xa8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final tl0 b;
    public final ab8 c;

    public xa8(ab8 ab8Var, boolean z, tl0 tl0Var) {
        this.c = ab8Var;
        this.a = z;
        this.b = tl0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        ab8 ab8Var = this.c;
        TextureView textureView = ab8Var.j0;
        if (ab8Var.m0 == null && surfaceTexture != null) {
            og4 og4Var = new og4(surfaceTexture, ab8Var.D0, ab8Var.I0, ab8Var.x0, this.a, this.b, i, i2);
            ab8Var.m0 = og4Var;
            if (!this.a) {
                og4Var.f(ab8Var.K0, ab8Var.L0);
                og4 og4Var2 = ab8Var.m0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                yl0 yl0Var = og4Var2.J;
                if (yl0Var != null) {
                    Matrix matrix = yl0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    yl0Var.c(matrix);
                    og4Var2.b(false, false, false);
                }
            }
            ab8Var.m0.c(ab8Var);
            og4 og4Var3 = ab8Var.m0;
            og4Var3.getClass();
            og4Var3.postRunnable(new lg4(og4Var3, i, i2, (byte) 1));
            ab8Var.m0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ab8 ab8Var = this.c;
        og4 og4Var = ab8Var.m0;
        if (og4Var != null) {
            og4Var.postRunnable(new mg4(og4Var, (byte) 0));
            ab8Var.m0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ab8 ab8Var = this.c;
        og4 og4Var = ab8Var.m0;
        if (og4Var != null) {
            og4Var.postRunnable(new lg4(og4Var, i, i2, (byte) 1));
            ab8Var.m0.b(false, true, false);
            ab8Var.m0.postRunnable(new h58(this, (byte) 6));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
