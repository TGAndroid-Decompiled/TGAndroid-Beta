package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class xo8 extends xw4 {
    private static final xo8 DEFAULT_INSTANCE;
    private static volatile p28 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private ou5 strings_ = i19.d;

    static {
        xo8 xo8Var = new xo8();
        DEFAULT_INSTANCE = xo8Var;
        xw4.j(xo8.class, xo8Var);
    }

    public static xo8 m() {
        return DEFAULT_INSTANCE;
    }

    public static wo8 o() {
        return (wo8) ((vw4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        p28 p28Var;
        switch (zo8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new n79(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new xo8();
            case 4:
                return new vw4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                p28 p28Var2 = PARSER;
                if (p28Var2 == null) {
                    synchronized (xo8.class) {
                        p28 p28Var3 = PARSER;
                        p28Var = p28Var3;
                        if (p28Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            p28Var = obj;
                        }
                    }
                    return p28Var;
                }
                return p28Var2;
            default:
                u5d.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        ou5 ou5Var = this.strings_;
        boolean z = ((t3) ou5Var).a;
        i19 i19Var = ou5Var;
        if (!z) {
            int size = ou5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            i19 j = ((i19) ou5Var).j(i);
            this.strings_ = j;
            i19Var = j;
        }
        Charset charset = pu5.a;
        if (i19Var instanceof ArrayList) {
            ((ArrayList) i19Var).ensureCapacity(set.size() + i19Var.size());
        }
        int size2 = i19Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (i19Var.size() - size2) + " is null.";
                for (int size3 = i19Var.size() - 1; size3 >= size2; size3--) {
                    i19Var.remove(size3);
                }
                u5d.j(str);
                return;
            }
            i19Var.add(obj);
        }
    }

    public final ou5 n() {
        return this.strings_;
    }
}
