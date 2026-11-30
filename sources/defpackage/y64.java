package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class y64 implements ujc, o30, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final d74 a;

    public y64(d74 d74Var) {
        this.a = d74Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        d74 d74Var = this.a;
        ze2 ze2Var = d74Var.s0;
        if (ze2Var != null) {
            ze2Var.execute(new cq1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        d74Var.q1(surface);
        d74Var.U = surface;
        d74Var.f1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        d74 d74Var = this.a;
        ArrayList arrayList = d74Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((jjc) ((bjc) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        ze2 ze2Var = d74Var.s0;
        if (ze2Var != null) {
            ze2Var.execute(new xw3(this, surfaceTexture));
            return true;
        }
        d74Var.q1(null);
        d74Var.f1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        d74 d74Var = this.a;
        ze2 ze2Var = d74Var.s0;
        if (ze2Var != null) {
            ze2Var.execute(new at(this, surfaceTexture, i, i2));
        } else {
            d74Var.f1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        d74 d74Var = this.a;
        ze2 ze2Var = d74Var.s0;
        if (ze2Var != null) {
            ze2Var.execute(new hy3(this, surfaceTexture, (byte) 10));
            return;
        }
        ArrayList arrayList = d74Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jjc) ((bjc) obj)).K.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.f1(i2, i3);
    }

    @Override
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        d74 d74Var = this.a;
        if (d74Var.W) {
            d74Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        d74 d74Var = this.a;
        if (d74Var.W) {
            d74Var.q1(null);
        }
        d74Var.f1(0, 0);
    }
}
