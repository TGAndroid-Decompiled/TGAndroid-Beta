package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class y4c implements de2 {
    public final TLRPC.TL_forumTopic a;
    public final r5c b;

    public y4c(r5c r5cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = r5cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override
    public final void j() {
        int i;
        int i2;
        r5c r5cVar = this.b;
        r5cVar.finishPreviewFragment();
        zg7 messagesController = r5cVar.getMessagesController();
        long j = r5cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean p2 = messagesController.p2(-j, tL_forumTopic.id, null);
        r5cVar.getNotificationsController().G(-j, tL_forumTopic.id, !p2);
        if (b41.a(r5cVar)) {
            if (!p2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            b41.z(r5cVar, i, i2, r5cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void p() {
        this.b.finishPreviewFragment();
        ol.e3(new ieb(this, this.a, (byte) 21), 500L);
    }

    @Override
    public final void q() {
        int i;
        r5c r5cVar = this.b;
        i = ((e) r5cVar).currentAccount;
        SharedPreferences sharedPreferences = zg7.s1(i).X3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = r5cVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(fu7.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + fu7.p(-j, tL_forumTopic.id, false), z2).apply();
        r5cVar.finishPreviewFragment();
        if (b41.a(r5cVar)) {
            b41.S(z ? 1 : 0, r5cVar.getResourceProvider(), r5cVar).j();
        }
    }

    @Override
    public final void s(int i) {
        r5c r5cVar = this.b;
        long j = r5cVar.a;
        r5cVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (r5cVar.getMessagesController().p2(-j, tL_forumTopic.id, null)) {
                r5cVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (b41.a(r5cVar)) {
                b41.z(r5cVar, 4, i, r5cVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        r5cVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (b41.a(r5cVar)) {
            b41.z(r5cVar, 5, i, r5cVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void i() {
    }
}
