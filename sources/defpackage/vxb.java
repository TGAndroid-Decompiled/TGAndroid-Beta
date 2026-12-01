package defpackage;

import java.util.ArrayList;
public final class vxb {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public vxb(String str) {
        this.b = str;
    }

    public static void a(uxb uxbVar) {
        if (uxbVar != null) {
            if (uxbVar.b < 0) {
                vxb vxbVar = uxbVar.e;
                int i = vxbVar.a;
                vxbVar.a = i - 1;
                uxbVar.d = i;
            }
            uxbVar.b = System.currentTimeMillis();
        }
    }

    public static void b(vxb vxbVar) {
        if (vxbVar != null) {
            ArrayList arrayList = vxbVar.d;
            long currentTimeMillis = System.currentTimeMillis() - vxbVar.c;
            StringBuilder sb = new StringBuilder(vxbVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((uxb) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            zd4.b(sb.toString());
        }
    }

    public static void c(vxb vxbVar, String str) {
        if (vxbVar != null) {
            vxbVar.d.add(new uxb(vxbVar, str));
        }
    }

    public static uxb d(vxb vxbVar, String str) {
        if (vxbVar != null) {
            uxb uxbVar = new uxb(vxbVar, str);
            vxbVar.d.add(uxbVar);
            return uxbVar;
        }
        return null;
    }
}
