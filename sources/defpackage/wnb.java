package defpackage;

import java.util.ArrayList;
public final class wnb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final vnb a = new xm6();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public wnb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final el0 e() {
        return this.a;
    }

    @Override
    public final void g(mt5 mt5Var) {
        ArrayList arrayList;
        String str;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        ?? xm6Var = new xm6();
        ?? r3 = this.a;
        r3.b(xm6Var);
        ?? xm6Var2 = new xm6();
        xm6Var.b(xm6Var2);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str2 = (String) arrayList2.get(i);
            ?? xm6Var3 = new xm6();
            if (i < arrayList.size()) {
                xm6Var3.h = (cob) arrayList.get(i);
            }
            mt5Var.a(str2.trim(), xm6Var3);
            xm6Var3.g = true;
            xm6Var2.b(xm6Var3);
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
            ?? xm6Var4 = new xm6();
            for (int i4 = 0; i4 < size; i4++) {
                if (i4 < i3.size()) {
                    str = (String) i3.get(i4);
                } else {
                    str = "";
                }
                ?? xm6Var5 = new xm6();
                if (i4 < arrayList.size()) {
                    xm6Var5.h = (cob) arrayList.get(i4);
                }
                mt5Var.a(str.trim(), xm6Var5);
                xm6Var4.b(xm6Var5);
            }
            if (r4 == 0) {
                r4 = new xm6();
                r3.b(r4);
            }
            r4.b(xm6Var4);
            r4 = r4;
        }
    }

    @Override
    public final hm2 h(nr3 nr3Var) {
        if (nr3Var.a.toString().contains("|")) {
            return hm2.a(nr3Var.b);
        }
        return null;
    }
}
