package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class wva {
    public static final qv3 m = new qv3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public lq3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public tva l;

    public static tc6 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((uva) arrayList.get(0)).a;
        double d2 = ((uva) arrayList.get(0)).b;
        tc6 tc6Var = new tc6((byte) 2);
        tc6Var.b = d;
        tc6Var.c = d2;
        tc6Var.d = d;
        tc6Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            uva uvaVar = (uva) arrayList.get(i);
            double d3 = uvaVar.a;
            double d4 = uvaVar.b;
            if (tc6Var.b >= d3) {
                tc6Var.b = d3;
            }
            if (tc6Var.c >= d4) {
                tc6Var.c = d4;
            }
            if (tc6Var.d <= d3) {
                tc6Var.d = d3;
            }
            if (tc6Var.e <= d4) {
                tc6Var.e = d4;
            }
        }
        return tc6Var;
    }

    public static uva b(ArrayList arrayList) {
        uva uvaVar = new uva(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            uva uvaVar2 = (uva) arrayList.get(i);
            uvaVar.a += uvaVar2.a;
            uvaVar.b += uvaVar2.b;
        }
        uvaVar.a /= arrayList.size();
        uvaVar.b /= arrayList.size();
        return uvaVar;
    }

    public static double d(ArrayList arrayList, uva uvaVar, ArrayList arrayList2, double d) {
        uva uvaVar2 = uvaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            uva uvaVar3 = (uva) arrayList.get(i);
            double d3 = uvaVar3.a;
            double d4 = cos;
            double d5 = uvaVar2.a;
            double d6 = d3 - d5;
            double d7 = uvaVar3.b;
            double d8 = uvaVar2.b;
            double d9 = d7 - d8;
            d2 += ((uva) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            uvaVar2 = uvaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            uva uvaVar = (uva) arrayList.get(max - 1);
            uva uvaVar2 = (uva) arrayList.get(max);
            int i2 = max + 1;
            uva uvaVar3 = (uva) arrayList.get(i2);
            uvaVar.getClass();
            double a = uvaVar.a(uvaVar2.a, uvaVar2.b);
            double a2 = uvaVar.a(uvaVar3.a, uvaVar3.b);
            double a3 = uvaVar2.a(uvaVar3.a, uvaVar3.b);
            if ((Math.acos((((a2 * a2) + (a * a)) - (a3 * a3)) / ((a * 2.0d) * a2)) / 3.141592653589793d) * 180.0d > 18.0d) {
                if (i > 0) {
                    i--;
                } else {
                    return max;
                }
            }
            max = i2;
        }
        return -1;
    }

    public static ArrayList f(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            uva uvaVar = (uva) arrayList.get(i);
            arrayList2.add(new uva(uvaVar.a, uvaVar.b));
        }
        return arrayList2;
    }

    public final void c() {
        ArrayList arrayList;
        synchronized (this) {
            this.b.clear();
        }
        m.cancelRunnable(this.l);
        this.k.set(false);
        this.d = false;
        if (this.h && (arrayList = this.i) != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.f);
            alertDialog$Builder.a.V = "Shape?";
            alertDialog$Builder.e(new String[]{"Log all", "Circle", "Rectangle", "Star", "Bubble", "Arrow", "None"}, new jj((Object) this, arrayList, (byte) 12));
            alertDialog$Builder.o();
            this.i = null;
        }
    }
}
