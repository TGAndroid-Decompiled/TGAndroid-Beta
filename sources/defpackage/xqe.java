package defpackage;

import java.util.ArrayList;
public final class xqe {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public xqe(String str) {
        this.b = str;
    }

    public static void a(wqe wqeVar) {
        if (wqeVar != null) {
            if (wqeVar.b < 0) {
                xqe xqeVar = wqeVar.e;
                int i = xqeVar.a;
                xqeVar.a = i - 1;
                wqeVar.d = i;
            }
            wqeVar.b = System.currentTimeMillis();
        }
    }

    public static void b(xqe xqeVar) {
        if (xqeVar != null) {
            ArrayList arrayList = xqeVar.d;
            long currentTimeMillis = System.currentTimeMillis() - xqeVar.c;
            StringBuilder sb = new StringBuilder(xqeVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((wqe) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            ug4.b(sb.toString());
        }
    }

    public static void c(xqe xqeVar, String str) {
        if (xqeVar != null) {
            xqeVar.d.add(new wqe(xqeVar, str));
        }
    }

    public static wqe d(xqe xqeVar, String str) {
        if (xqeVar != null) {
            wqe wqeVar = new wqe(xqeVar, str);
            xqeVar.d.add(wqeVar);
            return wqeVar;
        }
        return null;
    }
}
