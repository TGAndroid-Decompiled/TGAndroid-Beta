package defpackage;

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class xzd {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(shc shcVar) {
        boolean z;
        if (shcVar != null && !b) {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(shcVar);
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
            Utilities.e.c(new jc((byte) 12));
        }
    }

    public static void c(z01 z01Var) {
        if (z01Var != null && z01Var.d != null) {
            b();
            z01 z01Var2 = (z01) d.get(z01Var.a);
            if (z01Var2 != null) {
                z01Var2.d = z01Var.d;
            } else {
                c.add(z01Var);
                d.put(z01Var.a, z01Var);
            }
            gl.r(new jc((byte) 11));
            gl.e3(new jc((byte) 11), 1000L);
        }
    }
}
