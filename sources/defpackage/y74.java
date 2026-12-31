package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class y74 implements nof, l50, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final e84 a;

    public y74(e84 e84Var) {
        this.a = e84Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        e84 e84Var = this.a;
        xe2 xe2Var = e84Var.s0;
        if (xe2Var != null) {
            xe2Var.execute(new rq1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        e84Var.t1(surface);
        e84Var.U = surface;
        e84Var.g1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        e84 e84Var = this.a;
        ArrayList arrayList = e84Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((bof) ((fnf) obj)).N.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        xe2 xe2Var = e84Var.s0;
        if (xe2Var != null) {
            xe2Var.execute(new xx3(this, surfaceTexture));
            return true;
        }
        e84Var.t1(null);
        e84Var.g1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        e84 e84Var = this.a;
        xe2 xe2Var = e84Var.s0;
        if (xe2Var != null) {
            xe2Var.execute(new nu(this, surfaceTexture, i, i2));
        } else {
            e84Var.g1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        e84 e84Var = this.a;
        xe2 xe2Var = e84Var.s0;
        if (xe2Var != null) {
            xe2Var.execute(new ly3(this, surfaceTexture, (byte) 11));
            return;
        }
        ArrayList arrayList = e84Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bof) ((fnf) obj)).N.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.g1(i2, i3);
    }

    @Override
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        e84 e84Var = this.a;
        if (e84Var.W) {
            e84Var.t1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        e84 e84Var = this.a;
        if (e84Var.W) {
            e84Var.t1(null);
        }
        e84Var.g1(0, 0);
    }
}
