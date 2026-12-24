package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.voip.VoIPService;
public final class w8a implements TextureView.SurfaceTextureListener {
    public final f9a a;

    public w8a(f9a f9aVar) {
        this.a = f9aVar;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        f9a f9aVar = this.a;
        f9aVar.u0 = surface;
        f9aVar.v();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        f9a f9aVar = this.a;
        Surface surface = f9aVar.u0;
        f9aVar.u0 = null;
        kn6 kn6Var = new kn6(surface, surfaceTexture, (byte) 3);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (f9aVar.v0 && sharedInstance != null) {
            f9aVar.v0 = false;
            sharedInstance.setRtmpStreamVideoOutput(null, kn6Var);
        } else {
            f9aVar.v0 = false;
            kn6Var.run();
        }
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        f9a f9aVar = this.a;
        if (!f9aVar.x0) {
            f9aVar.x0 = true;
            cn.r(f9aVar.P0);
            f9aVar.w.setVisibility(8);
            f9aVar.x.setVisibility(8);
            f9aVar.p();
            f9aVar.j();
        }
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
