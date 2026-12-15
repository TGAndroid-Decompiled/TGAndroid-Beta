package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.Wallet.c;
public final class xg2 implements qmc {
    public final byte a;
    public final Object b;
    public final Object c;

    public xg2(c cVar, String str, xmc xmcVar) {
        this.a = (byte) 15;
        this.b = str;
        this.c = xmcVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        sd8 sd8Var = (sd8) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        qf6 qf6Var = sd8Var.W;
        int i = sd8Var.O;
        boolean z2 = false;
        sd8Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = sd8Var.P;
        if (inputGroupCall != null && inputGroupCall.id == getgroupcallstars.call.id) {
            if (groupcallstars != null) {
                lj7.s1(i).k4(groupcallstars.users, false);
                lj7.s1(i).d4(groupcallstars.chats, false);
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
                if (j != sd8Var.R || sd8Var.T != z) {
                    z2 = true;
                }
                sd8Var.R = j;
                sd8Var.U = groupcallstars.top_donors;
                sd8Var.T = z;
                if (z2) {
                    sd8Var.i();
                }
                sd8Var.s();
            }
            if (sd8Var.isAttachedToWindow()) {
                bm.r(qf6Var);
                bm.g3(qf6Var, 5000L);
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        lj7 lj7Var = (lj7) this.b;
        zq2 zq2Var = (zq2) this.c;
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
            lj7Var.Z3(updates, false);
            bm.f3(new rf4(lj7Var, zq2Var, i, (byte) 10));
        } else if (zq2Var != null) {
            bm.f3(new af7(zq2Var, tL_error, (byte) 11));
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
