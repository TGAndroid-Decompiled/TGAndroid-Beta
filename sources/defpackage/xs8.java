package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class xs8 extends xy4 {
    private static final xs8 DEFAULT_INSTANCE;
    private static volatile r68 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private vx5 strings_ = r59.d;

    static {
        xs8 xs8Var = new xs8();
        DEFAULT_INSTANCE = xs8Var;
        xy4.j(xs8.class, xs8Var);
    }

    public static xs8 m() {
        return DEFAULT_INSTANCE;
    }

    public static ws8 o() {
        return (ws8) ((vy4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        r68 r68Var;
        switch (zs8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new ub9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new xs8();
            case 4:
                return new vy4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                r68 r68Var2 = PARSER;
                if (r68Var2 == null) {
                    synchronized (xs8.class) {
                        r68 r68Var3 = PARSER;
                        r68Var = r68Var3;
                        if (r68Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            r68Var = obj;
                        }
                    }
                    return r68Var;
                }
                return r68Var2;
            default:
                oad.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        vx5 vx5Var = this.strings_;
        boolean z = ((t3) vx5Var).a;
        r59 r59Var = vx5Var;
        if (!z) {
            int size = vx5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            r59 j = ((r59) vx5Var).j(i);
            this.strings_ = j;
            r59Var = j;
        }
        Charset charset = wx5.a;
        if (r59Var instanceof ArrayList) {
            ((ArrayList) r59Var).ensureCapacity(set.size() + r59Var.size());
        }
        int size2 = r59Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (r59Var.size() - size2) + " is null.";
                for (int size3 = r59Var.size() - 1; size3 >= size2; size3--) {
                    r59Var.remove(size3);
                }
                oad.f(str);
                return;
            }
            r59Var.add(obj);
        }
    }

    public final vx5 n() {
        return this.strings_;
    }
}
