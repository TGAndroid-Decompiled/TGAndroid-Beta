package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Wallet.c;
public final class ze2 implements zec {
    public final byte a;
    public final Object b;
    public final Object c;

    public ze2(c cVar, String str, gfc gfcVar) {
        this.a = (byte) 16;
        this.b = str;
        this.c = gfcVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        a78 a78Var = (a78) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        da6 da6Var = a78Var.W;
        int i = a78Var.O;
        boolean z2 = false;
        a78Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = a78Var.P;
        if (inputGroupCall != null && inputGroupCall.id == getgroupcallstars.call.id) {
            if (groupcallstars != null) {
                ce7.s1(i).j4(groupcallstars.users, false);
                ce7.s1(i).c4(groupcallstars.chats, false);
                int i2 = 0;
                while (true) {
                    if (i2 >= groupcallstars.top_donors.size()) {
                        break;
                    } else if (groupcallstars.top_donors.get(i2).my) {
                        if (groupcallstars.top_donors.get(i2).stars > 0) {
                            z = true;
                        }
                    } else {
                        i2++;
                    }
                }
                z = false;
                long j = groupcallstars.total_stars;
                if (j != a78Var.R || a78Var.T != z) {
                    z2 = true;
                }
                a78Var.R = j;
                a78Var.U = groupcallstars.top_donors;
                a78Var.T = z;
                if (z2) {
                    a78Var.i();
                }
                a78Var.s();
            }
            if (a78Var.isAttachedToWindow()) {
                gl.r(da6Var);
                gl.e3(da6Var, 5000L);
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        ce7 ce7Var = (ce7) this.b;
        zec zecVar = (zec) this.c;
        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (messages_chats != null) {
            ArrayList arrayList = new ArrayList(messages_chats.chats.size());
            ce7Var.c4(messages_chats.chats, true);
            ArrayList<TLRPC.Chat> arrayList2 = messages_chats.chats;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                TLRPC.Chat chat = arrayList2.get(i);
                i++;
                TLRPC.Chat chat2 = chat;
                if (chat2.creator && !fd2.p0(chat2) && !fd2.Y(chat2)) {
                    arrayList.add(chat2);
                }
            }
            zecVar.a(arrayList, null);
            return;
        }
        zecVar.a(null, tL_error);
    }

    @Override
    public final void a(java.lang.Object r24, java.lang.Object r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ze2.a(java.lang.Object, java.lang.Object):void");
    }

    public ze2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
