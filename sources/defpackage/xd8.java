package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
public final class xd8 implements TextureView.SurfaceTextureListener {
    public final boolean a;
    public final qm0 b;
    public final be8 c;

    public xd8(be8 be8Var, boolean z, qm0 qm0Var) {
        this.c = be8Var;
        this.a = z;
        this.b = qm0Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        be8 be8Var = this.c;
        TextureView textureView = be8Var.j0;
        if (be8Var.m0 == null && surfaceTexture != null) {
            li4 li4Var = new li4(surfaceTexture, be8Var.D0, be8Var.I0, be8Var.x0, this.a, this.b, i, i2);
            be8Var.m0 = li4Var;
            if (!this.a) {
                li4Var.f(be8Var.K0, be8Var.L0);
                li4 li4Var2 = be8Var.m0;
                Matrix transform = textureView.getTransform(null);
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                vm0 vm0Var = li4Var2.J;
                if (vm0Var != null) {
                    Matrix matrix = vm0Var.v;
                    transform.invert(matrix);
                    float f = width;
                    float f2 = height;
                    matrix.preScale(f, f2);
                    matrix.postScale(1.0f / f, 1.0f / f2);
                    vm0Var.c(matrix);
                    li4Var2.b(false, false, false);
                }
            }
            be8Var.m0.c(be8Var);
            li4 li4Var3 = be8Var.m0;
            li4Var3.getClass();
            li4Var3.postRunnable(new hi4(li4Var3, i, i2, (byte) 1));
            be8Var.m0.b(true, true, false);
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        be8 be8Var = this.c;
        li4 li4Var = be8Var.m0;
        if (li4Var != null) {
            li4Var.postRunnable(new ji4(li4Var, (byte) 0));
            be8Var.m0 = null;
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        be8 be8Var = this.c;
        li4 li4Var = be8Var.m0;
        if (li4Var != null) {
            li4Var.postRunnable(new hi4(li4Var, i, i2, (byte) 1));
            be8Var.m0.b(false, true, false);
            be8Var.m0.postRunnable(new u58(this, (byte) 10));
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
