package defpackage;
public final class w06 {
    public static final w06 d = new w06();
    public final oo3 a = new oo3((byte) 14);
    public final yrf b = ypd.a;
    public final ng9 c = new ng9((byte) 26);

    public final Object a(n16 n16Var, String str) {
        byte b;
        n16Var.getClass();
        p9c p9cVar = new p9c(str);
        Object l = new etf(this, rbd.c, p9cVar, n16Var.d()).l(n16Var);
        String str2 = (String) p9cVar.f;
        int i = p9cVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                p9cVar.b = i2;
                b = eyd.a(charAt);
                break;
            }
            i = i2;
        }
        p9cVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        p9c.m(p9cVar, "Expected EOF after parsing, but had " + str.charAt(p9cVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(n16 n16Var, Object obj) {
        char[] cArr;
        Object removeLast;
        n16Var.getClass();
        xk1 xk1Var = new xk1((byte) 1);
        wk1 wk1Var = wk1.c;
        synchronized (wk1Var) {
            xs xsVar = wk1Var.a;
            cArr = null;
            if (xsVar.isEmpty()) {
                removeLast = null;
            } else {
                removeLast = xsVar.removeLast();
            }
            char[] cArr2 = (char[]) removeLast;
            if (cArr2 != null) {
                wk1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        xk1Var.b = cArr;
        try {
            new a40(new m41(xk1Var, (byte) 3), this, rbd.c, new a40[rbd.n.h()]).j(n16Var, obj);
            return xk1Var.toString();
        } finally {
            xk1Var.b();
        }
    }
}
