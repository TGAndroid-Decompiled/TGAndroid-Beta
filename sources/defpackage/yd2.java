package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class yd2 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final int d;
    public final Object e;
    public final Object f;

    public yd2(int i, long j, long j2, b8 b8Var, b8 b8Var2) {
        this.a = (byte) 0;
        this.d = i;
        this.b = j;
        this.c = j2;
        this.e = b8Var;
        this.f = b8Var2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                int i2 = this.d;
                long j = this.b;
                long j2 = this.c;
                b8 b8Var = (b8) this.e;
                b8 b8Var2 = (b8) this.f;
                if (kh7.s1(i2).p2(j, j2, null)) {
                    b8Var.j(ag6.M0(2131743444, null), 2131232420, null);
                    i = lvb.x6;
                    b8Var2.setVisibility(8);
                } else {
                    b8Var.j(ag6.M0(2131748049, null), 2131232264, null);
                    int i3 = lvb.q7;
                    b8Var2.setVisibility(0);
                    if (kh7.s1(i2).q2(j, j2)) {
                        b8Var2.j(ag6.M0(2131744949, null), 2131232410, null);
                    } else {
                        b8Var2.j(ag6.M0(2131744947, null), 2131232411, null);
                    }
                    i = i3;
                }
                ee2.c(b8Var, i);
                return;
            case 1:
                sw6 sw6Var = (sw6) this.e;
                long j3 = this.b;
                long j4 = this.c;
                rd7 rd7Var = (rd7) this.f;
                int i4 = this.d;
                try {
                    TL_bots.BotInfo K0 = sw6Var.K0(j3, j4);
                    if (K0 != null) {
                        pl.e3(new xd2(sw6Var, j3, j4, K0, rd7Var, i4));
                    } else if (rd7Var != null) {
                        pl.e3(new ka6(rd7Var, (byte) 21));
                    }
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 2:
                kh7 kh7Var = (kh7) this.e;
                long j5 = this.b;
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) this.f;
                int i5 = this.d;
                long j6 = this.c;
                LongSparseIntArray longSparseIntArray = kh7Var.z0;
                lm6 lm6Var = kh7Var.e1;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) lm6Var.f(j5);
                if (chatFull != null) {
                    tL_messages_chatFull.full_chat.inviterId = chatFull.inviterId;
                }
                lm6Var.k(j5, tL_messages_chatFull.full_chat);
                long j7 = -j5;
                kh7Var.l4.N(j7);
                TLRPC.PeerNotifySettings peerNotifySettings = tL_messages_chatFull.full_chat.notify_settings;
                ew7 ew7Var = kh7Var.getNotificationsController().h0;
                ew7Var.getClass();
                if (peerNotifySettings != null) {
                    vq3 vq3Var = Utilities.e;
                    l40 l40Var = new l40(ew7Var, j7, 0L, peerNotifySettings, (byte) 12);
                    j7 = j7;
                    vq3Var.b(l40Var);
                }
                for (int i6 = 0; i6 < tL_messages_chatFull.full_chat.bot_info.size(); i6++) {
                    kh7Var.getMediaDataController().H1(j7, tL_messages_chatFull.full_chat.bot_info.get(i6));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j7);
                if (tL_messages_chatFull.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j7, 1);
                        kh7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    kh7Var.getNotificationCenter().k(46, new Object[0]);
                }
                kh7Var.r.k(j5, tL_messages_chatFull.full_chat.exported_invite);
                kh7Var.n1.remove(Long.valueOf(j5));
                kh7Var.r1.put(j5, System.currentTimeMillis());
                kh7Var.k4(tL_messages_chatFull.users, false);
                kh7Var.d4(tL_messages_chatFull.chats, false);
                if (tL_messages_chatFull.full_chat.stickerset != null) {
                    kh7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.stickerset);
                }
                if (tL_messages_chatFull.full_chat.emojiset != null) {
                    kh7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.emojiset);
                }
                kh7Var.getNotificationCenter().k(33, tL_messages_chatFull.full_chat, Integer.valueOf(i5), Boolean.FALSE, Boolean.TRUE);
                TLRPC.Dialog dialog = (TLRPC.Dialog) kh7Var.T.f(j7);
                if (dialog != null) {
                    TLRPC.ChatFull chatFull2 = tL_messages_chatFull.full_chat;
                    if ((chatFull2.flags & 2048) != 0) {
                        int i7 = dialog.folder_id;
                        int i8 = chatFull2.folder_id;
                        if (i7 != i8) {
                            dialog.folder_id = i8;
                            kh7Var.i5(null);
                            kh7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    }
                    int i9 = dialog.ttl_period;
                    int i10 = tL_messages_chatFull.full_chat.ttl_period;
                    if (i9 != i10) {
                        dialog.ttl_period = i10;
                        kh7Var.getNotificationCenter().k(3, new Object[0]);
                    }
                    boolean z = dialog.view_forum_as_messages;
                    boolean z2 = tL_messages_chatFull.full_chat.view_forum_as_messages;
                    if (z != z2) {
                        dialog.view_forum_as_messages = z2;
                        ak7 messagesStorage = kh7Var.getMessagesStorage();
                        messagesStorage.a.b(new xi7(messagesStorage, j6, tL_messages_chatFull.full_chat.view_forum_as_messages, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            default:
                ((ak7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                return;
        }
    }

    public yd2(pg0 pg0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = pg0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public yd2(kh7 kh7Var, long j, TLRPC.TL_messages_chatFull tL_messages_chatFull, int i, long j2) {
        this.a = (byte) 2;
        this.e = kh7Var;
        this.b = j;
        this.f = tL_messages_chatFull;
        this.d = i;
        this.c = j2;
    }
}
