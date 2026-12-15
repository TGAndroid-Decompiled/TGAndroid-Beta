package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;
public final class wz9 implements TextureView.SurfaceTextureListener {
    public final f0a a;

    public wz9(f0a f0aVar) {
        this.a = f0aVar;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        f0a f0aVar = this.a;
        f0aVar.r0 = surface;
        f0aVar.v();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        f0a f0aVar = this.a;
        Surface surface = f0aVar.r0;
        f0aVar.r0 = null;
        xg6 xg6Var = new xg6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (f0aVar.s0 && sharedInstance != null) {
            f0aVar.s0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, xg6Var);
        } else {
            f0aVar.s0 = false;
            xg6Var.run();
        }
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        f0a f0aVar = this.a;
        if (!f0aVar.u0) {
            f0aVar.u0 = true;
            bm.r(f0aVar.M0);
            f0aVar.w.setVisibility(8);
            f0aVar.x.setVisibility(8);
            f0aVar.p();
            f0aVar.j();
        }
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
