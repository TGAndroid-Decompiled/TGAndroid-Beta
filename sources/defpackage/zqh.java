package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
public abstract class zqh {
    protected int zza;

    public static void a(List list, List list2) {
        Charset charset = p1i.a;
        list.getClass();
        if (list instanceof n4i) {
            List zzd = ((n4i) list).zzd();
            n4i n4iVar = (n4i) list2;
            int size = list2.size();
            for (Object obj : zzd) {
                if (obj == null) {
                    StringBuilder sb = new StringBuilder(37);
                    sb.append("Element at index ");
                    sb.append(n4iVar.size() - size);
                    sb.append(" is null.");
                    String sb2 = sb.toString();
                    for (int size2 = n4iVar.size() - 1; size2 >= size; size2--) {
                        n4iVar.remove(size2);
                    }
                    scg.i(sb2);
                    return;
                } else if (obj instanceof bwh) {
                    n4iVar.f((bwh) obj);
                } else {
                    n4iVar.add((String) obj);
                }
            }
        } else if (list instanceof h9i) {
            list2.addAll(list);
        } else {
            if ((list2 instanceof ArrayList) && (list instanceof Collection)) {
                ((ArrayList) list2).ensureCapacity(list.size() + list2.size());
            }
            int size3 = list2.size();
            for (Object obj2 : list) {
                if (obj2 == null) {
                    StringBuilder sb3 = new StringBuilder(37);
                    sb3.append("Element at index ");
                    sb3.append(list2.size() - size3);
                    sb3.append(" is null.");
                    String sb4 = sb3.toString();
                    for (int size4 = list2.size() - 1; size4 >= size3; size4--) {
                        list2.remove(size4);
                    }
                    scg.i(sb4);
                    return;
                }
                list2.add(obj2);
            }
        }
    }

    public abstract void b(int i);

    public abstract int c();
}
