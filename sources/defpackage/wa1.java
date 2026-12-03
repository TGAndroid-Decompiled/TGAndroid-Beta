package defpackage;

import java.util.ArrayList;
public final class wa1 {
    public ArrayList a;
    public String b;
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;

    public final String a(String str) {
        String str2;
        String str3;
        String str4;
        String str5 = null;
        if (str.startsWith(this.b)) {
            str4 = this.b;
            str3 = str.substring(str4.length());
        } else {
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    str2 = (String) obj;
                    if (str.startsWith(str2)) {
                        break;
                    }
                } else {
                    str2 = null;
                    break;
                }
            }
            if (str2 != null) {
                str3 = str.substring(str2.length());
                str4 = null;
                str5 = str2;
            } else {
                str3 = str;
                str4 = null;
            }
        }
        ArrayList arrayList2 = this.e;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            String a = ((hx9) obj2).a(str3, str4, str5, true);
            if (a != null) {
                return a;
            }
        }
        ArrayList arrayList3 = this.e;
        int size3 = arrayList3.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            String a2 = ((hx9) obj3).a(str3, str4, str5, false);
            if (a2 != null) {
                return a2;
            }
        }
        if (str4 != null && str3.length() != 0) {
            return jg4.y(str4, " ", str3);
        }
        return str;
    }
}
