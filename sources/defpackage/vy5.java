package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vy5 implements Runnable {
    public final byte a;
    public final wy5 b;
    public final String c;

    public vy5(wy5 wy5Var, String str, byte b) {
        this.a = b;
        this.b = wy5Var;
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
                wy5 wy5Var = this.b;
                String str2 = this.c;
                wy5Var.getClass();
                bm.f3(new vy5(wy5Var, str2, (byte) 1));
                return;
            case 1:
                wy5 wy5Var2 = this.b;
                String str3 = this.c;
                p3a p3aVar = wy5Var2.e;
                nw3 nw3Var = wy5Var2.n.c2;
                if (nw3Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (nw3Var != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                p3aVar.g(str3, true, z, true, z2, 0L, false, 0, 0);
                dr3 dr3Var = Utilities.g;
                vy5 vy5Var = new vy5(wy5Var2, str3, (byte) 2);
                wy5Var2.h = vy5Var;
                dr3Var.b(vy5Var);
                return;
            default:
                wy5 wy5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = wy5Var3.n.U1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    bm.f3(new ry5(wy5Var3, new ArrayList(), new ArrayList(), (byte) 1));
                    return;
                }
                String S0 = kh6.D0().S0(lowerCase, true, false);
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
                        str = sx2.m(r3, user.first_name, user.last_name).toLowerCase();
                        K = bkc.p(user);
                    } else {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        str = chat.title;
                        K = we2.K(chat, r3);
                    }
                    String S02 = kh6.D0().S0(str, true, r3);
                    if (str.equals(S02)) {
                        S02 = null;
                    }
                    char c2 = r3;
                    int i4 = r3;
                    while (true) {
                        if (i4 < i2) {
                            String str5 = strArr[i4];
                            if (!str.startsWith(str5) && !op9.t(" ", str5, str) && (S02 == null || (!S02.startsWith(str5) && !op9.t(" ", str5, S02)))) {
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
                                        arrayList3.add(bm.s0(user2.first_name, user2.last_name, str5));
                                    } else {
                                        arrayList3.add(bm.s0(((TLRPC.Chat) tLObject).title, null, str5));
                                    }
                                } else {
                                    arrayList3.add(bm.s0(k10.i("@", K), null, "@" + str5));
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
                bm.f3(new ry5(wy5Var3, arrayList2, arrayList3, (byte) 1));
                return;
        }
    }
}
