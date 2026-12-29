package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class wk3 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final ax7 e;
    public final TLObject f;
    public final TLObject h;

    public wk3(an3 an3Var, bxb bxbVar, long j, boolean z, k2d k2dVar, boolean z2) {
        this.e = an3Var;
        this.f = bxbVar;
        this.c = j;
        this.b = z;
        this.h = k2dVar;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.h;
        TLObject tLObject2 = this.f;
        ax7 ax7Var = this.e;
        switch (b) {
            case 0:
                an3 an3Var = (an3) ax7Var;
                bxb bxbVar = (bxb) tLObject2;
                k2d k2dVar = (k2d) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (bxbVar != null) {
                    if (qe2.r0(bxbVar)) {
                        an3Var.getMessagesController().V(0, j, z);
                    } else {
                        an3Var.getMessagesController().f0(-j, an3Var.getMessagesController().b2(Long.valueOf(an3Var.getUserConfig().e())), null, z, z);
                    }
                } else {
                    an3Var.getMessagesController().V(0, j, z);
                    if (k2dVar != null && k2dVar.bot && this.d) {
                        an3Var.getMessagesController().u(k2dVar.id);
                    }
                }
                an3Var.getMessagesController().H(an3Var.b3);
                return;
            default:
                rlb rlbVar = (rlb) ax7Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                y6c y6cVar = (y6c) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    wg6.Q = wg6.g(rlbVar.b, rlbVar.c, storyItem, j2, storyItem.id, z2, y6cVar, true, this.d);
                }
                nlb nlbVar = rlbVar.J;
                if (nlbVar != null) {
                    nlbVar.f(false);
                }
                rlbVar.J = null;
                rlbVar.N = false;
                RectF rectF = rlbVar.L;
                Point point = nm.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                rlbVar.K = nm.M(8.0f);
                rlbVar.p(true);
                e T = LaunchActivity.T();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                T.getOrCreateStoryViewer().J(rlbVar.b, storyItem, null);
                ex7.f(rlbVar.c).k(178, Long.valueOf(y6cVar.id));
                return;
        }
    }

    public wk3(rlb rlbVar, boolean z, TL_stories.StoryItem storyItem, long j, y6c y6cVar, boolean z2) {
        this.e = rlbVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = y6cVar;
        this.d = z2;
    }
}
