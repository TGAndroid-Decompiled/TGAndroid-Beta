package defpackage;

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_update;
public final class xd7 implements RequestDelegate {
    public final byte a;
    public final mj7 b;

    public xd7(mj7 mj7Var, byte b) {
        this.a = b;
        this.b = mj7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = 0;
        final mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                mj7Var.z2 = false;
                if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdateEmpty) {
                    mj7Var.A2 = ((TLRPC.TL_help_termsOfServiceUpdateEmpty) tLObject).expires;
                } else if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdate) {
                    TLRPC.TL_help_termsOfServiceUpdate tL_help_termsOfServiceUpdate = (TLRPC.TL_help_termsOfServiceUpdate) tLObject;
                    mj7Var.A2 = tL_help_termsOfServiceUpdate.expires;
                    bm.f3(new bf7(mj7Var, tL_help_termsOfServiceUpdate, (byte) 5));
                } else {
                    mj7Var.A2 = mj7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                mj7Var.Z3.edit().putInt("nextTosCheckTime", mj7Var.A2).commit();
                return;
            case 1:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    mj7Var.X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    TLRPC.User X1 = mj7Var.X1(Long.valueOf(mj7Var.getUserConfig().e()));
                    if (X1 == null) {
                        X1 = mj7Var.getUserConfig().f();
                        mj7Var.j4(X1, true, false);
                    } else {
                        mj7Var.getUserConfig().v(X1);
                    }
                    if (X1 != null) {
                        TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
                        TLRPC.PhotoSize x = xf4.x(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize x2 = xf4.x(arrayList, 1000, false, null, false);
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        X1.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                        if (x != null) {
                            tL_userProfilePhoto.photo_small = x.location;
                        }
                        if (x2 != null) {
                            tL_userProfilePhoto.photo_big = x2.location;
                        }
                        mj7Var.U0(X1.id).f();
                        mj7Var.U0(X1.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(X1);
                        mj7Var.getMessagesStorage().q1(arrayList2, null, false, true);
                        bm.f3(new ye7(mj7Var, (byte) 13));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                mj7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        if (arrayList3.get(i2) instanceof TLRPC.User) {
                            arrayList4.add((TLRPC.User) arrayList3.get(i2));
                        }
                    }
                    mj7Var.getMessagesController().k4(arrayList4, false);
                    return;
                }
                return;
            case 4:
                mj7Var.getClass();
                if (tLObject != null) {
                    mj7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 5:
                mj7Var.getClass();
                if (tLObject != null) {
                    mj7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 6:
                if (tL_error == null) {
                    bm.f3(new sd7(mj7Var, tLObject, (byte) 4));
                    return;
                }
                return;
            case 7:
                bm.f3(new sd7(mj7Var, tLObject, (byte) 5));
                return;
            case 8:
                if (tL_error == null) {
                    mj7Var.E2 = System.currentTimeMillis();
                    mj7Var.H2 = false;
                    mj7Var.G2 = (byte) 0;
                } else {
                    long j = mj7Var.E2;
                    if (j != 0) {
                        mj7Var.E2 = j + 5000;
                    }
                }
                mj7Var.F2 = 0;
                return;
            case 9:
                if (tL_error == null) {
                    mj7Var.H2 = true;
                } else {
                    long j2 = mj7Var.E2;
                    if (j2 != 0) {
                        mj7Var.E2 = j2 + 5000;
                    }
                }
                mj7Var.F2 = 0;
                return;
            case 10:
                mj7Var.getClass();
                if (tLObject != null) {
                    mj7Var.Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new yg7(mj7Var, (byte) 4));
                    return;
                }
                return;
            case 11:
                if (tLObject != null) {
                    mj7Var.Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new yg7(mj7Var, (byte) 6));
                    return;
                }
                return;
            case 12:
                bm.f3(new sd7(mj7Var, tLObject, (byte) 6));
                return;
            case 13:
                bm.f3(new sd7(mj7Var, tLObject, (byte) 0));
                return;
            case 14:
                mj7Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    mj7Var.X3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                    return;
                }
                return;
            case 15:
                mj7Var.getClass();
                if (tLObject != null) {
                    mj7Var.Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new yg7(mj7Var, (byte) 7));
                    return;
                }
                return;
            case 16:
                bm.f3(new sd7(mj7Var, tLObject, (byte) 2));
                return;
            case 17:
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (i < vector.objects.size()) {
                        arrayList5.add((TLRPC.DialogFilter) vector.objects.get(i));
                        i++;
                    }
                    am7 messagesStorage = mj7Var.getMessagesStorage();
                    messagesStorage.a.b(new gj7(messagesStorage, arrayList5, new ye7(mj7Var, (byte) 2), false, (byte) 8));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_dialogFilters) {
                    TLRPC.TL_messages_dialogFilters tL_messages_dialogFilters = (TLRPC.TL_messages_dialogFilters) tLObject;
                    boolean z = mj7Var.o4;
                    boolean z2 = tL_messages_dialogFilters.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = mj7Var.a4.edit();
                        mj7Var.o4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        bm.f3(new ye7(mj7Var, (byte) 3));
                    }
                    am7 messagesStorage2 = mj7Var.getMessagesStorage();
                    messagesStorage2.a.b(new gj7(messagesStorage2, tL_messages_dialogFilters.filters, new ye7(mj7Var, (byte) 4), false, (byte) 8));
                    return;
                } else {
                    bm.f3(new ye7(mj7Var, (byte) 5));
                    return;
                }
            case 18:
                mj7Var.getClass();
                if (tL_error == null) {
                    mj7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 19:
                if (tLObject instanceof TLRPC.TL_help_peerColors) {
                    final TLRPC.TL_help_peerColors tL_help_peerColors = (TLRPC.TL_help_peerColors) tLObject;
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_help_peerColors tL_help_peerColors2 = tL_help_peerColors;
                            mj7 mj7Var2 = mj7Var;
                            switch (b2) {
                                case 0:
                                    mj7Var2.W4 = false;
                                    mj7Var2.I3 = cj7.c(1, tL_help_peerColors2);
                                    mj7Var2.a4.edit().putString("profilePeerColors", mj7Var2.I3.toString()).apply();
                                    return;
                                default:
                                    mj7Var2.V4 = false;
                                    mj7Var2.H3 = cj7.c(0, tL_help_peerColors2);
                                    mj7Var2.a4.edit().putString("peerColors", mj7Var2.H3.toString()).apply();
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 20:
                if (tLObject instanceof TLRPC.TL_help_peerColors) {
                    final TLRPC.TL_help_peerColors tL_help_peerColors2 = (TLRPC.TL_help_peerColors) tLObject;
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_help_peerColors tL_help_peerColors22 = tL_help_peerColors2;
                            mj7 mj7Var2 = mj7Var;
                            switch (b2) {
                                case 0:
                                    mj7Var2.W4 = false;
                                    mj7Var2.I3 = cj7.c(1, tL_help_peerColors22);
                                    mj7Var2.a4.edit().putString("profilePeerColors", mj7Var2.I3.toString()).apply();
                                    return;
                                default:
                                    mj7Var2.V4 = false;
                                    mj7Var2.H3 = cj7.c(0, tL_help_peerColors22);
                                    mj7Var2.a4.edit().putString("peerColors", mj7Var2.H3.toString()).apply();
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 21:
                mj7Var.c2 = false;
                if (tL_error == null) {
                    TLRPC.TL_updates_state tL_updates_state = (TLRPC.TL_updates_state) tLObject;
                    mj7Var.getMessagesStorage().M1(tL_updates_state.date);
                    mj7Var.getMessagesStorage().N1(tL_updates_state.pts);
                    mj7Var.getMessagesStorage().P1(tL_updates_state.seq);
                    mj7Var.getMessagesStorage().O1(tL_updates_state.qts);
                    while (i < 3) {
                        mj7Var.a4(i, 2);
                        i++;
                    }
                    am7 messagesStorage3 = mj7Var.getMessagesStorage();
                    am7 messagesStorage4 = mj7Var.getMessagesStorage();
                    messagesStorage4.I();
                    int i3 = messagesStorage4.w;
                    am7 messagesStorage5 = mj7Var.getMessagesStorage();
                    messagesStorage5.I();
                    int i4 = messagesStorage5.r;
                    am7 messagesStorage6 = mj7Var.getMessagesStorage();
                    messagesStorage6.I();
                    int i5 = messagesStorage6.n;
                    am7 messagesStorage7 = mj7Var.getMessagesStorage();
                    messagesStorage7.I();
                    messagesStorage3.E1(i3, i4, i5, messagesStorage7.s);
                    return;
                } else if (tL_error.code != 401) {
                    mj7Var.c2 = true;
                    mj7Var.getConnectionsManager().sendRequest(new TLRPC.TL_updates_getState(), new xd7(mj7Var, (byte) 21));
                    return;
                } else {
                    return;
                }
            case 22:
                bm.f3(new sd7(mj7Var, tLObject, (byte) 3));
                return;
            case 23:
                mj7 mj7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = mj7Var2.S;
                ConcurrentHashMap concurrentHashMap2 = mj7Var2.R;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    while (i < tL_messages_peerDialogs.dialogs.size()) {
                        TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i);
                        si3.w(dialog);
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(dialog.id));
                        if (num == null) {
                            num = 0;
                        }
                        concurrentHashMap2.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(dialog.read_inbox_max_id, num.intValue())));
                        if (num.intValue() == 0) {
                            if (dialog.peer.channel_id != 0) {
                                TL_update.TL_updateReadChannelInbox tL_updateReadChannelInbox = new TL_update.TL_updateReadChannelInbox();
                                tL_updateReadChannelInbox.channel_id = dialog.peer.channel_id;
                                tL_updateReadChannelInbox.max_id = dialog.read_inbox_max_id;
                                tL_updateReadChannelInbox.still_unread_count = dialog.unread_count;
                                arrayList6.add(tL_updateReadChannelInbox);
                            } else {
                                TL_update.TL_updateReadHistoryInbox tL_updateReadHistoryInbox = new TL_update.TL_updateReadHistoryInbox();
                                tL_updateReadHistoryInbox.peer = dialog.peer;
                                tL_updateReadHistoryInbox.max_id = dialog.read_inbox_max_id;
                                arrayList6.add(tL_updateReadHistoryInbox);
                            }
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(dialog.id));
                        if (num2 == null) {
                            num2 = 0;
                        }
                        concurrentHashMap.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(dialog.read_outbox_max_id, num2.intValue())));
                        if (dialog.read_outbox_max_id > num2.intValue()) {
                            if (dialog.peer.channel_id != 0) {
                                TL_update.TL_updateReadChannelOutbox tL_updateReadChannelOutbox = new TL_update.TL_updateReadChannelOutbox();
                                tL_updateReadChannelOutbox.channel_id = dialog.peer.channel_id;
                                tL_updateReadChannelOutbox.max_id = dialog.read_outbox_max_id;
                                arrayList6.add(tL_updateReadChannelOutbox);
                            } else {
                                TL_update.TL_updateReadHistoryOutbox tL_updateReadHistoryOutbox = new TL_update.TL_updateReadHistoryOutbox();
                                tL_updateReadHistoryOutbox.peer = dialog.peer;
                                tL_updateReadHistoryOutbox.max_id = dialog.read_outbox_max_id;
                                arrayList6.add(tL_updateReadHistoryOutbox);
                            }
                        }
                        i++;
                    }
                    if (!arrayList6.isEmpty()) {
                        mj7Var2.Y3(arrayList6, null, null, false, 0);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_affectedMessages)) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages3 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    mj7Var.X3(tL_messages_affectedMessages3.pts, -1, tL_messages_affectedMessages3.pts_count);
                    return;
                }
                return;
            case 25:
                mj7Var.getClass();
                bm.f3(new sd7(mj7Var, tLObject, (byte) 1));
                return;
            default:
                bm.f3(new yg7(mj7Var, (byte) 20));
                return;
        }
    }
}
