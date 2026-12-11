package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zg7 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;

    public zg7(li7 li7Var, TLRPC.User user, long j, xkc xkcVar, int i) {
        this.d = li7Var;
        this.e = user;
        this.b = j;
        this.f = xkcVar;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                li7 li7Var = (li7) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                xkc xkcVar = (xkc) obj;
                ConcurrentHashMap concurrentHashMap = li7Var.l1;
                if (tL_error == null) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject;
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    int size = tL_users_userFull.users.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            TLRPC.User user2 = tL_users_userFull.users.get(i);
                            if (user2 != null) {
                                long j = user2.id;
                                if (j == user.id && user2.bot && !user2.min) {
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(j));
                                    if (num == null || user2.bot_info_version > num.intValue()) {
                                        concurrentHashMap.put(Long.valueOf(user2.id), Integer.valueOf(user2.bot_info_version));
                                    }
                                }
                            }
                            i++;
                        }
                    }
                    li7Var.k4(tL_users_userFull.users, false);
                    li7Var.d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull2 = tL_users_userFull.full_user;
                    userFull2.user = li7Var.X1(Long.valueOf(userFull2.id));
                    li7Var.getMessagesStorage().m2(userFull, false);
                    li7Var.O1().p0(this.b, userFull.stories);
                    yg2 e = yg2.e(li7Var.currentAccount);
                    TLRPC.UserFull userFull3 = tL_users_userFull.full_user;
                    e.p(userFull3.id, userFull3.wallpaper);
                    if (xkcVar != null) {
                        xkcVar.a(userFull);
                    }
                    am.f3(new ou6(li7Var, userFull, user, this.c, (byte) 1));
                    return;
                }
                am.f3(new uc7(li7Var, user, (byte) 1));
                return;
            default:
                t09 t09Var = (t09) obj3;
                t09Var.getClass();
                am.f3(new af(t09Var, tLObject, (zk7) obj2, this.b, this.c, (ArrayList) obj));
                return;
        }
    }

    public zg7(t09 t09Var, zk7 zk7Var, long j, int i, ArrayList arrayList) {
        this.d = t09Var;
        this.e = zk7Var;
        this.b = j;
        this.c = i;
        this.f = arrayList;
    }
}
