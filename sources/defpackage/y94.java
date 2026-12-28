package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class y94 implements pcf, q50, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final ea4 a;

    public y94(ea4 ea4Var) {
        this.a = ea4Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        ea4 ea4Var = this.a;
        ig2 ig2Var = ea4Var.s0;
        if (ig2Var != null) {
            ig2Var.execute(new ir1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        ea4Var.t1(surface);
        ea4Var.U = surface;
        ea4Var.g1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ea4 ea4Var = this.a;
        ArrayList arrayList = ea4Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((ccf) ((gbf) obj)).N.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        ig2 ig2Var = ea4Var.s0;
        if (ig2Var != null) {
            ig2Var.execute(new wy3(this, surfaceTexture));
            return true;
        }
        ea4Var.t1(null);
        ea4Var.g1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ea4 ea4Var = this.a;
        ig2 ig2Var = ea4Var.s0;
        if (ig2Var != null) {
            ig2Var.execute(new mu(this, surfaceTexture, i, i2));
        } else {
            ea4Var.g1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ea4 ea4Var = this.a;
        ig2 ig2Var = ea4Var.s0;
        if (ig2Var != null) {
            ig2Var.execute(new b04(this, surfaceTexture, (byte) 11));
            return;
        }
        ArrayList arrayList = ea4Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ccf) ((gbf) obj)).N.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.g1(i2, i3);
    }

    @Override
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        ea4 ea4Var = this.a;
        if (ea4Var.W) {
            ea4Var.t1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        ea4 ea4Var = this.a;
        if (ea4Var.W) {
            ea4Var.t1(null);
        }
        ea4Var.g1(0, 0);
    }
}
