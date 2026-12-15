package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.Wallet.c;
public final class xg2 implements jmc {
    public final byte a;
    public final Object b;
    public final Object c;

    public xg2(c cVar, String str, qmc qmcVar) {
        this.a = (byte) 15;
        this.b = str;
        this.c = qmcVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        pd8 pd8Var = (pd8) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        of6 of6Var = pd8Var.W;
        int i = pd8Var.O;
        boolean z2 = false;
        pd8Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = pd8Var.P;
        if (inputGroupCall != null && inputGroupCall.id == getgroupcallstars.call.id) {
            if (groupcallstars != null) {
                ij7.s1(i).k4(groupcallstars.users, false);
                ij7.s1(i).d4(groupcallstars.chats, false);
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
                if (j != pd8Var.R || pd8Var.T != z) {
                    z2 = true;
                }
                pd8Var.R = j;
                pd8Var.U = groupcallstars.top_donors;
                pd8Var.T = z;
                if (z2) {
                    pd8Var.i();
                }
                pd8Var.s();
            }
            if (pd8Var.isAttachedToWindow()) {
                bm.r(of6Var);
                bm.g3(of6Var, 5000L);
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        ij7 ij7Var = (ij7) this.b;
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
            ij7Var.Z3(updates, false);
            bm.f3(new pf4(ij7Var, zq2Var, i, (byte) 10));
        } else if (zq2Var != null) {
            bm.f3(new xe7(zq2Var, tL_error, (byte) 11));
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
