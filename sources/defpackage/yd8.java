package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class yd8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final qm0 b;
    public final ce8 c;

    public yd8(ce8 ce8Var, boolean z, qm0 qm0Var) {
        this.c = ce8Var;
        this.a = z;
        this.b = qm0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        ce8 ce8Var = this.c;
        TextureView textureView = ce8Var.j0;
        if (ce8Var.m0 == null && surfaceTexture != null) {
            mi4 mi4Var = new mi4(surfaceTexture, ce8Var.D0, ce8Var.I0, ce8Var.x0, this.a, this.b, i, i2);
            ce8Var.m0 = mi4Var;
            if (!this.a) {
                mi4Var.f(ce8Var.K0, ce8Var.L0);
                mi4 mi4Var2 = ce8Var.m0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                vm0 vm0Var = mi4Var2.J;
                if (vm0Var != null) {
                    Matrix matrix = vm0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    vm0Var.c(matrix);
                    mi4Var2.b(false, false, false);
                }
            }
            ce8Var.m0.c(ce8Var);
            mi4 mi4Var3 = ce8Var.m0;
            mi4Var3.getClass();
            mi4Var3.postRunnable(new ii4(mi4Var3, i, i2, (byte) 1));
            ce8Var.m0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ce8 ce8Var = this.c;
        mi4 mi4Var = ce8Var.m0;
        if (mi4Var != null) {
            mi4Var.postRunnable(new ki4(mi4Var, (byte) 0));
            ce8Var.m0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ce8 ce8Var = this.c;
        mi4 mi4Var = ce8Var.m0;
        if (mi4Var != null) {
            mi4Var.postRunnable(new ii4(mi4Var, i, i2, (byte) 1));
            ce8Var.m0.b(false, true, false);
            ce8Var.m0.postRunnable(new v58(this, (byte) 10));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
