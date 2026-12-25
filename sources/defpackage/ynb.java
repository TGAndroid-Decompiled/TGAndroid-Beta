package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ynb implements RequestDelegate {
    public final byte a;
    public final uob b;

    public ynb(uob uobVar, byte b) {
        this.a = b;
        this.b = uobVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final uob uobVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        uob uobVar2 = uobVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = uobVar2.L;
                                int i = uobVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    cq7.w1(i).p4(tL_contacts_blocked.users, false);
                                    cq7.w1(i).i4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(im3.n(tL_peerBlocked.peer_id)));
                                    }
                                    uobVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    uobVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    cq7.w1(i).p4(tL_contacts_blockedSlice.users, false);
                                    cq7.w1(i).i4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(im3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    uobVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < uobVar2.N) {
                                        z = false;
                                    }
                                    uobVar2.O = z;
                                } else {
                                    return;
                                }
                                v28.f(i).k(200, new Object[0]);
                                uobVar2.P = false;
                                uobVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = uobVar2.a;
                                ArrayList arrayList3 = uobVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    cq7.w1(i4).i4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(cq7.p1(chat));
                                    }
                                }
                                uobVar2.U = false;
                                uobVar2.V = true;
                                v28.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        uob uobVar2 = uobVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = uobVar2.L;
                                int i = uobVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    cq7.w1(i).p4(tL_contacts_blocked.users, false);
                                    cq7.w1(i).i4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(im3.n(tL_peerBlocked.peer_id)));
                                    }
                                    uobVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    uobVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    cq7.w1(i).p4(tL_contacts_blockedSlice.users, false);
                                    cq7.w1(i).i4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(im3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    uobVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < uobVar2.N) {
                                        z = false;
                                    }
                                    uobVar2.O = z;
                                } else {
                                    return;
                                }
                                v28.f(i).k(200, new Object[0]);
                                uobVar2.P = false;
                                uobVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = uobVar2.a;
                                ArrayList arrayList3 = uobVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    cq7.w1(i4).i4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(cq7.p1(chat));
                                    }
                                }
                                uobVar2.U = false;
                                uobVar2.V = true;
                                v28.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 2:
                uobVar.getClass();
                cn.g3(new xnb(uobVar, (byte) 1));
                return;
            case 3:
                uobVar.getClass();
                if (tL_error == null) {
                    cn.g3(new xnb(uobVar, (byte) 1));
                    return;
                }
                return;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    cq7.w1(uobVar.a).d4(updates.updates, updates.users, updates.chats, false, updates.date);
                    cn.g3(new xnb(uobVar, (byte) 0));
                    return;
                }
                return;
            default:
                cn.g3(new pxa(uobVar, tLObject, tL_error, (byte) 28));
                return;
        }
    }
}
