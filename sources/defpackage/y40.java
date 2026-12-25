package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class y40 implements Runnable {
    public final byte a = 0;
    public final z40 b;
    public final ArrayList c;
    public final String d;

    public y40(z40 z40Var, String str, ArrayList arrayList) {
        this.b = z40Var;
        this.d = str;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        int i;
        TLRPC.Document document;
        boolean z;
        String str;
        byte b = this.a;
        String str2 = null;
        String str3 = this.d;
        ArrayList arrayList = this.c;
        z40 z40Var = this.b;
        switch (b) {
            case 0:
                z40Var.getClass();
                String lowerCase = str3.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    cn.g3(new y40(z40Var, new ArrayList(), str3));
                    return;
                }
                String S0 = uo6.D0().S0(lowerCase, true, false);
                if (!lowerCase.equals(S0) && S0.length() != 0) {
                    str2 = S0;
                }
                if (str2 != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                int i2 = i + 1;
                String[] strArr = new String[i2];
                strArr[0] = lowerCase;
                if (str2 != null) {
                    strArr[1] = str2;
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    qh7 qh7Var = (qh7) arrayList.get(i3);
                    int i4 = 0;
                    while (true) {
                        if (i4 < i2) {
                            String str4 = strArr[i4];
                            String M0 = qh7Var.M0();
                            if (M0 != null && M0.length() != 0) {
                                if (M0.toLowerCase().contains(str4)) {
                                    arrayList2.add(qh7Var);
                                } else {
                                    int i5 = qh7Var.D;
                                    TLRPC.Message message = qh7Var.k;
                                    if (i5 == 0) {
                                        document = message.media.webpage.document;
                                    } else {
                                        document = message.media.document;
                                    }
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 < document.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i6);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str5 = documentAttribute.performer;
                                                if (str5 != null) {
                                                    z = str5.toLowerCase().contains(str4);
                                                } else {
                                                    z = false;
                                                }
                                                if (!z && (str = documentAttribute.title) != null) {
                                                    z = str.toLowerCase().contains(str4);
                                                }
                                            } else {
                                                i6++;
                                            }
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (z) {
                                        arrayList2.add(qh7Var);
                                    }
                                }
                            }
                            i4++;
                        }
                    }
                }
                cn.g3(new y40(z40Var, arrayList2, str3));
                return;
            default:
                a50 a50Var = z40Var.n;
                if (a50Var.p1) {
                    a50Var.o1 = true;
                    z40Var.d = arrayList;
                    z40Var.e = str3;
                    z40Var.f();
                    a50Var.r1.m0(0);
                    hd9.q(null, null, 2131747809, new Object[]{str3}, a50Var.v1);
                    return;
                }
                return;
        }
    }

    public y40(z40 z40Var, ArrayList arrayList, String str) {
        this.b = z40Var;
        this.c = arrayList;
        this.d = str;
    }
}
