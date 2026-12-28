package defpackage;

import java.util.ArrayList;
public final class wne {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public wne(String str) {
        this.b = str;
    }

    public static void a(vne vneVar) {
        if (vneVar != null) {
            if (vneVar.b < 0) {
                wne wneVar = vneVar.e;
                int i = wneVar.a;
                wneVar.a = i - 1;
                vneVar.d = i;
            }
            vneVar.b = System.currentTimeMillis();
        }
    }

    public static void b(wne wneVar) {
        if (wneVar != null) {
            ArrayList arrayList = wneVar.d;
            long currentTimeMillis = System.currentTimeMillis() - wneVar.c;
            StringBuilder sb = new StringBuilder(wneVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((vne) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            tg4.b(sb.toString());
        }
    }

    public static void c(wne wneVar, String str) {
        if (wneVar != null) {
            wneVar.d.add(new vne(wneVar, str));
        }
    }

    public static vne d(wne wneVar, String str) {
        if (wneVar != null) {
            vne vneVar = new vne(wneVar, str);
            wneVar.d.add(vneVar);
            return vneVar;
        }
        return null;
    }
}
