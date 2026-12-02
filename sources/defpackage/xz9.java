package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class xz9 extends b43 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, d38 d38Var) {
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
                                Date date = new Date((long) Double.longBitsToDouble(d38Var.u()));
                                d38Var.O(2);
                                return date;
                            }
                            int E = d38Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(d38Var.A(), d38Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(d38Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(d38Var);
                        int A = d38Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, d38Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(d38Var);
                }
            } else {
                if (d38Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(d38Var.u()));
        }
    }

    public static HashMap i(d38 d38Var) {
        int E = d38Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(d38Var);
            Serializable h = h(d38Var.A(), d38Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(d38 d38Var) {
        int H = d38Var.H();
        int i = d38Var.b;
        d38Var.O(H);
        return new String(d38Var.a, i, H);
    }
}
