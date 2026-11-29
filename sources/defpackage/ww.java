package defpackage;

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;
public final class ww extends VideoPlayerHolderBase {
    public final xw a;

    public ww(xw xwVar) {
        this.a = xwVar;
    }

    @Override
    public final boolean needRepeat() {
        return true;
    }

    @Override
    public final void onRenderedFirstFrame() {
        super.onRenderedFirstFrame();
        if (!this.firstFrameRendered) {
            this.firstFrameRendered = true;
            xw xwVar = this.a;
            xwVar.n.setAlpha(1.0f);
            TL_iv.pageBlockVideo pageblockvideo = xwVar.M;
            if (pageblockvideo != null) {
                rk5 rk5Var = xwVar.a;
                zj6 zj6Var = rk5Var.E;
                long j = pageblockvideo.video_id;
                yw a = yw.a(rk5Var.x, xwVar);
                xwVar.c(a);
                zj6Var.k(j, a);
            }
        }
    }
}
