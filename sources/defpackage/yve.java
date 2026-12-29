package defpackage;

import android.os.Vibrator;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yve extends c6 {
    public final cwe a;

    public yve(cwe cweVar) {
        this.a = cweVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        sie sieVar;
        sie sieVar2;
        int i3;
        String obj;
        int i4;
        cwe cweVar = this.a;
        if (i == -1) {
            cweVar.finishFragment();
            return;
        }
        String str = null;
        if (i == 1) {
            if (cweVar.e.getText() == null) {
                obj = null;
            } else {
                obj = cweVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(obj)) {
                Vibrator vibrator = (Vibrator) cweVar.getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                nm.E3(cweVar.e);
            } else if (!cweVar.r) {
                ze zeVar = new ze(3, null, cweVar.getParentActivity());
                zeVar.r(500L);
                cweVar.r = true;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = cweVar.getMessagesController().n1(cweVar.a);
                tLMethod.title = obj;
                long j = cweVar.b;
                if (j != 0) {
                    tLMethod.icon_emoji_id = j;
                    tLMethod.flags |= 8;
                }
                tLMethod.random_id = Utilities.b.nextLong();
                tLMethod.icon_color = cweVar.I;
                tLMethod.flags |= 1;
                i4 = ((e) cweVar).currentAccount;
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new xve(this, obj, zeVar, (byte) 0));
            }
        } else if (i == 2) {
            if (cweVar.e.getText() != null) {
                str = cweVar.e.getText().toString();
            }
            if (TextUtils.isEmpty(str)) {
                Vibrator vibrator2 = (Vibrator) cweVar.getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                nm.E3(cweVar.e);
                return;
            }
            if (!cweVar.x.title.equals(str) || cweVar.x.icon_emoji_id != cweVar.b) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.peer = cweVar.getMessagesController().n1(cweVar.a);
                TLRPC.TL_forumTopic tL_forumTopic = cweVar.x;
                tLMethod2.topic_id = tL_forumTopic.id;
                if (!tL_forumTopic.title.equals(str)) {
                    tLMethod2.title = str;
                    tLMethod2.flags |= 1;
                }
                long j2 = cweVar.x.icon_emoji_id;
                long j3 = cweVar.b;
                if (j2 != j3) {
                    tLMethod2.icon_emoji_id = j3;
                    tLMethod2.flags |= 2;
                }
                i2 = ((e) cweVar).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new bg1((byte) 2));
            }
            if (cweVar.d != null) {
                TLRPC.TL_forumTopic tL_forumTopic2 = cweVar.x;
                if (tL_forumTopic2.id == 1 && (!sieVar.d.h) != tL_forumTopic2.hidden) {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.peer = cweVar.getMessagesController().n1(cweVar.a);
                    tLMethod3.topic_id = cweVar.x.id;
                    tLMethod3.hidden = !cweVar.d.d.h;
                    tLMethod3.flags |= 8;
                    i3 = ((e) cweVar).currentAccount;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod3, new bg1((byte) 2));
                }
            }
            TLRPC.TL_forumTopic tL_forumTopic3 = cweVar.x;
            long j4 = cweVar.b;
            tL_forumTopic3.icon_emoji_id = j4;
            int i5 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            int i6 = tL_forumTopic3.flags;
            if (i5 != 0) {
                tL_forumTopic3.flags = i6 | 1;
            } else {
                tL_forumTopic3.flags = i6 & (-2);
            }
            tL_forumTopic3.title = str;
            if (cweVar.d != null) {
                tL_forumTopic3.hidden = !sieVar2.d.h;
            }
            wwe wweVar = cweVar.getMessagesController().m4;
            long j5 = cweVar.a;
            wweVar.getMessagesStorage().n2(j5, cweVar.x, 35);
            wweVar.z(-j5, true);
            cweVar.finishFragment();
        }
    }
}
