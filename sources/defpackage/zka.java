package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class zka {
    public static final er3 m = new er3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public gm3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public vka l;

    public static h56 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((xka) arrayList.get(0)).a;
        double d2 = ((xka) arrayList.get(0)).b;
        h56 h56Var = new h56((byte) 1);
        h56Var.b = d;
        h56Var.c = d2;
        h56Var.d = d;
        h56Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            xka xkaVar = (xka) arrayList.get(i);
            double d3 = xkaVar.a;
            double d4 = xkaVar.b;
            if (h56Var.b >= d3) {
                h56Var.b = d3;
            }
            if (h56Var.c >= d4) {
                h56Var.c = d4;
            }
            if (h56Var.d <= d3) {
                h56Var.d = d3;
            }
            if (h56Var.e <= d4) {
                h56Var.e = d4;
            }
        }
        return h56Var;
    }

    public static xka b(ArrayList arrayList) {
        xka xkaVar = new xka(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            xka xkaVar2 = (xka) arrayList.get(i);
            xkaVar.a += xkaVar2.a;
            xkaVar.b += xkaVar2.b;
        }
        xkaVar.a /= arrayList.size();
        xkaVar.b /= arrayList.size();
        return xkaVar;
    }

    public static double d(ArrayList arrayList, xka xkaVar, ArrayList arrayList2, double d) {
        xka xkaVar2 = xkaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            xka xkaVar3 = (xka) arrayList.get(i);
            double d3 = xkaVar3.a;
            double d4 = cos;
            double d5 = xkaVar2.a;
            double d6 = d3 - d5;
            double d7 = xkaVar3.b;
            double d8 = xkaVar2.b;
            double d9 = d7 - d8;
            d2 += ((xka) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            xkaVar2 = xkaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            xka xkaVar = (xka) arrayList.get(max - 1);
            xka xkaVar2 = (xka) arrayList.get(max);
            int i2 = max + 1;
            xka xkaVar3 = (xka) arrayList.get(i2);
            xkaVar.getClass();
            double a = xkaVar.a(xkaVar2.a, xkaVar2.b);
            double a2 = xkaVar.a(xkaVar3.a, xkaVar3.b);
            double a3 = xkaVar2.a(xkaVar3.a, xkaVar3.b);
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
            xka xkaVar = (xka) arrayList.get(i);
            arrayList2.add(new xka(xkaVar.a, xkaVar.b));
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
            alertDialog$Builder.a.S = "Shape?";
            alertDialog$Builder.e(new String[]{"Log all", "Circle", "Rectangle", "Star", "Bubble", "Arrow", "None"}, new ii((Object) this, arrayList, (byte) 12));
            alertDialog$Builder.o();
            this.i = null;
        }
    }
}
