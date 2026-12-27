package defpackage;

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class w1e extends d6 {
    public final a2e a;

    public w1e(a2e a2eVar) {
        this.a = a2eVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        kod kodVar;
        kod kodVar2;
        int i3;
        String obj;
        int i4;
        a2e a2eVar = this.a;
        if (i == -1) {
            a2eVar.finishFragment();
            return;
        }
        String str = null;
        if (i == 1) {
            if (a2eVar.e.getText() == null) {
                obj = null;
            } else {
                obj = a2eVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) a2eVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                an.E3(a2eVar.e);
            } else if (!a2eVar.r) {
                df dfVar = new df(3, null, a2eVar.getParentActivity());
                dfVar.r(500L);
                a2eVar.r = true;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = a2eVar.getMessagesController().n1(a2eVar.a);
                tLMethod.title = obj;
                long j = a2eVar.b;
                if (j != 0) {
                    tLMethod.icon_emoji_id = j;
                    tLMethod.flags |= 8;
                }
                tLMethod.random_id = Utilities.b.nextLong();
                tLMethod.icon_color = a2eVar.I;
                tLMethod.flags |= 1;
                i4 = ((e) a2eVar).currentAccount;
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new v1e(this, obj, dfVar, (byte) 0));
            }
        } else if (i == 2) {
            if (a2eVar.e.getText() != null) {
                str = a2eVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(str)) {
                Vibrator vibrator2 = (Vibrator) a2eVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                an.E3(a2eVar.e);
                return;
            }
            if (!a2eVar.x.title.equals(str) || a2eVar.x.icon_emoji_id != a2eVar.b) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.peer = a2eVar.getMessagesController().n1(a2eVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = a2eVar.x;
                tLMethod2.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(str)) {
                    tLMethod2.title = str;
                    tLMethod2.flags |= 1;
                }
                long j2 = a2eVar.x.icon_emoji_id;
                long j3 = a2eVar.b;
                if (j2 != j3) {
                    tLMethod2.icon_emoji_id = j3;
                    tLMethod2.flags |= 2;
                }
                i2 = ((e) a2eVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new cj2((byte) 0));
            }
            if (a2eVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = a2eVar.x;
                if (tL_forumTopic2.id == 1 && (!kodVar.d.h) != tL_forumTopic2.hidden) {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.peer = a2eVar.getMessagesController().n1(a2eVar.a);
                    tLMethod3.topic_id = a2eVar.x.id;
                    tLMethod3.hidden = !a2eVar.d.d.h;
                    tLMethod3.flags |= 8;
                    i3 = ((e) a2eVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod3, new cj2((byte) 0));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = a2eVar.x;
            long j4 = a2eVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            int i6 = tL_forumTopic3.flags;
            if (i5 != 0) {
                tL_forumTopic3.flags = i6 | 1;
            } else {
                tL_forumTopic3.flags = i6 & (-2);
            }
            tL_forumTopic3.title = str;
            if (a2eVar.d != null) {
                tL_forumTopic3.hidden = !kodVar2.d.h;
            }
            u2e u2eVar = a2eVar.getMessagesController().m4;
            long j5 = a2eVar.a;
            u2eVar.getMessagesStorage().m2(j5, a2eVar.x, 35);
            u2eVar.z(-j5, true);
            a2eVar.finishFragment();
        }
    }
}
