package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class wua {
    public static final ov3 m = new ov3("ShapeDetector", true);
    public static final double n = 176.7766952966369d;
    public int a;
    public ArrayList b;
    public ArrayList c;
    public boolean d;
    public jq3 e;
    public Context f;
    public SharedPreferences g;
    public boolean h;
    public ArrayList i;
    public AtomicBoolean j;
    public AtomicBoolean k;
    public tua l;

    public static qc6 a(ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return null;
        }
        double d = ((uua) arrayList.get(0)).a;
        double d2 = ((uua) arrayList.get(0)).b;
        qc6 qc6Var = new qc6((byte) 2);
        qc6Var.b = d;
        qc6Var.c = d2;
        qc6Var.d = d;
        qc6Var.e = d2;
        for (int i = 1; i < arrayList.size(); i++) {
            uua uuaVar = (uua) arrayList.get(i);
            double d3 = uuaVar.a;
            double d4 = uuaVar.b;
            if (qc6Var.b >= d3) {
                qc6Var.b = d3;
            }
            if (qc6Var.c >= d4) {
                qc6Var.c = d4;
            }
            if (qc6Var.d <= d3) {
                qc6Var.d = d3;
            }
            if (qc6Var.e <= d4) {
                qc6Var.e = d4;
            }
        }
        return qc6Var;
    }

    public static uua b(ArrayList arrayList) {
        uua uuaVar = new uua(0.0d, 0.0d);
        for (int i = 0; i < arrayList.size(); i++) {
            uua uuaVar2 = (uua) arrayList.get(i);
            uuaVar.a += uuaVar2.a;
            uuaVar.b += uuaVar2.b;
        }
        uuaVar.a /= arrayList.size();
        uuaVar.b /= arrayList.size();
        return uuaVar;
    }

    public static double d(ArrayList arrayList, uua uuaVar, ArrayList arrayList2, double d) {
        uua uuaVar2 = uuaVar;
        double cos = Math.cos(d);
        double sin = Math.sin(d);
        int min = Math.min(arrayList.size(), arrayList2.size());
        double d2 = 0.0d;
        int i = 0;
        while (i < min) {
            uua uuaVar3 = (uua) arrayList.get(i);
            double d3 = uuaVar3.a;
            double d4 = cos;
            double d5 = uuaVar2.a;
            double d6 = d3 - d5;
            double d7 = uuaVar3.b;
            double d8 = uuaVar2.b;
            double d9 = d7 - d8;
            d2 += ((uua) arrayList2.get(i)).a(((d6 * d4) - (d9 * sin)) + d5, (d9 * d4) + (d6 * sin) + d8);
            i++;
            uuaVar2 = uuaVar;
            cos = d4;
        }
        return d2 / arrayList.size();
    }

    public static int e(int i, ArrayList arrayList) {
        int max = Math.max(1, arrayList.size() / 4);
        while (max < arrayList.size() - 1) {
            uua uuaVar = (uua) arrayList.get(max - 1);
            uua uuaVar2 = (uua) arrayList.get(max);
            int i2 = max + 1;
            uua uuaVar3 = (uua) arrayList.get(i2);
            uuaVar.getClass();
            double a = uuaVar.a(uuaVar2.a, uuaVar2.b);
            double a2 = uuaVar.a(uuaVar3.a, uuaVar3.b);
            double a3 = uuaVar2.a(uuaVar3.a, uuaVar3.b);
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
            uua uuaVar = (uua) arrayList.get(i);
            arrayList2.add(new uua(uuaVar.a, uuaVar.b));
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
