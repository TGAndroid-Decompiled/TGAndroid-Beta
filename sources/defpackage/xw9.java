package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class xw9 extends n23 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, b08 b08Var) {
        if (i != 0) {
            boolean z = false;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 8) {
                            if (i != 10) {
                                if (i != 11) {
                                    return null;
                                }
                                Date date = new Date((long) Double.longBitsToDouble(b08Var.u()));
                                b08Var.O(2);
                                return date;
                            }
                            int E = b08Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(b08Var.A(), b08Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(b08Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(b08Var);
                        int A = b08Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, b08Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(b08Var);
                }
            } else {
                if (b08Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(b08Var.u()));
        }
    }

    public static HashMap i(b08 b08Var) {
        int E = b08Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(b08Var);
            Serializable h = h(b08Var.A(), b08Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(b08 b08Var) {
        int H = b08Var.H();
        int i = b08Var.b;
        b08Var.O(H);
        return new String(b08Var.a, i, H);
    }
}
