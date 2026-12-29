package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class z94 implements lgf, q50, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final fa4 a;

    public z94(fa4 fa4Var) {
        this.a = fa4Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        fa4 fa4Var = this.a;
        jg2 jg2Var = fa4Var.s0;
        if (jg2Var != null) {
            jg2Var.execute(new kr1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        fa4Var.t1(surface);
        fa4Var.U = surface;
        fa4Var.g1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        fa4 fa4Var = this.a;
        ArrayList arrayList = fa4Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((yff) ((cff) obj)).N.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        jg2 jg2Var = fa4Var.s0;
        if (jg2Var != null) {
            jg2Var.execute(new xy3(this, surfaceTexture));
            return true;
        }
        fa4Var.t1(null);
        fa4Var.g1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        fa4 fa4Var = this.a;
        jg2 jg2Var = fa4Var.s0;
        if (jg2Var != null) {
            jg2Var.execute(new mu(this, surfaceTexture, i, i2));
        } else {
            fa4Var.g1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        fa4 fa4Var = this.a;
        jg2 jg2Var = fa4Var.s0;
        if (jg2Var != null) {
            jg2Var.execute(new c04(this, surfaceTexture, (byte) 11));
            return;
        }
        ArrayList arrayList = fa4Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((yff) ((cff) obj)).N.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.g1(i2, i3);
    }

    @Override
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        fa4 fa4Var = this.a;
        if (fa4Var.W) {
            fa4Var.t1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        fa4 fa4Var = this.a;
        if (fa4Var.W) {
            fa4Var.t1(null);
        }
        fa4Var.g1(0, 0);
    }
}
