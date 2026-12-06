package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;
public final class yx9 implements TextureView.SurfaceTextureListener {
    public final hy9 a;

    public yx9(hy9 hy9Var) {
        this.a = hy9Var;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        hy9 hy9Var = this.a;
        hy9Var.r0 = surface;
        hy9Var.v();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        hy9 hy9Var = this.a;
        Surface surface = hy9Var.r0;
        hy9Var.r0 = null;
        se6 se6Var = new se6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (hy9Var.s0 && sharedInstance != null) {
            hy9Var.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, se6Var);
        } else {
            hy9Var.s0 = false;
            se6Var.run();
        }
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        hy9 hy9Var = this.a;
        if (!hy9Var.u0) {
            hy9Var.u0 = true;
            ul.r(hy9Var.M0);
            hy9Var.w.setVisibility(8);
            hy9Var.x.setVisibility(8);
            hy9Var.p();
            hy9Var.j();
        }
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
