package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class w7b implements RequestDelegate {
    public final byte a;
    public final s8b b;

    public w7b(s8b s8bVar, byte b) {
        this.a = b;
        this.b = s8bVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final s8b s8bVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        s8b s8bVar2 = s8bVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = s8bVar2.L;
                                int i = s8bVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    ce7.s1(i).j4(tL_contacts_blocked.users, false);
                                    ce7.s1(i).c4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(fg3.n(tL_peerBlocked.peer_id)));
                                    }
                                    s8bVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    s8bVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    ce7.s1(i).j4(tL_contacts_blockedSlice.users, false);
                                    ce7.s1(i).c4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(fg3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    s8bVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < s8bVar2.N) {
                                        z = false;
                                    }
                                    s8bVar2.O = z;
                                } else {
                                    return;
                                }
                                ep7.f(i).k(199, new Object[0]);
                                s8bVar2.P = false;
                                s8bVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = s8bVar2.a;
                                ArrayList arrayList3 = s8bVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    ce7.s1(i4).c4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(ce7.l1(chat));
                                    }
                                }
                                s8bVar2.U = false;
                                s8bVar2.V = true;
                                ep7.f(i4).k(201, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        s8b s8bVar2 = s8bVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = s8bVar2.L;
                                int i = s8bVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    ce7.s1(i).j4(tL_contacts_blocked.users, false);
                                    ce7.s1(i).c4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(fg3.n(tL_peerBlocked.peer_id)));
                                    }
                                    s8bVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    s8bVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    ce7.s1(i).j4(tL_contacts_blockedSlice.users, false);
                                    ce7.s1(i).c4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(fg3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    s8bVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < s8bVar2.N) {
                                        z = false;
                                    }
                                    s8bVar2.O = z;
                                } else {
                                    return;
                                }
                                ep7.f(i).k(199, new Object[0]);
                                s8bVar2.P = false;
                                s8bVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = s8bVar2.a;
                                ArrayList arrayList3 = s8bVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    ce7.s1(i4).c4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(ce7.l1(chat));
                                    }
                                }
                                s8bVar2.U = false;
                                s8bVar2.V = true;
                                ep7.f(i4).k(201, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 2:
                s8bVar.getClass();
                gl.d3(new v7b(s8bVar, (byte) 1));
                return;
            case 3:
                s8bVar.getClass();
                if (tL_error == null) {
                    gl.d3(new v7b(s8bVar, (byte) 1));
                    return;
                }
                return;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    ce7.s1(s8bVar.a).X3(updates.updates, updates.users, updates.chats, false, updates.date);
                    gl.d3(new v7b(s8bVar, (byte) 0));
                    return;
                }
                return;
            default:
                gl.d3(new dva(s8bVar, tLObject, tL_error, (byte) 14));
                return;
        }
    }
}
