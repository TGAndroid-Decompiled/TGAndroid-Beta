package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
public final class wg6 implements o0a, TextureView.SurfaceTextureListener {
    public final in8 a;
    public volatile Surface b;
    public boolean c;

    public wg6(in8 in8Var) {
        this.a = in8Var;
        in8Var.setSurfaceTextureListener(this);
        SurfaceTexture surfaceTexture = in8Var.getSurfaceTexture();
        if (surfaceTexture != null) {
            this.b = new Surface(surfaceTexture);
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    public final void c(SurfaceTexture surfaceTexture) {
        if (this.c) {
            if (surfaceTexture != null) {
                jz9.I(this, new g86(surfaceTexture, (byte) 7));
                return;
            }
            return;
        }
        this.c = true;
        Surface surface = this.b;
        this.b = null;
        jz9.I(this, new vg6(surface, surfaceTexture, (byte) 1));
    }

    @Override
    public final Surface getSurface() {
        return this.b;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (this.c) {
            return;
        }
        this.b = new Surface(surfaceTexture);
        jz9.I(this, null);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        if (this.c) {
            return false;
        }
        Surface surface = this.b;
        this.b = null;
        jz9.I(this, new vg6(surface, surfaceTexture, (byte) 0));
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void a(int i, int i2) {
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
