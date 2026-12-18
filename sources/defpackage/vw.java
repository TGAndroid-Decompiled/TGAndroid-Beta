package defpackage;

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;
public final class vw extends VideoPlayerHolderBase {
    public final ww a;

    public vw(ww wwVar) {
        this.a = wwVar;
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
            ww wwVar = this.a;
            wwVar.n.setAlpha(1.0f);
            TL_iv.pageBlockVideo pageblockvideo = wwVar.P;
            if (pageblockvideo != null) {
                bu5 bu5Var = wwVar.a;
                cu6 cu6Var = bu5Var.H;
                long j = pageblockvideo.video_id;
                xw a = xw.a(bu5Var.x, wwVar);
                wwVar.c(a);
                cu6Var.k(j, a);
            }
        }
    }
}
