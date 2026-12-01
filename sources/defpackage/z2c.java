package defpackage;

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.e;
public final class z2c extends d6 {
    public final d3c a;

    public z2c(d3c d3cVar) {
        this.a = d3cVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        aqb aqbVar;
        aqb aqbVar2;
        int i3;
        String obj;
        int i4;
        d3c d3cVar = this.a;
        if (i == -1) {
            d3cVar.finishFragment();
            return;
        }
        String str = null;
        if (i == 1) {
            if (d3cVar.e.getText() == null) {
                obj = null;
            } else {
                obj = d3cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) d3cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                gl.A3(d3cVar.e);
            } else if (!d3cVar.r) {
                hd hdVar = new hd(3, null, d3cVar.getParentActivity());
                hdVar.q(500L);
                d3cVar.r = true;
                TL_forum.TL_messages_createForumTopic tL_messages_createForumTopic = new TL_forum.TL_messages_createForumTopic();
                tL_messages_createForumTopic.peer = d3cVar.getMessagesController().j1(d3cVar.a);
                tL_messages_createForumTopic.title = obj;
                long j = d3cVar.b;
                if (j != 0) {
                    tL_messages_createForumTopic.icon_emoji_id = j;
                    tL_messages_createForumTopic.flags |= 8;
                }
                tL_messages_createForumTopic.random_id = Utilities.b.nextLong();
                tL_messages_createForumTopic.icon_color = d3cVar.F;
                tL_messages_createForumTopic.flags |= 1;
                i4 = ((e) d3cVar).currentAccount;
                ConnectionsManager.getInstance(i4).sendRequest(tL_messages_createForumTopic, new es8(this, obj, hdVar, (byte) 26));
            }
        } else if (i == 2) {
            if (d3cVar.e.getText() != null) {
                str = d3cVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(str)) {
                Vibrator vibrator2 = (Vibrator) d3cVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                gl.A3(d3cVar.e);
                return;
            }
            if (!d3cVar.x.title.equals(str) || d3cVar.x.icon_emoji_id != d3cVar.b) {
                TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic = new TL_forum.TL_messages_editForumTopic();
                tL_messages_editForumTopic.peer = d3cVar.getMessagesController().j1(d3cVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = d3cVar.x;
                tL_messages_editForumTopic.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(str)) {
                    tL_messages_editForumTopic.title = str;
                    tL_messages_editForumTopic.flags |= 1;
                }
                long j2 = d3cVar.x.icon_emoji_id;
                long j3 = d3cVar.b;
                if (j2 != j3) {
                    tL_messages_editForumTopic.icon_emoji_id = j3;
                    tL_messages_editForumTopic.flags |= 2;
                }
                i2 = ((e) d3cVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editForumTopic, new ag2((byte) 0));
            }
            if (d3cVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = d3cVar.x;
                if (tL_forumTopic2.id == 1 && (!aqbVar.d.h) != tL_forumTopic2.hidden) {
                    TL_forum.TL_messages_editForumTopic tL_messages_editForumTopic2 = new TL_forum.TL_messages_editForumTopic();
                    tL_messages_editForumTopic2.peer = d3cVar.getMessagesController().j1(d3cVar.a);
                    tL_messages_editForumTopic2.topic_id = d3cVar.x.id;
                    tL_messages_editForumTopic2.hidden = !d3cVar.d.d.h;
                    tL_messages_editForumTopic2.flags |= 8;
                    i3 = ((e) d3cVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_editForumTopic2, new ag2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = d3cVar.x;
            long j4 = d3cVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            int i6 = tL_forumTopic3.flags;
            if (i5 != 0) {
                tL_forumTopic3.flags = i6 | 1;
            } else {
                tL_forumTopic3.flags = i6 & (-2);
            }
            tL_forumTopic3.title = str;
            if (d3cVar.d != null) {
                tL_forumTopic3.hidden = !aqbVar2.d.h;
            }
            x3c x3cVar = d3cVar.getMessagesController().h4;
            long j5 = d3cVar.a;
            x3cVar.getMessagesStorage().h2(j5, d3cVar.x, 35);
            x3cVar.y(-j5, true);
            d3cVar.finishFragment();
        }
    }
}
