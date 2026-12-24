package defpackage;

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class zp2 extends VideoPlayerHolderBase {
    public final byte a;
    public final Object b;

    public zp2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return !((aq2) this.b).p.r0;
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
                aq2 aq2Var = (aq2) obj;
                aq2Var.f = true;
                aq2Var.p.invalidate();
                return;
            default:
                c3d c3dVar = (c3d) obj;
                TextureView textureView = c3dVar.R;
                if (textureView != null && !c3dVar.N) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new qib(this, (byte) 26)).setDuration(200L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                c3d c3dVar = (c3d) this.b;
                zp2 zp2Var = c3dVar.P;
                if (zp2Var != null) {
                    if (i == 4) {
                        zp2Var.seekTo(0L);
                        c3dVar.P.play();
                        return;
                    } else if (i == 1) {
                        zp2Var.play();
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
                cn.g3(new yp2(this, i, i2, i3, (byte) 0));
                return;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                return;
        }
    }
}
