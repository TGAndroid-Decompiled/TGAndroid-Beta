package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class wz9 extends b43 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, c38 c38Var) {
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
                                Date date = new Date((long) Double.longBitsToDouble(c38Var.u()));
                                c38Var.O(2);
                                return date;
                            }
                            int E = c38Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(c38Var.A(), c38Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(c38Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(c38Var);
                        int A = c38Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, c38Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(c38Var);
                }
            } else {
                if (c38Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(c38Var.u()));
        }
    }

    public static HashMap i(c38 c38Var) {
        int E = c38Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(c38Var);
            Serializable h = h(c38Var.A(), c38Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(c38 c38Var) {
        int H = c38Var.H();
        int i = c38Var.b;
        c38Var.O(H);
        return new String(c38Var.a, i, H);
    }
}
