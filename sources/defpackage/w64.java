package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class w64 implements mic, o30, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final b74 a;

    public w64(b74 b74Var) {
        this.a = b74Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        b74 b74Var = this.a;
        ye2 ye2Var = b74Var.s0;
        if (ye2Var != null) {
            ye2Var.execute(new cq1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        b74Var.q1(surface);
        b74Var.U = surface;
        b74Var.f1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        b74 b74Var = this.a;
        ArrayList arrayList = b74Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((bic) ((thc) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        ye2 ye2Var = b74Var.s0;
        if (ye2Var != null) {
            ye2Var.execute(new uw3(this, surfaceTexture));
            return true;
        }
        b74Var.q1(null);
        b74Var.f1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        b74 b74Var = this.a;
        ye2 ye2Var = b74Var.s0;
        if (ye2Var != null) {
            ye2Var.execute(new at(this, surfaceTexture, i, i2));
        } else {
            b74Var.f1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        b74 b74Var = this.a;
        ye2 ye2Var = b74Var.s0;
        if (ye2Var != null) {
            ye2Var.execute(new ey3(this, surfaceTexture, (byte) 10));
            return;
        }
        ArrayList arrayList = b74Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bic) ((thc) obj)).K.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.f1(i2, i3);
    }

    @Override
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        b74 b74Var = this.a;
        if (b74Var.W) {
            b74Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        b74 b74Var = this.a;
        if (b74Var.W) {
            b74Var.q1(null);
        }
        b74Var.f1(0, 0);
    }
}
