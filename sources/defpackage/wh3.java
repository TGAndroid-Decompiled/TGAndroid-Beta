package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class wh3 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final ap7 e;
    public final TLObject f;
    public final TLObject h;

    public wh3(dk3 dk3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = dk3Var;
        this.f = chat;
        this.c = j;
        this.b = z;
        this.h = user;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.h;
        TLObject tLObject2 = this.f;
        ap7 ap7Var = this.e;
        switch (b) {
            case 0:
                dk3 dk3Var = (dk3) ap7Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat != null) {
                    if (fd2.r0(chat)) {
                        dk3Var.getMessagesController().V(0, j, z);
                    } else {
                        dk3Var.getMessagesController().e0(-j, dk3Var.getMessagesController().X1(Long.valueOf(dk3Var.getUserConfig().e())), null, z, z);
                    }
                } else {
                    dk3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        dk3Var.getMessagesController().u(user.id);
                    }
                }
                dk3Var.getMessagesController().H(dk3Var.Y2);
                return;
            default:
                jeb jebVar = (jeb) ap7Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    ab6.N = ab6.g(jebVar.b, jebVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                eeb eebVar = jebVar.G;
                if (eebVar != null) {
                    eebVar.f(false);
                }
                jebVar.G = null;
                jebVar.K = false;
                RectF rectF = jebVar.I;
                Point point = gl.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                jebVar.H = gl.M(8.0f);
                jebVar.p(true);
                e S = LaunchActivity.S();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                S.getOrCreateStoryViewer().J(jebVar.b, storyItem, null);
                ep7.f(jebVar.c).k(177, Long.valueOf(inputGroupCall.id));
                return;
        }
    }

    public wh3(jeb jebVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = jebVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
