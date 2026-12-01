package defpackage;

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;
public final class vv extends VideoPlayerHolderBase {
    public final wv a;

    public vv(wv wvVar) {
        this.a = wvVar;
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
            wv wvVar = this.a;
            wvVar.n.setAlpha(1.0f);
            TL_iv.pageBlockVideo pageblockvideo = wvVar.M;
            if (pageblockvideo != null) {
                xl5 xl5Var = wvVar.a;
                fl6 fl6Var = xl5Var.E;
                long j = pageblockvideo.video_id;
                xv a = xv.a(xl5Var.x, wvVar);
                wvVar.c(a);
                fl6Var.k(j, a);
            }
        }
    }
}
