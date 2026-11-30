package defpackage;

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;
public final class wv extends VideoPlayerHolderBase {
    public final xv a;

    public wv(xv xvVar) {
        this.a = xvVar;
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
            xv xvVar = this.a;
            xvVar.n.setAlpha(1.0f);
            TL_iv.pageBlockVideo pageblockvideo = xvVar.M;
            if (pageblockvideo != null) {
                wj5 wj5Var = xvVar.a;
                ej6 ej6Var = wj5Var.E;
                long j = pageblockvideo.video_id;
                yv a = yv.a(wj5Var.x, xvVar);
                xvVar.c(a);
                ej6Var.k(j, a);
            }
        }
    }
}
