package defpackage;

import java.util.ArrayList;
public final class xnb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final wnb a = new zm6();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public xnb(ArrayList arrayList, ArrayList arrayList2) {
        this.c = arrayList;
        this.d = arrayList2;
    }

    public static ArrayList i(CharSequence charSequence) {
        String trim = charSequence.toString().trim();
        if (trim.startsWith("|")) {
            trim = trim.substring(1);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < trim.length()) {
            char charAt = trim.charAt(i);
            if (charAt != '\\') {
                if (charAt != '|') {
                    sb.append(charAt);
                } else {
                    arrayList.add(sb.toString());
                    sb.setLength(0);
                }
            } else {
                int i2 = i + 1;
                if (i2 < trim.length() && trim.charAt(i2) == '|') {
                    sb.append('|');
                    i = i2;
                } else {
                    sb.append('\\');
                }
            }
            i++;
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    @Override
    public final void a(CharSequence charSequence) {
        if (this.e) {
            this.e = false;
        } else {
            this.b.add(charSequence);
        }
    }

    @Override
    public final fl0 e() {
        return this.a;
    }

    @Override
    public final void g(ot5 ot5Var) {
        ArrayList arrayList;
        String str;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        ?? zm6Var = new zm6();
        ?? r3 = this.a;
        r3.b(zm6Var);
        ?? zm6Var2 = new zm6();
        zm6Var.b(zm6Var2);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str2 = (String) arrayList2.get(i);
            ?? zm6Var3 = new zm6();
            if (i < arrayList.size()) {
                zm6Var3.h = (dob) arrayList.get(i);
            }
            ot5Var.a(str2.trim(), zm6Var3);
            zm6Var3.g = true;
            zm6Var2.b(zm6Var3);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        ?? r4 = 0;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            ?? zm6Var4 = new zm6();
            for (int i4 = 0; i4 < size; i4++) {
                if (i4 < i3.size()) {
                    str = (String) i3.get(i4);
                } else {
                    str = "";
                }
                ?? zm6Var5 = new zm6();
                if (i4 < arrayList.size()) {
                    zm6Var5.h = (dob) arrayList.get(i4);
                }
                ot5Var.a(str.trim(), zm6Var5);
                zm6Var4.b(zm6Var5);
            }
            if (r4 == 0) {
                r4 = new zm6();
                r3.b(r4);
            }
            r4.b(zm6Var4);
            r4 = r4;
        }
    }

    @Override
    public final im2 h(or3 or3Var) {
        if (or3Var.a.toString().contains("|")) {
            return im2.a(or3Var.b);
        }
        return null;
    }
}
