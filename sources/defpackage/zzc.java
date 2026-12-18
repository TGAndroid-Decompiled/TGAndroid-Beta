package defpackage;

import android.graphics.SurfaceTexture;
public interface zzc {
    void onError(b0d b0dVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(pk pkVar);

    void onSeekFinished(pk pkVar);

    void onSeekStarted(pk pkVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
