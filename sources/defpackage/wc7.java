package defpackage;

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_update;
public final class wc7 implements RequestDelegate {
    public final byte a;
    public final li7 b;

    public wc7(li7 li7Var, byte b) {
        this.a = b;
        this.b = li7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = 0;
        final li7 li7Var = this.b;
        switch (b) {
            case 0:
                li7Var.z2 = false;
                if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdateEmpty) {
                    li7Var.A2 = ((TLRPC.TL_help_termsOfServiceUpdateEmpty) tLObject).expires;
                } else if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdate) {
                    TLRPC.TL_help_termsOfServiceUpdate tL_help_termsOfServiceUpdate = (TLRPC.TL_help_termsOfServiceUpdate) tLObject;
                    li7Var.A2 = tL_help_termsOfServiceUpdate.expires;
                    am.f3(new zd7(li7Var, tL_help_termsOfServiceUpdate, (byte) 6));
                } else {
                    li7Var.A2 = li7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                li7Var.Z3.edit().putInt("nextTosCheckTime", li7Var.A2).commit();
                return;
            case 1:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    li7Var.X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    TLRPC.User X1 = li7Var.X1(Long.valueOf(li7Var.getUserConfig().e()));
                    if (X1 == null) {
                        X1 = li7Var.getUserConfig().f();
                        li7Var.j4(X1, true, false);
                    } else {
                        li7Var.getUserConfig().v(X1);
                    }
                    if (X1 != null) {
                        TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
                        TLRPC.PhotoSize x = gf4.x(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize x2 = gf4.x(arrayList, 1000, false, null, false);
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        X1.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                        if (x != null) {
                            tL_userProfilePhoto.photo_small = x.location;
                        }
                        if (x2 != null) {
                            tL_userProfilePhoto.photo_big = x2.location;
                        }
                        li7Var.U0(X1.id).f();
                        li7Var.U0(X1.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(X1);
                        li7Var.getMessagesStorage().o1(arrayList2, null, false, true);
                        am.f3(new xd7(li7Var, (byte) 13));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                li7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        if (arrayList3.get(i2) instanceof TLRPC.User) {
                            arrayList4.add((TLRPC.User) arrayList3.get(i2));
                        }
                    }
                    li7Var.getMessagesController().k4(arrayList4, false);
                    return;
                }
                return;
            case 4:
                li7Var.getClass();
                if (tLObject != null) {
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 5:
                li7Var.getClass();
                if (tLObject != null) {
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 6:
                if (tL_error == null) {
                    am.f3(new rc7(li7Var, tLObject, (byte) 4));
                    return;
                }
                return;
            case 7:
                am.f3(new rc7(li7Var, tLObject, (byte) 5));
                return;
            case 8:
                if (tL_error == null) {
                    li7Var.E2 = System.currentTimeMillis();
                    li7Var.H2 = false;
                    li7Var.G2 = (byte) 0;
                } else {
                    long j = li7Var.E2;
                    if (j != 0) {
                        li7Var.E2 = j + 5000;
                    }
                }
                li7Var.F2 = 0;
                return;
            case 9:
                if (tL_error == null) {
                    li7Var.H2 = true;
                } else {
                    long j2 = li7Var.E2;
                    if (j2 != 0) {
                        li7Var.E2 = j2 + 5000;
                    }
                }
                li7Var.F2 = 0;
                return;
            case 10:
                li7Var.getClass();
                if (tLObject != null) {
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
                    am.f3(new xf7(li7Var, (byte) 4));
                    return;
                }
                return;
            case 11:
                if (tLObject != null) {
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
                    am.f3(new xf7(li7Var, (byte) 6));
                    return;
                }
                return;
            case 12:
                am.f3(new rc7(li7Var, tLObject, (byte) 6));
                return;
            case 13:
                am.f3(new rc7(li7Var, tLObject, (byte) 0));
                return;
            case 14:
                li7Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    li7Var.X3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                    return;
                }
                return;
            case 15:
                li7Var.getClass();
                if (tLObject != null) {
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
                    am.f3(new xf7(li7Var, (byte) 7));
                    return;
                }
                return;
            case 16:
                am.f3(new rc7(li7Var, tLObject, (byte) 2));
                return;
            case 17:
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (i < vector.objects.size()) {
                        arrayList5.add((TLRPC.DialogFilter) vector.objects.get(i));
                        i++;
                    }
                    zk7 messagesStorage = li7Var.getMessagesStorage();
                    messagesStorage.a.b(new fi7(messagesStorage, arrayList5, new xd7(li7Var, (byte) 2), false, (byte) 8));
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_dialogFilters) {
                    TLRPC.TL_messages_dialogFilters tL_messages_dialogFilters = (TLRPC.TL_messages_dialogFilters) tLObject;
                    boolean z = li7Var.o4;
                    boolean z2 = tL_messages_dialogFilters.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = li7Var.a4.edit();
                        li7Var.o4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        am.f3(new xd7(li7Var, (byte) 3));
                    }
                    zk7 messagesStorage2 = li7Var.getMessagesStorage();
                    messagesStorage2.a.b(new fi7(messagesStorage2, tL_messages_dialogFilters.filters, new xd7(li7Var, (byte) 4), false, (byte) 8));
                    return;
                } else {
                    am.f3(new xd7(li7Var, (byte) 5));
                    return;
                }
            case 18:
                li7Var.getClass();
                if (tL_error == null) {
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 19:
                if (tLObject instanceof TLRPC.TL_help_peerColors) {
                    final TLRPC.TL_help_peerColors tL_help_peerColors = (TLRPC.TL_help_peerColors) tLObject;
                    am.f3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_help_peerColors tL_help_peerColors2 = tL_help_peerColors;
                            li7 li7Var2 = li7Var;
                            switch (b2) {
                                case 0:
                                    li7Var2.W4 = false;
                                    li7Var2.I3 = bi7.c(1, tL_help_peerColors2);
                                    li7Var2.a4.edit().putString("profilePeerColors", li7Var2.I3.toString()).apply();
                                    return;
                                default:
                                    li7Var2.V4 = false;
                                    li7Var2.H3 = bi7.c(0, tL_help_peerColors2);
                                    li7Var2.a4.edit().putString("peerColors", li7Var2.H3.toString()).apply();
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
                    am.f3(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            TLRPC.TL_help_peerColors tL_help_peerColors22 = tL_help_peerColors2;
                            li7 li7Var2 = li7Var;
                            switch (b2) {
                                case 0:
                                    li7Var2.W4 = false;
                                    li7Var2.I3 = bi7.c(1, tL_help_peerColors22);
                                    li7Var2.a4.edit().putString("profilePeerColors", li7Var2.I3.toString()).apply();
                                    return;
                                default:
                                    li7Var2.V4 = false;
                                    li7Var2.H3 = bi7.c(0, tL_help_peerColors22);
                                    li7Var2.a4.edit().putString("peerColors", li7Var2.H3.toString()).apply();
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            case 21:
                li7Var.c2 = false;
                if (tL_error == null) {
                    TLRPC.TL_updates_state tL_updates_state = (TLRPC.TL_updates_state) tLObject;
                    li7Var.getMessagesStorage().K1(tL_updates_state.date);
                    li7Var.getMessagesStorage().L1(tL_updates_state.pts);
                    li7Var.getMessagesStorage().N1(tL_updates_state.seq);
                    li7Var.getMessagesStorage().M1(tL_updates_state.qts);
                    while (i < 3) {
                        li7Var.a4(i, 2);
                        i++;
                    }
                    zk7 messagesStorage3 = li7Var.getMessagesStorage();
                    zk7 messagesStorage4 = li7Var.getMessagesStorage();
                    messagesStorage4.I();
                    int i3 = messagesStorage4.w;
                    zk7 messagesStorage5 = li7Var.getMessagesStorage();
                    messagesStorage5.I();
                    int i4 = messagesStorage5.r;
                    zk7 messagesStorage6 = li7Var.getMessagesStorage();
                    messagesStorage6.I();
                    int i5 = messagesStorage6.n;
                    zk7 messagesStorage7 = li7Var.getMessagesStorage();
                    messagesStorage7.I();
                    messagesStorage3.C1(i3, i4, i5, messagesStorage7.s);
                    return;
                } else if (tL_error.code != 401) {
                    li7Var.c2 = true;
                    li7Var.getConnectionsManager().sendRequest(new TLRPC.TL_updates_getState(), new wc7(li7Var, (byte) 21));
                    return;
                } else {
                    return;
                }
            case 22:
                am.f3(new rc7(li7Var, tLObject, (byte) 3));
                return;
            case 23:
                li7 li7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = li7Var2.S;
                ConcurrentHashMap concurrentHashMap2 = li7Var2.R;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    while (i < tL_messages_peerDialogs.dialogs.size()) {
                        TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i);
                        fi3.w(dialog);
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
                        li7Var2.Y3(arrayList6, null, null, false, 0);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_affectedMessages)) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages3 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    li7Var.X3(tL_messages_affectedMessages3.pts, -1, tL_messages_affectedMessages3.pts_count);
                    return;
                }
                return;
            case 25:
                li7Var.getClass();
                am.f3(new rc7(li7Var, tLObject, (byte) 1));
                return;
            default:
                am.f3(new xf7(li7Var, (byte) 20));
                return;
        }
    }
}
