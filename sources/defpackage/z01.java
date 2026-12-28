package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
public final class z01 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public z01(o11 o11Var, int i, m11 m11Var, int i2, e11 e11Var, f11 f11Var) {
        this.a = (byte) 0;
        this.d = o11Var;
        this.b = i;
        this.e = m11Var;
        this.c = i2;
        this.f = e11Var;
        this.h = f11Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        String str;
        String str2;
        String str3;
        char c;
        String p;
        long j;
        byte b = this.a;
        int i3 = this.c;
        ?? r7 = 0;
        int i4 = this.b;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                o11 o11Var = (o11) obj4;
                m11 m11Var = (m11) obj3;
                e11 e11Var = (e11) obj2;
                f11 f11Var = (f11) obj;
                if (i4 == o11Var.b) {
                    int i5 = m11Var.f;
                    String str4 = m11Var.a;
                    if (i5 == i3) {
                        TreeMap treeMap = o11Var.d;
                        long j2 = e11Var.a;
                        if (treeMap.get(Long.valueOf(j2)) == e11Var && e11Var.k.get(str4) == m11Var && m11Var.d != null) {
                            d11 d11Var = o11Var.a;
                            long h = d11Var.h();
                            m11Var.d = null;
                            o11Var.v--;
                            byte b2 = f11Var.a;
                            if (b2 != 0) {
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        if (b2 == 3) {
                                            d11Var.a("rejoin needed at video " + j2);
                                            o11Var.e(false);
                                            o11Var.c = (byte) 3;
                                            o11Var.o = h;
                                            d11Var.f();
                                            return;
                                        }
                                        return;
                                    }
                                    StringBuilder o = vs8.o(j2, "resync at video ", " ch ");
                                    o.append(m11Var.b);
                                    d11Var.a(o.toString());
                                    o11Var.z(f11Var.d);
                                    return;
                                }
                                o11Var.A(m11Var.g, h, m11Var.h);
                                m11Var.e = d11Var.j(new fx0(o11Var, e11Var, m11Var, (byte) 4), 100L);
                                return;
                            }
                            m11Var.i = f11Var.b;
                            int i6 = f11Var.c;
                            m11Var.j = i6;
                            e11Var.l += i6;
                            o11Var.x(m11Var.c, i6);
                            o11Var.J.put(str4, Integer.valueOf(m11Var.c));
                            o11Var.i(e11Var, h);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                e42 e42Var = (e42) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                e42Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    e42Var.f = -1;
                    nm.h3(new qv6(e42Var, e42Var.f, new ArrayList(), new ArrayList(), (byte) 14));
                    return;
                }
                String S0 = ki6.D0().S0(lowerCase, true, false);
                S0 = (lowerCase.equals(S0) || S0.length() == 0) ? null : null;
                if (S0 != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                int i7 = i + 1;
                String[] strArr = new String[i7];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                int i8 = 0;
                while (i8 < arrayList.size()) {
                    ex2 ex2Var = (ex2) arrayList.get(i8);
                    e42 e42Var2 = e42Var;
                    String lowerCase2 = hx2.m(r7, ex2Var.i, ex2Var.j).toLowerCase();
                    ArrayList arrayList5 = arrayList;
                    String S02 = ki6.D0().S0(lowerCase2, true, r7);
                    qzc qzcVar = ex2Var.m;
                    String[] strArr2 = strArr;
                    if (qzcVar != null) {
                        String lowerCase3 = hx2.m(r7, qzcVar.first_name, qzcVar.last_name).toLowerCase();
                        str2 = ki6.D0().S0(lowerCase2, true, r7);
                        str = lowerCase3;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    if (lowerCase2.equals(S02)) {
                        S02 = null;
                    }
                    char c2 = r7;
                    int i9 = r7;
                    while (i9 < i7) {
                        int i10 = i9;
                        String str5 = strArr2[i10];
                        if ((str != null && (str.startsWith(str5) || g59.s(" ", str5, str))) || (str2 != null && (str2.startsWith(str5) || g59.s(" ", str5, str2)))) {
                            str3 = str;
                            c = 1;
                        } else {
                            str3 = str;
                            qzc qzcVar2 = ex2Var.m;
                            if (qzcVar2 != null && (p = n6f.p(qzcVar2)) != null && p.startsWith(str5)) {
                                c = 2;
                            } else if (!lowerCase2.startsWith(str5) && !g59.s(" ", str5, lowerCase2) && (S02 == null || (!S02.startsWith(str5) && !g59.s(" ", str5, S02)))) {
                                c = c2;
                            } else {
                                c = 3;
                            }
                        }
                        String str6 = lowerCase2;
                        if (c != 0 && (!ex2Var.e.isEmpty() || !ex2Var.g.isEmpty())) {
                            if (c == 3) {
                                arrayList4.add(nm.s0(ex2Var.i, ex2Var.j, str5));
                            } else {
                                qzc qzcVar3 = ex2Var.m;
                                if (c == 1) {
                                    arrayList4.add(nm.s0(qzcVar3.first_name, qzcVar3.last_name, str5));
                                } else {
                                    arrayList4.add(nm.s0("@" + n6f.p(qzcVar3), null, "@" + str5));
                                }
                            }
                            qzc qzcVar4 = ex2Var.m;
                            if (qzcVar4 != null) {
                                longSparseIntArray.put(qzcVar4.id, 1);
                            }
                            arrayList3.add(ex2Var);
                            i8++;
                            e42Var = e42Var2;
                            arrayList = arrayList5;
                            strArr = strArr2;
                            r7 = 0;
                        } else {
                            lowerCase2 = str6;
                            c2 = c;
                            str = str3;
                            i9 = i10 + 1;
                        }
                    }
                    i8++;
                    e42Var = e42Var2;
                    arrayList = arrayList5;
                    strArr = strArr2;
                    r7 = 0;
                }
                e42 e42Var3 = e42Var;
                String[] strArr3 = strArr;
                int i11 = 0;
                while (i11 < arrayList2.size()) {
                    rxb rxbVar = (rxb) arrayList2.get(i11);
                    if (longSparseIntArray.indexOfKey(rxbVar.user_id) < 0) {
                        qzc b22 = gj7.w1(i4).b2(Long.valueOf(rxbVar.user_id));
                        String lowerCase4 = hx2.m(0, b22.first_name, b22.last_name).toLowerCase();
                        String S03 = ki6.D0().S0(lowerCase4, true, false);
                        if (lowerCase4.equals(S03)) {
                            S03 = null;
                        }
                        int i12 = 0;
                        char c3 = 0;
                        while (i12 < i7) {
                            String str7 = strArr3[i12];
                            if (!lowerCase4.startsWith(str7) && !g59.s(" ", str7, lowerCase4) && (S03 == null || (!S03.startsWith(str7) && !g59.s(" ", str7, S03)))) {
                                i2 = i11;
                                String p2 = n6f.p(b22);
                                if (p2 != null && p2.startsWith(str7)) {
                                    c3 = 2;
                                }
                            } else {
                                i2 = i11;
                                c3 = 1;
                            }
                            if (c3 != 0 && b22.phone != null) {
                                if (c3 == 1) {
                                    arrayList4.add(nm.s0(b22.first_name, b22.last_name, str7));
                                } else {
                                    arrayList4.add(nm.s0("@" + n6f.p(b22), null, "@" + str7));
                                }
                                arrayList3.add(b22);
                                i11 = i2 + 1;
                            } else {
                                i12++;
                                i11 = i2;
                            }
                        }
                    }
                    i2 = i11;
                    i11 = i2 + 1;
                }
                nm.h3(new qv6(e42Var3, this.c, arrayList3, arrayList4, (byte) 14));
                return;
            case 2:
                c18 c18Var = (c18) obj;
                l18.e(this.b, this.c, c18Var.i(), new y08(c18Var, (byte) 3), (dec) obj3, (wie) obj2, (Context) obj4);
                return;
            case 3:
                do9 do9Var = (do9) obj3;
                che cheVar = (che) obj2;
                in9 in9Var = (in9) obj;
                jn9 jn9Var = (jn9) ((cj9) obj4).c;
                if (do9Var.length() >= i4 && do9Var.getSelectionStart() != do9Var.getSelectionEnd() && cheVar.i0(in9Var.A0(), 0, i3, i4)) {
                    jn9Var.d = true;
                    do9Var.setSelection(i4);
                    jn9Var.d = false;
                    return;
                }
                return;
            default:
                String str8 = (String) obj4;
                String str9 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                HashMap hashMap = h7f.a;
                if (hashMap.get(str8) == ((Runnable[]) obj3)[0]) {
                    long e = h7f.e(i4, str9);
                    if (e == 0) {
                        hashMap.remove(str8);
                        return;
                    } else if ((tLObject instanceof j8d) && ((j8d) tLObject).bot_allowed) {
                        hashMap.remove(str8);
                        h7f.b(i4, str9, e);
                        return;
                    } else {
                        int i13 = i3 + 1;
                        if (i13 < 12) {
                            j = 5000;
                        } else {
                            j = 15000;
                        }
                        h7f.f(i4, j, str9, i13);
                        return;
                    }
                }
                return;
        }
    }

    public z01(e42 e42Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.a = (byte) 1;
        this.d = e42Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public z01(Context context, int i, int i2, dec decVar, wie wieVar, c18 c18Var) {
        this.a = (byte) 2;
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = decVar;
        this.f = wieVar;
        this.h = c18Var;
    }

    public z01(Object obj, Object obj2, int i, Object obj3, Object obj4, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.f = obj3;
        this.h = obj4;
        this.c = i2;
    }
}
