package defpackage;

import java.util.ArrayList;
public final class y2c {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public y2c(String str) {
        this.b = str;
    }

    public static void a(x2c x2cVar) {
        if (x2cVar != null) {
            if (x2cVar.b < 0) {
                y2c y2cVar = x2cVar.e;
                int i = y2cVar.a;
                y2cVar.a = i - 1;
                x2cVar.d = i;
            }
            x2cVar.b = System.currentTimeMillis();
        }
    }

    public static void b(y2c y2cVar) {
        if (y2cVar != null) {
            ArrayList arrayList = y2cVar.d;
            long currentTimeMillis = System.currentTimeMillis() - y2cVar.c;
            StringBuilder sb = new StringBuilder(y2cVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((x2c) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            bg4.b(sb.toString());
        }
    }

    public static void c(y2c y2cVar, String str) {
        if (y2cVar != null) {
            y2cVar.d.add(new x2c(y2cVar, str));
        }
    }

    public static x2c d(y2c y2cVar, String str) {
        if (y2cVar != null) {
            x2c x2cVar = new x2c(y2cVar, str);
            y2cVar.d.add(x2cVar);
            return x2cVar;
        }
        return null;
    }
}
