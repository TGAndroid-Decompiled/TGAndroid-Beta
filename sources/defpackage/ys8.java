package defpackage;

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
public final class ys8 extends zy4 {
    private static final ys8 DEFAULT_INSTANCE;
    private static volatile u68 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private zq6 preferences_ = zq6.b;

    static {
        ys8 ys8Var = new ys8();
        DEFAULT_INSTANCE = ys8Var;
        zy4.j(ys8.class, ys8Var);
    }

    public static ws8 n() {
        return (ws8) ((xy4) DEFAULT_INSTANCE.c(5));
    }

    public static ys8 o(FileInputStream fileInputStream) {
        ys8 ys8Var = DEFAULT_INSTANCE;
        gn2 gn2Var = new gn2(fileInputStream);
        ta4 a = ta4.a();
        zy4 i = ys8Var.i();
        try {
            t59 t59Var = t59.c;
            t59Var.getClass();
            c3a a2 = t59Var.a(i.getClass());
            lg0 lg0Var = gn2Var.b;
            if (lg0Var == null) {
                lg0Var = new lg0(gn2Var);
            }
            a2.h(i, lg0Var, a);
            a2.c(i);
            if (zy4.f(i, true)) {
                return (ys8) i;
            }
            throw new IOException(new ljc().getMessage());
        } catch (ljc e) {
            throw new IOException(e.getMessage());
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof ly5) {
                throw ((ly5) e2.getCause());
            }
            throw e2;
        } catch (ly5 e3) {
            if (e3.a) {
                throw new IOException(e3.getMessage(), e3);
            }
            throw e3;
        } catch (IOException e4) {
            if (e4.getCause() instanceof ly5) {
                throw ((ly5) e4.getCause());
            }
            throw new IOException(e4.getMessage(), e4);
        }
    }

    @Override
    public final Object c(int i) {
        u68 u68Var;
        switch (ct8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new xb9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", xs8.a});
            case 3:
                return new ys8();
            case 4:
                return new xy4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                u68 u68Var2 = PARSER;
                if (u68Var2 == null) {
                    synchronized (ys8.class) {
                        u68 u68Var3 = PARSER;
                        u68Var = u68Var3;
                        if (u68Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            u68Var = obj;
                        }
                    }
                    return u68Var;
                }
                return u68Var2;
            default:
                xad.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final zq6 m() {
        zq6 zq6Var = this.preferences_;
        if (!zq6Var.a) {
            zq6 c = zq6Var.c();
            this.preferences_ = c;
            return c;
        }
        return zq6Var;
    }
}
