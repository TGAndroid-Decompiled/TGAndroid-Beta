package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class zz6 {
    public ArrayList a = new ArrayList();

    public final void a(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                String str = (String) obj;
                if (str != null) {
                    ArrayList arrayList2 = this.a;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        this.a = arrayList2;
                    }
                    if (!arrayList2.contains(str)) {
                        this.a.add(str);
                    }
                } else {
                    pf6.i("category must not be null");
                    return;
                }
            }
        }
    }

    public final a07 b() {
        if (this.a == null) {
            return a07.c;
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("controlCategories", this.a);
        return new a07(bundle, this.a);
    }

    public final void c(StringBuilder sb) {
        String str;
        if (((Boolean) en4.l(1, this.a)).booleanValue()) {
            str = "</ol>";
        } else {
            str = "</ul>";
        }
        sb.append(str);
    }

    public final void d(StringBuilder sb) {
        while (!this.a.isEmpty()) {
            c(sb);
        }
    }
}
