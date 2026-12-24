package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStars;
import org.telegram.ui.Wallet.c;
public final class xg2 implements vpc {
    public final byte a;
    public final Object b;
    public final Object c;

    public xg2(c cVar, String str, cqc cqcVar) {
        this.a = (byte) 15;
        this.b = str;
        this.c = cqcVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        kf8 kf8Var = (kf8) this.b;
        TLMethod_phone_getGroupCallStars tLMethod_phone_getGroupCallStars = (TLMethod_phone_getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        fg6 fg6Var = kf8Var.W;
        int i = kf8Var.O;
        boolean z2 = false;
        kf8Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = kf8Var.P;
        if (inputGroupCall != null && inputGroupCall.id == tLMethod_phone_getGroupCallStars.call.id) {
            if (groupcallstars != null) {
                pk7.u1(i).m4(groupcallstars.users, false);
                pk7.u1(i).f4(groupcallstars.chats, false);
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
                if (j != kf8Var.R || kf8Var.T != z) {
                    z2 = true;
                }
                kf8Var.R = j;
                kf8Var.U = groupcallstars.top_donors;
                kf8Var.T = z;
                if (z2) {
                    kf8Var.i();
                }
                kf8Var.s();
            }
            if (kf8Var.isAttachedToWindow()) {
                bm.r(fg6Var);
                bm.h3(fg6Var, 5000L);
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        pk7 pk7Var = (pk7) this.b;
        xq2 xq2Var = (xq2) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (updates != null) {
            ArrayList<TLRPC.Update> arrayList = updates.updates;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    TLRPC.Update update = arrayList.get(i2);
                    i2++;
                    TLRPC.Update update2 = update;
                    if (update2 instanceof TL_update.TL_updateNewMessage) {
                        TLRPC.MessageAction messageAction = ((TL_update.TL_updateNewMessage) update2).message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                            i = 2;
                            break;
                        } else if (messageAction instanceof TLRPC.TL_messageActionNoForwardsToggle) {
                            i = 1;
                            break;
                        }
                    }
                } else {
                    i = 0;
                    break;
                }
            }
            pk7Var.b4(updates, false);
            bm.g3(new pf4(pk7Var, xq2Var, i, (byte) 10));
        } else if (xq2Var != null) {
            bm.g3(new uf7(xq2Var, tL_error, (byte) 12));
        }
    }

    @Override
    public final void a(java.lang.Object r23, java.lang.Object r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg2.a(java.lang.Object, java.lang.Object):void");
    }

    public xg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
