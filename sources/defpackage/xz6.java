package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class xz6 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final int c;
    public final r18 d;

    public xz6(r18 r18Var, int i, int i2, byte b) {
        this.a = b;
        this.d = r18Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        r18 r18Var = this.d;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                cm.f3(new g11((MediaController) r18Var, this.b, tL_error, tLObject, this.c));
                return;
            case 1:
                ep7 ep7Var = (ep7) r18Var;
                LongSparseIntArray longSparseIntArray = ep7Var.U0;
                int i = 0;
                if (tL_error == null) {
                    TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) tLObject;
                    if (updates_difference instanceof TLRPC.TL_updates_differenceTooLong) {
                        cm.f3(new cs1(ep7Var, updates_difference, this.b, this.c, (byte) 7));
                        return;
                    }
                    if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                        TLRPC.TL_updates_state tL_updates_state = updates_difference.intermediate_state;
                        ep7Var.Y0(tL_updates_state.pts, tL_updates_state.date, tL_updates_state.qts, true);
                    }
                    cu6 cu6Var = new cu6();
                    cu6 cu6Var2 = new cu6();
                    for (int i2 = 0; i2 < updates_difference.users.size(); i2++) {
                        TLRPC.User user = updates_difference.users.get(i2);
                        cu6Var.k(user.id, user);
                    }
                    for (int i3 = 0; i3 < updates_difference.chats.size(); i3++) {
                        TLRPC.Chat chat = updates_difference.chats.get(i3);
                        cu6Var2.k(chat.id, chat);
                    }
                    ArrayList arrayList = new ArrayList();
                    if (!updates_difference.other_updates.isEmpty()) {
                        while (i < updates_difference.other_updates.size()) {
                            TLRPC.Update update = updates_difference.other_updates.get(i);
                            if (update instanceof TL_update.TL_updateMessageID) {
                                arrayList.add((TL_update.TL_updateMessageID) update);
                                updates_difference.other_updates.remove(i);
                            } else {
                                if (ep7.V1(update) == 2) {
                                    long S1 = ep7.S1(update);
                                    int i4 = longSparseIntArray.get(S1);
                                    if (i4 == 0 && (i4 = ep7Var.getMessagesStorage().O(S1)) != 0) {
                                        longSparseIntArray.put(S1, i4);
                                    }
                                    if (i4 != 0 && ep7.T1(update) <= i4) {
                                        updates_difference.other_updates.remove(i);
                                    }
                                }
                                i++;
                            }
                            i--;
                            i++;
                        }
                    }
                    cm.f3(new kg7(ep7Var, updates_difference, (byte) 24));
                    ep7Var.getMessagesStorage().a.b(new q65(ep7Var, updates_difference, arrayList, cu6Var, cu6Var2, (byte) 23));
                    return;
                }
                ep7Var.d2 = false;
                ep7Var.getConnectionsManager().setIsUpdating(false);
                pj4.b("received: isUpdating = false");
                return;
            default:
                cm.f3(new swa((m0b) r18Var, tL_error, this.b, this.c, tLObject, (byte) 0));
                return;
        }
    }
}
