package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yn3 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final r28 e;
    public final TLObject f;
    public final TLObject h;

    public yn3(eq3 eq3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = eq3Var;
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
        r28 r28Var = this.e;
        switch (b) {
            case 0:
                eq3 eq3Var = (eq3) r28Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat != null) {
                    if (fh2.r0(chat)) {
                        eq3Var.getMessagesController().V(0, j, z);
                    } else {
                        eq3Var.getMessagesController().f0(-j, eq3Var.getMessagesController().b2(Long.valueOf(eq3Var.getUserConfig().e())), null, z, z);
                    }
                } else {
                    eq3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        eq3Var.getMessagesController().u(user.id);
                    }
                }
                eq3Var.getMessagesController().H(eq3Var.b3);
                return;
            default:
                uub uubVar = (uub) r28Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    cn6.Q = cn6.g(uubVar.b, uubVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                pub pubVar = uubVar.J;
                if (pubVar != null) {
                    pubVar.f(false);
                }
                uubVar.J = null;
                uubVar.N = false;
                RectF rectF = uubVar.L;
                Point point = cn.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                uubVar.K = cn.M(8.0f);
                uubVar.p(true);
                e T = LaunchActivity.T();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                T.getOrCreateStoryViewer().J(uubVar.b, storyItem, null);
                v28.f(uubVar.c).k(178, Long.valueOf(inputGroupCall.id));
                return;
        }
    }

    public yn3(uub uubVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = uubVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
