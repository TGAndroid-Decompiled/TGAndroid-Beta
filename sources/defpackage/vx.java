package defpackage;

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;
public final class vx extends VideoPlayerHolderBase {
    public final wx a;

    public vx(wx wxVar) {
        this.a = wxVar;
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
            wx wxVar = this.a;
            wxVar.n.setAlpha(1.0f);
            TL_iv.pageBlockVideo pageblockvideo = wxVar.P;
            if (pageblockvideo != null) {
                iv5 iv5Var = wxVar.a;
                mv6 mv6Var = iv5Var.H;
                long j = pageblockvideo.video_id;
                xx a = xx.a(iv5Var.x, wxVar);
                wxVar.c(a);
                mv6Var.k(j, a);
            }
        }
    }
}
