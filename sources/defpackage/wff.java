package defpackage;

import android.graphics.SurfaceTexture;
public interface wff {
    void onError(yff yffVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(al alVar);

    void onSeekFinished(al alVar);

    void onSeekStarted(al alVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
