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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class w27 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public w27(long j, bgd bgdVar, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, ConferenceCall conferenceCall, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.c = conferenceCall;
        this.d = bgdVar;
        this.b = j;
        this.e = tLObject;
        this.f = tL_error;
        this.h = atomicBoolean;
        this.n = atomicInteger;
    }

    @Override
    public final void run() {
        q57 q57Var;
        boolean z;
        Runnable runnable;
        TLRPC.VideoSize z2;
        boolean z3;
        final boolean z4;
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
                q57 q57Var2 = (q57) obj6;
                uwd uwdVar = (uwd) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                fv6 fv6Var = (fv6) obj2;
                Runnable runnable2 = (Runnable) obj;
                uwd.a((twd) obj5);
                twd d = uwd.d(uwdVar, "loadReplyMessagesForMessages: (encrypted) loading those messages from storage");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase = q57Var2.getMessagesStorage().b;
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
                                TLdeserialize.readAttachPath(byteBufferValue, q57Var2.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.id = queryFinalized.intValue(1);
                                TLdeserialize.date = queryFinalized.intValue(2);
                                TLdeserialize.dialog_id = j2;
                                long longValue = queryFinalized.longValue(3);
                                ArrayList arrayList3 = (ArrayList) fv6Var.f(longValue);
                                fv6Var.l(longValue);
                                if (arrayList3 != null) {
                                    z = false;
                                    vh7 vh7Var = new vh7(q57Var2.currentAccount, TLdeserialize, false, false);
                                    arrayList2.add(vh7Var);
                                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                        vh7 vh7Var2 = (vh7) arrayList3.get(i3);
                                        vh7Var2.C = vh7Var;
                                        vh7Var2.m();
                                        vh7Var2.k.reply_to = new TLRPC.TL_messageReplyHeader();
                                        TLRPC.MessageReplyHeader messageReplyHeader = vh7Var2.k.reply_to;
                                        messageReplyHeader.flags |= 16;
                                        messageReplyHeader.reply_to_msg_id = vh7Var.P1();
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
                            if (fv6Var.m() != 0) {
                                int i5 = i4;
                                while (i5 < fv6Var.m()) {
                                    ArrayList arrayList4 = (ArrayList) fv6Var.n(i5);
                                    int i6 = i4;
                                    while (i6 < arrayList4.size()) {
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = ((vh7) arrayList4.get(i6)).k.reply_to;
                                        if (messageReplyHeader2 != null) {
                                            q57Var = q57Var2;
                                            messageReplyHeader2.reply_to_random_id = 0L;
                                        } else {
                                            q57Var = q57Var2;
                                        }
                                        i6++;
                                        q57Var2 = q57Var;
                                    }
                                    i5++;
                                    i4 = 0;
                                }
                            }
                            uwd.a(d);
                            an.h3(new sn7(q57Var2, uwd.d(uwdVar, "loadReplyMessagesForMessages (encrypted) runOnUIThread: posting notification"), j2, arrayList2, (byte) 14));
                            if (runnable3 != null) {
                                runnable3.run();
                                return;
                            }
                            return;
                        }
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 1:
                ((ConferenceCall) obj6).lambda$poll$7((bgd) obj5, this.b, (TLObject) obj4, (TLRPC.TL_error) obj3, (AtomicBoolean) obj2, (AtomicInteger) obj);
                return;
            case 2:
                s56 s56Var = (s56) obj6;
                ((df) obj5).b(400L);
                s56.C0((Context) obj4, s56Var.a, -j, ((TLRPC.TL_chatInviteExported) obj3).subscription_pricing, (TLRPC.TL_chatInviteImporter) obj2, (TLRPC.ChannelParticipant) obj, s56Var.K0);
                return;
            case 3:
                rx1 rx1Var = (rx1) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) obj3;
                String str = (String) obj2;
                TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) obj;
                if (((TLRPC.TL_error) obj6) == null) {
                    TLRPC.User b2 = rx1Var.getMessagesController().b2(Long.valueOf(rx1Var.getUserConfig().e()));
                    lpc lpcVar = (lpc) tLObject;
                    ArrayList<TLRPC.PhotoSize> arrayList5 = lpcVar.photo.sizes;
                    TLRPC.PhotoSize y = hk4.y(arrayList5, 150, false, null, false);
                    TLRPC.PhotoSize y2 = hk4.y(arrayList5, 800, false, null, false);
                    if (lpcVar.photo.video_sizes.isEmpty()) {
                        z2 = null;
                    } else {
                        z2 = hk4.z(1000, lpcVar.photo.video_sizes);
                    }
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    b2.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_id = lpcVar.photo.id;
                    if (y != null) {
                        tL_userProfilePhoto.photo_small = y.location;
                    }
                    if (y2 != null) {
                        tL_userProfilePhoto.photo_big = y2.location;
                    }
                    if (y != null && fileLocationArr[0] != null) {
                        hk4.I(rx1Var.getCurrentAccount());
                        File M = hk4.M(y, null, true, true);
                        hk4.I(rx1Var.getCurrentAccount());
                        hk4.M(fileLocationArr[0], null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocationArr[0].volume_id);
                        sb.append("_");
                        String j3 = ayb.j(sb, fileLocationArr[0].local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        String j4 = ayb.j(sb2, y.location.local_id, "@50_50");
                        z3 = true;
                        nz5.z().P(j3, j4, oz5.m(rx1Var.getCurrentAccount(), 1, b2));
                    } else {
                        z3 = true;
                    }
                    if (z2 != null && str != null) {
                        hk4.I(rx1Var.getCurrentAccount());
                        new File(str).renameTo(hk4.M(z2, "mp4", z3, z3));
                    } else if (y2 != null && fileLocationArr2[0] != null) {
                        hk4.I(rx1Var.getCurrentAccount());
                        File M2 = hk4.M(y2, null, true, true);
                        hk4.I(rx1Var.getCurrentAccount());
                        hk4.M(fileLocationArr2[0], null, true, true).renameTo(M2);
                    }
                    rx1Var.getMessagesController().W0(b2.id);
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(b2);
                    rx1Var.getMessagesStorage().r1(arrayList6, null, false, true);
                    TLRPC.UserFull c2 = rx1Var.getMessagesController().c2(j);
                    c2.profile_photo = lpcVar.photo;
                    rx1Var.getMessagesStorage().q2(c2, false);
                    x51.b0(rx1Var).V(Collections.singletonList(b2), an.X2(qo6.M0(2131754172, null)), an.S2(qo6.M0(2131754173, null), -1, 0, new sq0(j, rx1Var), null), null).j();
                    return;
                }
                return;
            case 4:
                Activity activity = (Activity) obj5;
                krd krdVar = (krd) obj4;
                zs9 zs9Var = new zs9(activity, krdVar, this.b, (byte[]) obj3);
                zs9Var.F0((tic) obj6);
                zs9Var.t1 = new ira((rx1) obj2, activity, krdVar, (vh7) obj, false, (byte) 15);
                zs9Var.show();
                return;
            case 5:
                u2e u2eVar = (u2e) obj6;
                anc ancVar = (anc) obj5;
                ArrayList arrayList7 = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj4;
                e60 e60Var = (e60) obj;
                u2eVar.getMessagesController().q4(ancVar.users, false);
                u2eVar.getMessagesController().j4(ancVar.chats, false);
                long j5 = this.b;
                u2eVar.v(j5, arrayList7, (fv6) obj2, false, 2, -1);
                long j6 = -j5;
                u2eVar.getMessagesStorage().H1(u2eVar.getConnectionsManager().getCurrentTime(), j6, (List) u2eVar.a.f(j5), true);
                u2eVar.getMessagesStorage().o1(ancVar.messages, false, true, false, 0, false, 0, 0L);
                int size = arrayList7.size();
                while (i2 < size) {
                    Object obj7 = arrayList7.get(i2);
                    i2++;
                    hashSet.remove(Long.valueOf(dm3.n(((TLRPC.TL_forumTopic) obj7).from_id)));
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    long longValue2 = ((Long) it.next()).longValue();
                    at7 messagesStorage = u2eVar.getMessagesStorage();
                    long j7 = j6;
                    j6 = j7;
                    messagesStorage.a.b(new er7(messagesStorage, j7, longValue2, (byte) 2));
                    u2eVar.t(j5, longValue2);
                }
                if (e60Var != null) {
                    e60Var.run();
                    return;
                }
                return;
            default:
                final m5e m5eVar = (m5e) obj6;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) obj5;
                c8 c8Var = (c8) obj4;
                final y66 y66Var = (y66) obj3;
                final TLRPC.User user = (TLRPC.User) obj2;
                final TLRPC.Chat chat = (TLRPC.Chat) obj;
                if ((channelParticipant instanceof TLRPC.TL_channelParticipantBanned) && (tL_chatBannedRights = channelParticipant.banned_rights) != null && tL_chatBannedRights.view_messages) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                c8Var.setVisibility(0);
                if (z4) {
                    i = 2131743361;
                } else {
                    i = 2131753680;
                }
                c8Var.setText(qo6.M0(i, null));
                final long j8 = this.b;
                c8Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        m5e m5eVar2 = m5e.this;
                        int i7 = m5eVar2.e;
                        y66Var.v();
                        boolean z5 = z4;
                        TLRPC.User user2 = user;
                        if (!z5) {
                            kq7.w1(i7).f0(j8, user2, null, false, false);
                            return;
                        }
                        ?? tLMethod = new TLMethod();
                        tLMethod.participant = kq7.r1(user2);
                        tLMethod.channel = kq7.k1(chat);
                        tLMethod.banned_rights = new TLRPC.TL_chatBannedRights();
                        ConnectionsManager.getInstance(i7).sendRequest(tLMethod, new sja(m5eVar2, (byte) 15));
                    }
                });
                return;
        }
    }

    public w27(u2e u2eVar, anc ancVar, long j, ArrayList arrayList, fv6 fv6Var, HashSet hashSet, e60 e60Var) {
        this.a = (byte) 5;
        this.c = u2eVar;
        this.d = ancVar;
        this.b = j;
        this.f = arrayList;
        this.h = fv6Var;
        this.e = hashSet;
        this.n = e60Var;
    }

    public w27(Object obj, Object obj2, Object obj3, long j, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public w27(Object obj, Object obj2, Object obj3, Object obj4, long j, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = j;
        this.h = obj5;
        this.n = obj6;
    }

    public w27(TLRPC.TL_error tL_error, rx1 rx1Var, TLObject tLObject, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 3;
        this.c = tL_error;
        this.d = rx1Var;
        this.e = tLObject;
        this.f = fileLocationArr;
        this.h = str;
        this.n = fileLocationArr2;
        this.b = j;
    }
}
