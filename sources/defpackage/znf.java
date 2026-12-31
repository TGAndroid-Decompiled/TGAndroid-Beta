package defpackage;

import android.graphics.SurfaceTexture;
public interface znf {
    void onError(bof bofVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(cl clVar);

    void onSeekFinished(cl clVar);

    void onSeekStarted(cl clVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
