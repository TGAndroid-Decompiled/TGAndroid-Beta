package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
public final class w84 implements ooc, w40, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final b94 a;

    public w84(b94 b94Var) {
        this.a = b94Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        b94 b94Var = this.a;
        og2 og2Var = b94Var.s0;
        if (og2Var != null) {
            og2Var.execute(new mr1(this, surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        b94Var.q1(surface);
        b94Var.U = surface;
        b94Var.f1(i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        b94 b94Var = this.a;
        ArrayList arrayList = b94Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((doc) ((vnc) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        og2 og2Var = b94Var.s0;
        if (og2Var != null) {
            og2Var.execute(new ux3(this, surfaceTexture));
            return true;
        }
        b94Var.q1(null);
        b94Var.f1(0, 0);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        b94 b94Var = this.a;
        og2 og2Var = b94Var.s0;
        if (og2Var != null) {
            og2Var.execute(new zt(this, surfaceTexture, i, i2));
        } else {
            b94Var.f1(i, i2);
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        b94 b94Var = this.a;
        og2 og2Var = b94Var.s0;
        if (og2Var != null) {
            og2Var.execute(new i04(this, surfaceTexture, (byte) 10));
            return;
        }
        ArrayList arrayList = b94Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((doc) ((vnc) obj)).K.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.f1(i2, i3);
    }

    @Override
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        b94 b94Var = this.a;
        if (b94Var.W) {
            b94Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        b94 b94Var = this.a;
        if (b94Var.W) {
            b94Var.q1(null);
        }
        b94Var.f1(0, 0);
    }
}
