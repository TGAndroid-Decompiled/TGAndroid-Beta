package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yjc implements xg2 {
    public final TLRPC.TL_forumTopic a;
    public final qkc b;

    public yjc(qkc qkcVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = qkcVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void dismiss() {
        this.b.finishPreviewFragment();
    }

    @Override
    public final void q() {
        int i;
        int i2;
        qkc qkcVar = this.b;
        qkcVar.finishPreviewFragment();
        pq7 messagesController = qkcVar.getMessagesController();
        long j = qkcVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        boolean s2 = messagesController.s2(-j, tL_forumTopic.id, null);
        qkcVar.getNotificationsController().G(-j, tL_forumTopic.id, !s2);
        if (d61.a(qkcVar)) {
            if (!s2) {
                i = 3;
                i2 = Integer.MAX_VALUE;
            } else {
                i = 4;
                i2 = 0;
            }
            d61.z(qkcVar, i, i2, qkcVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void r() {
        this.b.finishPreviewFragment();
        cn.h3(new y9c(this, this.a, (byte) 8), 500L);
    }

    @Override
    public final void w() {
        int i;
        qkc qkcVar = this.b;
        i = ((e) qkcVar).currentAccount;
        SharedPreferences sharedPreferences = pq7.v1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = qkcVar.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sb.append(h58.p(-j, tL_forumTopic.id, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + h58.p(-j, tL_forumTopic.id, false), z2).apply();
        qkcVar.finishPreviewFragment();
        if (d61.a(qkcVar)) {
            d61.S(z ? 1 : 0, qkcVar.getResourceProvider(), qkcVar).j();
        }
    }

    @Override
    public final void x(int i) {
        qkc qkcVar = this.b;
        long j = qkcVar.a;
        qkcVar.finishPreviewFragment();
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (i == 0) {
            if (qkcVar.getMessagesController().s2(-j, tL_forumTopic.id, null)) {
                qkcVar.getNotificationsController().G(-j, tL_forumTopic.id, false);
            }
            if (d61.a(qkcVar)) {
                d61.z(qkcVar, 4, i, qkcVar.getResourceProvider()).j();
                return;
            }
            return;
        }
        qkcVar.getNotificationsController().H(-j, i, tL_forumTopic.id);
        if (d61.a(qkcVar)) {
            d61.z(qkcVar, 5, i, qkcVar.getResourceProvider()).j();
        }
    }

    @Override
    public final void a() {
    }
}
