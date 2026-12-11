package defpackage;

import java.util.ArrayList;
public final class z0c {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public z0c(String str) {
        this.b = str;
    }

    public static void a(y0c y0cVar) {
        if (y0cVar != null) {
            if (y0cVar.b < 0) {
                z0c z0cVar = y0cVar.e;
                int i = z0cVar.a;
                z0cVar.a = i - 1;
                y0cVar.d = i;
            }
            y0cVar.b = System.currentTimeMillis();
        }
    }

    public static void b(z0c z0cVar) {
        if (z0cVar != null) {
            ArrayList arrayList = z0cVar.d;
            long currentTimeMillis = System.currentTimeMillis() - z0cVar.c;
            StringBuilder sb = new StringBuilder(z0cVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((y0c) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            lf4.b(sb.toString());
        }
    }

    public static void c(z0c z0cVar, String str) {
        if (z0cVar != null) {
            z0cVar.d.add(new y0c(z0cVar, str));
        }
    }

    public static y0c d(z0c z0cVar, String str) {
        if (z0cVar != null) {
            y0c y0cVar = new y0c(z0cVar, str);
            z0cVar.d.add(y0cVar);
            return y0cVar;
        }
        return null;
    }
}
