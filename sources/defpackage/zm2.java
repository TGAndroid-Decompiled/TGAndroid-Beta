package defpackage;

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class zm2 extends VideoPlayerHolderBase {
    public final byte a;
    public final Object b;

    public zm2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return !((an2) this.b).p.o0;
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
                an2 an2Var = (an2) obj;
                an2Var.f = true;
                an2Var.p.invalidate();
                return;
            default:
                zlc zlcVar = (zlc) obj;
                TextureView textureView = zlcVar.K;
                if (textureView != null && !zlcVar.G) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new jfb(this, (byte) 17)).setDuration(200L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                zlc zlcVar = (zlc) this.b;
                zm2 zm2Var = zlcVar.I;
                if (zm2Var != null) {
                    if (i == 4) {
                        zm2Var.seekTo(0L);
                        zlcVar.I.play();
                        return;
                    } else if (i == 1) {
                        zm2Var.play();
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
                ol.d3(new ym2(this, i, i2, i3, (byte) 0));
                return;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                return;
        }
    }
}
