package defpackage;

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class xo2 extends VideoPlayerHolderBase {
    public final byte a;
    public final Object b;

    public xo2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return !((yo2) this.b).p.r0;
            default:
                return super.needRepeat();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yo2 yo2Var = (yo2) obj;
                yo2Var.f = true;
                yo2Var.p.invalidate();
                return;
            default:
                s0d s0dVar = (s0d) obj;
                TextureView textureView = s0dVar.N;
                if (textureView != null && !s0dVar.J) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new ckb(this, (byte) 24)).setDuration(200L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                s0d s0dVar = (s0d) this.b;
                xo2 xo2Var = s0dVar.L;
                if (xo2Var != null) {
                    if (i == 4) {
                        xo2Var.seekTo(0L);
                        s0dVar.L.play();
                        return;
                    } else if (i == 1) {
                        xo2Var.play();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                super.onStateChanged(z, i);
                return;
        }
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                cm.f3(new wo2(this, i, i2, i3, (byte) 0));
                return;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                return;
        }
    }
}
