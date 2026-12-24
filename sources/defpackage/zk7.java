package defpackage;

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_update;
public final class zk7 implements RequestDelegate {
    public final byte a;
    public final pq7 b;

    public zk7(pq7 pq7Var, byte b) {
        this.a = b;
        this.b = pq7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = 0;
        final pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                pq7Var.C2 = false;
                if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdateEmpty) {
                    pq7Var.D2 = ((TLRPC.TL_help_termsOfServiceUpdateEmpty) tLObject).expires;
                } else if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdate) {
                    TLRPC.TL_help_termsOfServiceUpdate tL_help_termsOfServiceUpdate = (TLRPC.TL_help_termsOfServiceUpdate) tLObject;
                    pq7Var.D2 = tL_help_termsOfServiceUpdate.expires;
                    cn.g3(new fe7(pq7Var, tL_help_termsOfServiceUpdate, (byte) 12));
                } else {
                    pq7Var.D2 = pq7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                pq7Var.c4.edit().putInt("nextTosCheckTime", pq7Var.D2).commit();
                return;
            case 1:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    pq7Var.b4(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    TLRPC.User a2 = pq7Var.a2(Long.valueOf(pq7Var.getUserConfig().e()));
                    if (a2 == null) {
                        a2 = pq7Var.getUserConfig().f();
                        pq7Var.n4(a2, true, false);
                    } else {
                        pq7Var.getUserConfig().v(a2);
                    }
                    if (a2 != null) {
                        TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
                        TLRPC.PhotoSize y = ok4.y(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize y2 = ok4.y(arrayList, 1000, false, null, false);
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        a2.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                        if (y != null) {
                            tL_userProfilePhoto.photo_small = y.location;
                        }
                        if (y2 != null) {
                            tL_userProfilePhoto.photo_big = y2.location;
                        }
                        pq7Var.V0(a2.id).f();
                        pq7Var.V0(a2.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(a2);
                        pq7Var.getMessagesStorage().q1(arrayList2, null, false, true);
                        cn.g3(new cm7(pq7Var, (byte) 18));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                pq7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        if (arrayList3.get(i2) instanceof TLRPC.User) {
                            arrayList4.add((TLRPC.User) arrayList3.get(i2));
                        }
                    }
                    pq7Var.getMessagesController().o4(arrayList4, false);
                    return;
                }
                return;
            case 4:
                pq7Var.getClass();
                if (tLObject != null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 5:
                if (tL_error == null) {
                    cn.g3(new bl7(pq7Var, tLObject, (byte) 5));
                    return;
                }
                return;
            case 6:
                cn.g3(new bl7(pq7Var, tLObject, (byte) 4));
                return;
            case 7:
                pq7Var.getClass();
                if (tLObject != null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 8:
                if (tL_error == null) {
                    pq7Var.H2 = System.currentTimeMillis();
                    pq7Var.K2 = false;
                    pq7Var.J2 = (byte) 0;
                } else {
                    long j = pq7Var.H2;
                    if (j != 0) {
                        pq7Var.H2 = j + 5000;
                    }
                }
                pq7Var.I2 = 0;
                return;
            case 9:
                if (tL_error == null) {
                    pq7Var.K2 = true;
                } else {
                    long j2 = pq7Var.H2;
                    if (j2 != 0) {
                        pq7Var.H2 = j2 + 5000;
                    }
                }
                pq7Var.I2 = 0;
                return;
            case 10:
                pq7Var.getClass();
                if (tLObject != null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    cn.g3(new co7(pq7Var, (byte) 8));
                    return;
                }
                return;
            case 11:
                if (tLObject != null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    cn.g3(new co7(pq7Var, (byte) 5));
                    return;
                }
                return;
            case 12:
                cn.g3(new bl7(pq7Var, tLObject, (byte) 1));
                return;
            case 13:
                cn.g3(new bl7(pq7Var, tLObject, (byte) 6));
                return;
            case 14:
                pq7Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    pq7Var.b4(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                    return;
                }
                return;
            case 15:
                pq7Var.getClass();
                if (tLObject != null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    cn.g3(new co7(pq7Var, (byte) 7));
                    return;
                }
                return;
            case 16:
                cn.g3(new bl7(pq7Var, tLObject, (byte) 0));
                return;
            case 17:
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (i < vector.objects.size()) {
                        arrayList5.add((TLRPC.DialogFilter) vector.objects.get(i));
                        i++;
                    }
                    et7 messagesStorage = pq7Var.getMessagesStorage();
                    messagesStorage.a.b(new vn7(messagesStorage, arrayList5, new cm7(pq7Var, (byte) 3), (byte) 12));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_dialogFilters) {
                    TLRPC.TL_messages_dialogFilters tL_messages_dialogFilters = (TLRPC.TL_messages_dialogFilters) tLObject;
                    boolean z = pq7Var.s4;
                    boolean z2 = tL_messages_dialogFilters.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = pq7Var.d4.edit();
                        pq7Var.s4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        cn.g3(new cm7(pq7Var, (byte) 4));
                    }
                    et7 messagesStorage2 = pq7Var.getMessagesStorage();
                    messagesStorage2.a.b(new vn7(messagesStorage2, tL_messages_dialogFilters.filters, new cm7(pq7Var, (byte) 5), (byte) 12));
                    return;
                } else {
                    cn.g3(new cm7(pq7Var, (byte) 6));
                    return;
                }
            case 18:
                pq7Var.getClass();
                if (tL_error == null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 19:
                if (tLObject instanceof TLRPC.TL_help_peerColors) {
                    final TLRPC.TL_help_peerColors tL_help_peerColors = (TLRPC.TL_help_peerColors) tLObject;
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_help_peerColors tL_help_peerColors2 = tL_help_peerColors;
                            pq7 pq7Var2 = pq7Var;
                            switch (b2) {
                                case 0:
                                    pq7Var2.Z4 = false;
                                    pq7Var2.K3 = gq7.c(0, tL_help_peerColors2);
                                    pq7Var2.d4.edit().putString("peerColors", pq7Var2.K3.toString()).apply();
                                    return;
                                default:
                                    pq7Var2.a5 = false;
                                    pq7Var2.L3 = gq7.c(1, tL_help_peerColors2);
                                    pq7Var2.d4.edit().putString("profilePeerColors", pq7Var2.L3.toString()).apply();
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
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_help_peerColors tL_help_peerColors22 = tL_help_peerColors2;
                            pq7 pq7Var2 = pq7Var;
                            switch (b2) {
                                case 0:
                                    pq7Var2.Z4 = false;
                                    pq7Var2.K3 = gq7.c(0, tL_help_peerColors22);
                                    pq7Var2.d4.edit().putString("peerColors", pq7Var2.K3.toString()).apply();
                                    return;
                                default:
                                    pq7Var2.a5 = false;
                                    pq7Var2.L3 = gq7.c(1, tL_help_peerColors22);
                                    pq7Var2.d4.edit().putString("profilePeerColors", pq7Var2.L3.toString()).apply();
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 21:
                pq7Var.f2 = false;
                if (tL_error == null) {
                    TLRPC.TL_updates_state tL_updates_state = (TLRPC.TL_updates_state) tLObject;
                    pq7Var.getMessagesStorage().M1(tL_updates_state.date);
                    pq7Var.getMessagesStorage().N1(tL_updates_state.pts);
                    pq7Var.getMessagesStorage().P1(tL_updates_state.seq);
                    pq7Var.getMessagesStorage().O1(tL_updates_state.qts);
                    while (i < 3) {
                        pq7Var.e4(i, 2);
                        i++;
                    }
                    et7 messagesStorage3 = pq7Var.getMessagesStorage();
                    et7 messagesStorage4 = pq7Var.getMessagesStorage();
                    messagesStorage4.I();
                    int i3 = messagesStorage4.w;
                    et7 messagesStorage5 = pq7Var.getMessagesStorage();
                    messagesStorage5.I();
                    int i4 = messagesStorage5.r;
                    et7 messagesStorage6 = pq7Var.getMessagesStorage();
                    messagesStorage6.I();
                    int i5 = messagesStorage6.n;
                    et7 messagesStorage7 = pq7Var.getMessagesStorage();
                    messagesStorage7.I();
                    messagesStorage3.E1(i3, i4, i5, messagesStorage7.s);
                    return;
                } else if (tL_error.code != 401) {
                    pq7Var.g3();
                    return;
                } else {
                    return;
                }
            case 22:
                cn.g3(new bl7(pq7Var, tLObject, (byte) 2));
                return;
            case 23:
                pq7 pq7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = pq7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = pq7Var2.U;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    while (i < tL_messages_peerDialogs.dialogs.size()) {
                        TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i);
                        km3.w(dialog);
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
                        pq7Var2.c4(arrayList6, null, null, false, 0);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                pq7Var.getClass();
                cn.g3(new bl7(pq7Var, tLObject, (byte) 3));
                return;
            case 25:
                if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_affectedMessages)) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages3 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    pq7Var.b4(tL_messages_affectedMessages3.pts, -1, tL_messages_affectedMessages3.pts_count);
                    return;
                }
                return;
            case 26:
                pq7Var.getClass();
                cn.g3(new bl7(pq7Var, tLObject, (byte) 7));
                return;
            default:
                cn.g3(new co7(pq7Var, (byte) 20));
                return;
        }
    }
}
