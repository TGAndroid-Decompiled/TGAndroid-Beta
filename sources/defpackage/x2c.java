package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class x2c implements wc2 {
    public final TLRPC.TL_forumTopic a;
    public final r3c b;

    public x2c(r3c r3cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = r3cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override
    public final void m() {
        int i;
        int i2;
        r3c r3cVar = this.b;
        r3cVar.finishPreviewFragment();
        ef7 messagesController = r3cVar.getMessagesController();
        long j = r3cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        r3cVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (e31.a(r3cVar)) {
            if (!p2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            e31.z(r3cVar, i, i2, r3cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void n() {
        this.b.finishPreviewFragment();
        hl.e3(new pcb(this, this.a, (byte) 20), 500L);
    }

    @Override
    public final void q() {
        int i;
        r3c r3cVar = this.b;
        i = ((e) r3cVar).currentAccount;
        SharedPreferences sharedPreferences = ef7.s1(i).X3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = r3cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(ls7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + ls7.p(-j, tL_forumTopic.id, false), z2).apply();
        r3cVar.finishPreviewFragment();
        if (e31.a(r3cVar)) {
            e31.S(z ? 1 : 0, r3cVar.getResourceProvider(), r3cVar).j();
        }
    }

    @Override
    public final void r(int i) {
        r3c r3cVar = this.b;
        long j = r3cVar.a;
        r3cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (r3cVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
                r3cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (e31.a(r3cVar)) {
                e31.z(r3cVar, 4, i, r3cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        r3cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (e31.a(r3cVar)) {
            e31.z(r3cVar, 5, i, r3cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void l() {
    }
}
