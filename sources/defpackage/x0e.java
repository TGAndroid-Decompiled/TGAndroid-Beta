package defpackage;

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class x0e {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(pic picVar) {
        boolean z;
        if (picVar != null && !b) {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(picVar);
            z = true;
        } else {
            z = false;
        }
        b();
        if (z) {
            return null;
        }
        return c;
    }

    public static void b() {
        if (!a && !b) {
            a = true;
            c = new ArrayList();
            d = new LongSparseArray();
            Utilities.e.c(new rc((byte) 12));
        }
    }

    public static void c(l11 l11Var) {
        if (l11Var != null && l11Var.d != null) {
            b();
            l11 l11Var2 = (l11) d.get(l11Var.a);
            if (l11Var2 != null) {
                l11Var2.d = l11Var.d;
            } else {
                c.add(l11Var);
                d.put(l11Var.a, l11Var);
            }
            ol.r(new rc((byte) 11));
            ol.e3(new rc((byte) 11), 1000L);
        }
    }
}
