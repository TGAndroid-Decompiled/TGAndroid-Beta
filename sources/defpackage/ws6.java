package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class ws6 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ws6(long j, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, ConferenceCall conferenceCall, TLObject tLObject, TLRPC.TL_error tL_error, TL_phone.getGroupCallChainBlocks getgroupcallchainblocks) {
        this.a = (byte) 1;
        this.c = conferenceCall;
        this.d = getgroupcallchainblocks;
        this.b = j;
        this.e = tLObject;
        this.f = tL_error;
        this.h = atomicBoolean;
        this.n = atomicInteger;
    }

    @Override
    public final void run() {
        nv6 nv6Var;
        boolean z;
        Runnable runnable;
        TLRPC.VideoSize y;
        boolean z2;
        final boolean z3;
        int i;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        byte b = this.a;
        long j = this.b;
        int i2 = 0;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                nv6 nv6Var2 = (nv6) obj6;
                qxb qxbVar = (qxb) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                fl6 fl6Var = (fl6) obj2;
                Runnable runnable2 = (Runnable) obj;
                qxb.a((pxb) obj5);
                pxb d = qxb.d(qxbVar, "loadReplyMessagesForMessages: (encrypted) loading those messages from storage");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase = nv6Var2.getMessagesStorage().b;
                    Locale locale = Locale.US;
                    ?? r6 = 0;
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT m.data, m.mid, m.date, r.random_id FROM randoms_v2 as r INNER JOIN messages_v2 as m ON r.mid = m.mid AND r.uid = m.uid WHERE r.random_id IN(" + TextUtils.join(",", arrayList) + ")", new Object[0]);
                    while (true) {
                        boolean next = queryFinalized.next();
                        long j2 = this.b;
                        if (next) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(r6);
                            if (byteBufferValue != null) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r6), r6);
                                runnable = runnable2;
                                TLdeserialize.readAttachPath(byteBufferValue, nv6Var2.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.id = queryFinalized.intValue(1);
                                TLdeserialize.date = queryFinalized.intValue(2);
                                TLdeserialize.dialog_id = j2;
                                long longValue = queryFinalized.longValue(3);
                                ArrayList arrayList3 = (ArrayList) fl6Var.f(longValue);
                                fl6Var.l(longValue);
                                if (arrayList3 != null) {
                                    z = false;
                                    z77 z77Var = new z77(nv6Var2.currentAccount, TLdeserialize, false, false);
                                    arrayList2.add(z77Var);
                                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                        z77 z77Var2 = (z77) arrayList3.get(i3);
                                        z77Var2.C = z77Var;
                                        z77Var2.m();
                                        z77Var2.k.reply_to = new TLRPC.TL_messageReplyHeader();
                                        TLRPC.MessageReplyHeader messageReplyHeader = z77Var2.k.reply_to;
                                        messageReplyHeader.flags |= 16;
                                        messageReplyHeader.reply_to_msg_id = z77Var.L1();
                                    }
                                } else {
                                    z = false;
                                }
                            } else {
                                z = r6;
                                runnable = runnable2;
                            }
                            runnable2 = runnable;
                            r6 = z;
                        } else {
                            int i4 = r6;
                            Runnable runnable3 = runnable2;
                            queryFinalized.dispose();
                            if (fl6Var.m() != 0) {
                                int i5 = i4;
                                while (i5 < fl6Var.m()) {
                                    ArrayList arrayList4 = (ArrayList) fl6Var.n(i5);
                                    int i6 = i4;
                                    while (i6 < arrayList4.size()) {
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = ((z77) arrayList4.get(i6)).k.reply_to;
                                        if (messageReplyHeader2 != null) {
                                            nv6Var = nv6Var2;
                                            messageReplyHeader2.reply_to_random_id = 0L;
                                        } else {
                                            nv6Var = nv6Var2;
                                        }
                                        i6++;
                                        nv6Var2 = nv6Var;
                                    }
                                    i5++;
                                    i4 = 0;
                                }
                            }
                            qxb.a(d);
                            gl.d3(new md7(nv6Var2, qxb.d(qxbVar, "loadReplyMessagesForMessages (encrypted) runOnUIThread: posting notification"), j2, arrayList2, (byte) 14));
                            if (runnable3 != null) {
                                runnable3.run();
                                return;
                            }
                            return;
                        }
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 1:
                ((ConferenceCall) obj6).lambda$poll$7((TL_phone.getGroupCallChainBlocks) obj5, this.b, (TLObject) obj4, (TLRPC.TL_error) obj3, (AtomicBoolean) obj2, (AtomicInteger) obj);
                return;
            case 2:
                cw5 cw5Var = (cw5) obj6;
                ((hd) obj5).b(400L);
                cw5.B0((Context) obj4, cw5Var.a, -j, ((TLRPC.TL_chatInviteExported) obj3).subscription_pricing, (TLRPC.TL_chatInviteImporter) obj2, (TLRPC.ChannelParticipant) obj, cw5Var.H0);
                return;
            case 3:
                ov1 ov1Var = (ov1) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) obj3;
                String str = (String) obj2;
                TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) obj;
                if (((TLRPC.TL_error) obj6) == null) {
                    TLRPC.User X1 = ov1Var.getMessagesController().X1(Long.valueOf(ov1Var.getUserConfig().e()));
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    ArrayList<TLRPC.PhotoSize> arrayList5 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize x = ud4.x(arrayList5, 150, false, null, false);
                    TLRPC.PhotoSize x2 = ud4.x(arrayList5, 800, false, null, false);
                    if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                        y = null;
                    } else {
                        y = ud4.y(1000, tL_photos_photo.photo.video_sizes);
                    }
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    X1.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                    if (x != null) {
                        tL_userProfilePhoto.photo_small = x.location;
                    }
                    if (x2 != null) {
                        tL_userProfilePhoto.photo_big = x2.location;
                    }
                    if (x != null && fileLocationArr[0] != null) {
                        ud4.H(ov1Var.getCurrentAccount());
                        File L = ud4.L(x, null, true, true);
                        ud4.H(ov1Var.getCurrentAccount());
                        ud4.L(fileLocationArr[0], null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocationArr[0].volume_id);
                        sb.append("_");
                        String k = jm9.k(sb, fileLocationArr[0].local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        String k2 = jm9.k(sb2, x.location.local_id, "@50_50");
                        z2 = true;
                        hq5.z().O(k, k2, iq5.m(ov1Var.getCurrentAccount(), 1, X1));
                    } else {
                        z2 = true;
                    }
                    if (y != null && str != null) {
                        ud4.H(ov1Var.getCurrentAccount());
                        new File(str).renameTo(ud4.L(y, "mp4", z2, z2));
                    } else if (x2 != null && fileLocationArr2[0] != null) {
                        ud4.H(ov1Var.getCurrentAccount());
                        File L2 = ud4.L(x2, null, true, true);
                        ud4.H(ov1Var.getCurrentAccount());
                        ud4.L(fileLocationArr2[0], null, true, true).renameTo(L2);
                    }
                    ov1Var.getMessagesController().U0(X1.id);
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(X1);
                    ov1Var.getMessagesStorage().n1(arrayList6, null, false, true);
                    TLRPC.UserFull Y1 = ov1Var.getMessagesController().Y1(j);
                    Y1.profile_photo = tL_photos_photo.photo;
                    ov1Var.getMessagesStorage().l2(Y1, false);
                    p31.b0(ov1Var).V(Collections.singletonList(X1), gl.T2(ue6.M0(2131754204, null)), gl.O2(ue6.M0(2131754205, null), -1, 0, new io0(j, ov1Var), null), null).j();
                    return;
                }
                return;
            case 4:
                Activity activity = (Activity) obj5;
                vsb vsbVar = (vsb) obj4;
                fg9 fg9Var = new fg9(activity, vsbVar, this.b, (byte[]) obj3);
                fg9Var.D0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj6);
                fg9Var.q1 = new a4d((ov1) obj2, activity, vsbVar, (z77) obj, (byte) 13);
                fg9Var.show();
                return;
            case 5:
                s3c s3cVar = (s3c) obj6;
                TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) obj5;
                ArrayList arrayList7 = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj4;
                x30 x30Var = (x30) obj;
                s3cVar.getMessagesController().j4(tL_messages_savedDialogs.users, false);
                s3cVar.getMessagesController().c4(tL_messages_savedDialogs.chats, false);
                long j3 = this.b;
                s3cVar.u(j3, arrayList7, (fl6) obj2, false, 2, -1);
                long j4 = -j3;
                s3cVar.getMessagesStorage().D1(s3cVar.getConnectionsManager().getCurrentTime(), j4, (List) s3cVar.a.f(j3), true);
                s3cVar.getMessagesStorage().k1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 0, 0L);
                int size = arrayList7.size();
                while (i2 < size) {
                    Object obj7 = arrayList7.get(i2);
                    i2++;
                    hashSet.remove(Long.valueOf(bh3.n(((TLRPC.TL_forumTopic) obj7).from_id)));
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    long longValue2 = ((Long) it.next()).longValue();
                    ui7 messagesStorage = s3cVar.getMessagesStorage();
                    long j5 = j4;
                    j4 = j5;
                    messagesStorage.a.c(new jh7(messagesStorage, j5, longValue2, (byte) 2));
                    s3cVar.s(j3, longValue2);
                }
                if (x30Var != null) {
                    x30Var.run();
                    return;
                }
                return;
            default:
                final l6c l6cVar = (l6c) obj6;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) obj5;
                a8 a8Var = (a8) obj4;
                final hx5 hx5Var = (hx5) obj3;
                final TLRPC.User user = (TLRPC.User) obj2;
                final TLRPC.Chat chat = (TLRPC.Chat) obj;
                if ((channelParticipant instanceof TLRPC.TL_channelParticipantBanned) && (tL_chatBannedRights = channelParticipant.banned_rights) != null && tL_chatBannedRights.view_messages) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                a8Var.setVisibility(0);
                if (z3) {
                    i = 2131743559;
                } else {
                    i = 2131753711;
                }
                a8Var.setText(ue6.M0(i, null));
                final long j6 = this.b;
                a8Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        l6c l6cVar2 = l6c.this;
                        int i7 = l6cVar2.e;
                        hx5Var.v();
                        boolean z4 = z3;
                        TLRPC.User user2 = user;
                        if (!z4) {
                            fg7.s1(i7).e0(j6, user2, null, false, false);
                            return;
                        }
                        TLRPC.TL_channels_editBanned tL_channels_editBanned = new TLRPC.TL_channels_editBanned();
                        tL_channels_editBanned.participant = fg7.n1(user2);
                        tL_channels_editBanned.channel = fg7.i1(chat);
                        tL_channels_editBanned.banned_rights = new TLRPC.TL_chatBannedRights();
                        ConnectionsManager.getInstance(i7).sendRequest(tL_channels_editBanned, new ou9(l6cVar2, (byte) 16));
                    }
                });
                return;
        }
    }

    public ws6(s3c s3cVar, TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs, long j, ArrayList arrayList, fl6 fl6Var, HashSet hashSet, x30 x30Var) {
        this.a = (byte) 5;
        this.c = s3cVar;
        this.d = tL_messages_savedDialogs;
        this.b = j;
        this.f = arrayList;
        this.h = fl6Var;
        this.e = hashSet;
        this.n = x30Var;
    }

    public ws6(Object obj, Object obj2, Object obj3, long j, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public ws6(Object obj, Object obj2, Object obj3, Object obj4, long j, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = j;
        this.h = obj5;
        this.n = obj6;
    }

    public ws6(TLRPC.TL_error tL_error, ov1 ov1Var, TLObject tLObject, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 3;
        this.c = tL_error;
        this.d = ov1Var;
        this.e = tLObject;
        this.f = fileLocationArr;
        this.h = str;
        this.n = fileLocationArr2;
        this.b = j;
    }
}
