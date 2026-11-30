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
public final class zr6 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public zr6(long j, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, ConferenceCall conferenceCall, TLObject tLObject, TLRPC.TL_error tL_error, TL_phone.getGroupCallChainBlocks getgroupcallchainblocks) {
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
        qu6 qu6Var;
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
                qu6 qu6Var2 = (qu6) obj6;
                nwb nwbVar = (nwb) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ik6 ik6Var = (ik6) obj2;
                Runnable runnable2 = (Runnable) obj;
                nwb.a((mwb) obj5);
                mwb d = nwb.d(nwbVar, "loadReplyMessagesForMessages: (encrypted) loading those messages from storage");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase = qu6Var2.getMessagesStorage().b;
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
                                TLdeserialize.readAttachPath(byteBufferValue, qu6Var2.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.id = queryFinalized.intValue(1);
                                TLdeserialize.date = queryFinalized.intValue(2);
                                TLdeserialize.dialog_id = j2;
                                long longValue = queryFinalized.longValue(3);
                                ArrayList arrayList3 = (ArrayList) ik6Var.f(longValue);
                                ik6Var.l(longValue);
                                if (arrayList3 != null) {
                                    z = false;
                                    a77 a77Var = new a77(qu6Var2.currentAccount, TLdeserialize, false, false);
                                    arrayList2.add(a77Var);
                                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                        a77 a77Var2 = (a77) arrayList3.get(i3);
                                        a77Var2.C = a77Var;
                                        a77Var2.m();
                                        a77Var2.k.reply_to = new TLRPC.TL_messageReplyHeader();
                                        TLRPC.MessageReplyHeader messageReplyHeader = a77Var2.k.reply_to;
                                        messageReplyHeader.flags |= 16;
                                        messageReplyHeader.reply_to_msg_id = a77Var.L1();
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
                            if (ik6Var.m() != 0) {
                                int i5 = i4;
                                while (i5 < ik6Var.m()) {
                                    ArrayList arrayList4 = (ArrayList) ik6Var.n(i5);
                                    int i6 = i4;
                                    while (i6 < arrayList4.size()) {
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = ((a77) arrayList4.get(i6)).k.reply_to;
                                        if (messageReplyHeader2 != null) {
                                            qu6Var = qu6Var2;
                                            messageReplyHeader2.reply_to_random_id = 0L;
                                        } else {
                                            qu6Var = qu6Var2;
                                        }
                                        i6++;
                                        qu6Var2 = qu6Var;
                                    }
                                    i5++;
                                    i4 = 0;
                                }
                            }
                            nwb.a(d);
                            hl.d3(new lc7(qu6Var2, nwb.d(nwbVar, "loadReplyMessagesForMessages (encrypted) runOnUIThread: posting notification"), j2, arrayList2, (byte) 14));
                            if (runnable3 != null) {
                                runnable3.run();
                                return;
                            }
                            return;
                        }
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 1:
                ((ConferenceCall) obj6).lambda$poll$7((TL_phone.getGroupCallChainBlocks) obj5, this.b, (TLObject) obj4, (TLRPC.TL_error) obj3, (AtomicBoolean) obj2, (AtomicInteger) obj);
                return;
            case 2:
                ev5 ev5Var = (ev5) obj6;
                ((id) obj5).b(400L);
                ev5.H0((Context) obj4, ev5Var.a, -j, ((TLRPC.TL_chatInviteExported) obj3).subscription_pricing, (TLRPC.TL_chatInviteImporter) obj2, (TLRPC.ChannelParticipant) obj, ev5Var.J0);
                return;
            case 3:
                cv1 cv1Var = (cv1) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) obj3;
                String str = (String) obj2;
                TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) obj;
                if (((TLRPC.TL_error) obj6) == null) {
                    TLRPC.User X1 = cv1Var.getMessagesController().X1(Long.valueOf(cv1Var.getUserConfig().e()));
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    ArrayList<TLRPC.PhotoSize> arrayList5 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize x = zc4.x(arrayList5, 150, false, null, false);
                    TLRPC.PhotoSize x2 = zc4.x(arrayList5, 800, false, null, false);
                    if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                        y = null;
                    } else {
                        y = zc4.y(1000, tL_photos_photo.photo.video_sizes);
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
                        zc4.H(cv1Var.getCurrentAccount());
                        File K = zc4.K(x, null, true, true);
                        zc4.H(cv1Var.getCurrentAccount());
                        zc4.K(fileLocationArr[0], null, true, true).renameTo(K);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocationArr[0].volume_id);
                        sb.append("_");
                        String k = jl9.k(sb, fileLocationArr[0].local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        String k2 = jl9.k(sb2, x.location.local_id, "@50_50");
                        z2 = true;
                        lp5.z().O(k, k2, mp5.m(cv1Var.getCurrentAccount(), 1, X1));
                    } else {
                        z2 = true;
                    }
                    if (y != null && str != null) {
                        zc4.H(cv1Var.getCurrentAccount());
                        new File(str).renameTo(zc4.K(y, "mp4", z2, z2));
                    } else if (x2 != null && fileLocationArr2[0] != null) {
                        zc4.H(cv1Var.getCurrentAccount());
                        File K2 = zc4.K(x2, null, true, true);
                        zc4.H(cv1Var.getCurrentAccount());
                        zc4.K(fileLocationArr2[0], null, true, true).renameTo(K2);
                    }
                    cv1Var.getMessagesController().U0(X1.id);
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(X1);
                    cv1Var.getMessagesStorage().n1(arrayList6, null, false, true);
                    TLRPC.UserFull Y1 = cv1Var.getMessagesController().Y1(j);
                    Y1.profile_photo = tL_photos_photo.photo;
                    cv1Var.getMessagesStorage().l2(Y1, false);
                    e31.b0(cv1Var).V(Collections.singletonList(X1), hl.T2(xd6.M0(2131754204, null)), hl.O2(xd6.M0(2131754205, null), -1, 0, new xn0(j, cv1Var), null), null).j();
                    return;
                }
                return;
            case 4:
                Activity activity = (Activity) obj5;
                trb trbVar = (trb) obj4;
                ef9 ef9Var = new ef9(activity, trbVar, this.b, (byte[]) obj3);
                ef9Var.J0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj6);
                ef9Var.u1 = new a3d((cv1) obj2, activity, trbVar, (a77) obj, (byte) 13);
                ef9Var.show();
                return;
            case 5:
                p2c p2cVar = (p2c) obj6;
                TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) obj5;
                ArrayList arrayList7 = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj4;
                n30 n30Var = (n30) obj;
                p2cVar.getMessagesController().j4(tL_messages_savedDialogs.users, false);
                p2cVar.getMessagesController().c4(tL_messages_savedDialogs.chats, false);
                long j3 = this.b;
                p2cVar.u(j3, arrayList7, (ik6) obj2, false, 2, -1);
                long j4 = -j3;
                p2cVar.getMessagesStorage().D1(p2cVar.getConnectionsManager().getCurrentTime(), j4, (List) p2cVar.a.f(j3), true);
                p2cVar.getMessagesStorage().k1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 0, 0L);
                int size = arrayList7.size();
                while (i2 < size) {
                    Object obj7 = arrayList7.get(i2);
                    i2++;
                    hashSet.remove(Long.valueOf(ig3.n(((TLRPC.TL_forumTopic) obj7).from_id)));
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    long longValue2 = ((Long) it.next()).longValue();
                    uh7 messagesStorage = p2cVar.getMessagesStorage();
                    long j5 = j4;
                    j4 = j5;
                    messagesStorage.a.c(new ig7(messagesStorage, j5, longValue2, (byte) 2));
                    p2cVar.s(j3, longValue2);
                }
                if (n30Var != null) {
                    n30Var.run();
                    return;
                }
                return;
            default:
                final j5c j5cVar = (j5c) obj6;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) obj5;
                a8 a8Var = (a8) obj4;
                final jw5 jw5Var = (jw5) obj3;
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
                a8Var.setText(xd6.M0(i, null));
                final long j6 = this.b;
                a8Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        j5c j5cVar2 = j5c.this;
                        int i7 = j5cVar2.e;
                        jw5Var.v();
                        boolean z4 = z3;
                        TLRPC.User user2 = user;
                        if (!z4) {
                            ef7.s1(i7).e0(j6, user2, null, false, false);
                            return;
                        }
                        TLRPC.TL_channels_editBanned tL_channels_editBanned = new TLRPC.TL_channels_editBanned();
                        tL_channels_editBanned.participant = ef7.n1(user2);
                        tL_channels_editBanned.channel = ef7.i1(chat);
                        tL_channels_editBanned.banned_rights = new TLRPC.TL_chatBannedRights();
                        ConnectionsManager.getInstance(i7).sendRequest(tL_channels_editBanned, new pt9(j5cVar2, (byte) 16));
                    }
                });
                return;
        }
    }

    public zr6(p2c p2cVar, TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs, long j, ArrayList arrayList, ik6 ik6Var, HashSet hashSet, n30 n30Var) {
        this.a = (byte) 5;
        this.c = p2cVar;
        this.d = tL_messages_savedDialogs;
        this.b = j;
        this.f = arrayList;
        this.h = ik6Var;
        this.e = hashSet;
        this.n = n30Var;
    }

    public zr6(Object obj, Object obj2, Object obj3, long j, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public zr6(Object obj, Object obj2, Object obj3, Object obj4, long j, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = j;
        this.h = obj5;
        this.n = obj6;
    }

    public zr6(TLRPC.TL_error tL_error, cv1 cv1Var, TLObject tLObject, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 3;
        this.c = tL_error;
        this.d = cv1Var;
        this.e = tLObject;
        this.f = fileLocationArr;
        this.h = str;
        this.n = fileLocationArr2;
        this.b = j;
    }
}
