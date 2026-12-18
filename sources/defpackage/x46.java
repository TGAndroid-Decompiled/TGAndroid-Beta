package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class x46 implements Runnable {
    public final byte a;
    public final y46 b;
    public final String c;

    public x46(y46 y46Var, String str, byte b) {
        this.a = b;
        this.b = y46Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        int i;
        String str;
        String K;
        char c;
        ?? r3 = 0;
        switch (this.a) {
            case 0:
                y46 y46Var = this.b;
                String str2 = this.c;
                y46Var.getClass();
                cm.f3(new x46(y46Var, str2, (byte) 1));
                return;
            case 1:
                y46 y46Var2 = this.b;
                String str3 = this.c;
                ica icaVar = y46Var2.e;
                b04 b04Var = y46Var2.n.f2;
                if (b04Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (b04Var != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                icaVar.g(str3, true, z, true, z2, 0L, false, 0, 0);
                iu3 iu3Var = Utilities.g;
                x46 x46Var = new x46(y46Var2, str3, (byte) 2);
                y46Var2.h = x46Var;
                iu3Var.b(x46Var);
                return;
            default:
                y46 y46Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = y46Var3.n.X1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    cm.f3(new t46(y46Var3, new ArrayList(), new ArrayList(), (byte) 1));
                    return;
                }
                String S0 = on6.D0().S0(lowerCase, true, false);
                S0 = (lowerCase.equals(S0) || S0.length() == 0) ? null : null;
                if (S0 != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                int i2 = i + 1;
                String[] strArr = new String[i2];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    TLObject tLObject = (TLObject) arrayList.get(i3);
                    boolean z3 = tLObject instanceof TLRPC.User;
                    if (z3) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        str = gz2.m(r3, user.first_name, user.last_name).toLowerCase();
                        K = muc.p(user);
                    } else {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        str = chat.title;
                        K = dg2.K(chat, r3);
                    }
                    String S02 = on6.D0().S0(str, true, r3);
                    if (str.equals(S02)) {
                        S02 = null;
                    }
                    char c2 = r3;
                    int i4 = r3;
                    while (true) {
                        if (i4 < i2) {
                            String str5 = strArr[i4];
                            if (!str.startsWith(str5) && !le9.t(" ", str5, str) && (S02 == null || (!S02.startsWith(str5) && !le9.t(" ", str5, S02)))) {
                                if (K != null && K.startsWith(str5)) {
                                    c = 2;
                                } else {
                                    c = c2;
                                }
                            } else {
                                c = 1;
                            }
                            if (c != 0) {
                                if (c == 1) {
                                    if (z3) {
                                        TLRPC.User user2 = (TLRPC.User) tLObject;
                                        arrayList3.add(cm.s0(user2.first_name, user2.last_name, str5));
                                    } else {
                                        arrayList3.add(cm.s0(((TLRPC.Chat) tLObject).title, null, str5));
                                    }
                                } else {
                                    arrayList3.add(cm.s0(y40.i("@", K), null, "@" + str5));
                                }
                                arrayList2.add(tLObject);
                            } else {
                                c2 = c;
                                i4++;
                            }
                        }
                    }
                    i3++;
                    r3 = 0;
                }
                cm.f3(new t46(y46Var3, arrayList2, arrayList3, (byte) 1));
                return;
        }
    }
}
