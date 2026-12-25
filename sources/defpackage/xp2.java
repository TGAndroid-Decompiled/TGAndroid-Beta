package defpackage;

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class xp2 extends VideoPlayerHolderBase {
    public final byte a;
    public final Object b;

    public xp2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return !((yp2) this.b).p.r0;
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
                yp2 yp2Var = (yp2) obj;
                yp2Var.f = true;
                yp2Var.p.invalidate();
                return;
            default:
                r1d r1dVar = (r1d) obj;
                TextureView textureView = r1dVar.R;
                if (textureView != null && !r1dVar.N) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new rhb(this, (byte) 26)).setDuration(200L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                r1d r1dVar = (r1d) this.b;
                xp2 xp2Var = r1dVar.P;
                if (xp2Var != null) {
                    if (i == 4) {
                        xp2Var.seekTo(0L);
                        r1dVar.P.play();
                        return;
                    } else if (i == 1) {
                        xp2Var.play();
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
                cn.g3(new wp2(this, i, i2, i3, (byte) 0));
                return;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                return;
        }
    }
}
