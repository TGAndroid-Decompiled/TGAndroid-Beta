package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Map;
public abstract class zy4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, zy4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected yjc unknownFields;

    public zy4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = yjc.f;
    }

    public static zy4 d(Class cls) {
        zy4 zy4Var = defaultInstanceMap.get(cls);
        if (zy4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zy4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                vu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (zy4Var == null) {
            try {
                zy4 zy4Var2 = (zy4) ((zy4) jkc.a.allocateInstance(cls)).c(6);
                if (zy4Var2 != null) {
                    defaultInstanceMap.put(cls, zy4Var2);
                    return zy4Var2;
                }
                prb.a();
                return null;
            } catch (InstantiationException e2) {
                jja.l(e2);
                return null;
            }
        }
        return zy4Var;
    }

    public static Object e(Method method, zy4 zy4Var, Object... objArr) {
        try {
            return method.invoke(zy4Var, objArr);
        } catch (IllegalAccessException e) {
            nfc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    nfc.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean f(zy4 zy4Var, boolean z) {
        byte byteValue = ((Byte) zy4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        t59 t59Var = t59.c;
        t59Var.getClass();
        boolean d = t59Var.a(zy4Var.getClass()).d(zy4Var);
        if (z) {
            zy4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, zy4 zy4Var) {
        zy4Var.h();
        defaultInstanceMap.put(cls, zy4Var);
    }

    @Override
    public final int a(c3a c3aVar) {
        int g;
        int g2;
        if (g()) {
            if (c3aVar == null) {
                t59 t59Var = t59.c;
                t59Var.getClass();
                g2 = t59Var.a(getClass()).g(this);
            } else {
                g2 = c3aVar.g(this);
            }
            if (g2 >= 0) {
                return g2;
            }
            prb.b(ps9.j(g2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (c3aVar == null) {
            t59 t59Var2 = t59.c;
            t59Var2.getClass();
            g = t59Var2.a(getClass()).g(this);
        } else {
            g = c3aVar.g(this);
        }
        k(g);
        return g;
    }

    @Override
    public final void b(jn2 jn2Var) {
        t59 t59Var = t59.c;
        t59Var.getClass();
        c3a a = t59Var.a(getClass());
        xi9 xi9Var = jn2Var.a;
        xi9 xi9Var2 = xi9Var;
        if (xi9Var == null) {
            ?? obj = new Object();
            Charset charset = yx5.a;
            obj.a = jn2Var;
            jn2Var.a = obj;
            xi9Var2 = obj;
        }
        a.i(this, xi9Var2);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        t59 t59Var = t59.c;
        t59Var.getClass();
        return t59Var.a(getClass()).e(this, (zy4) obj);
    }

    public final boolean g() {
        if ((this.memoizedSerializedSize & Integer.MIN_VALUE) != 0) {
            return true;
        }
        return false;
    }

    public final void h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            t59 t59Var = t59.c;
            t59Var.getClass();
            return t59Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i == 0) {
            t59 t59Var2 = t59.c;
            t59Var2.getClass();
            int f = t59Var2.a(getClass()).f(this);
            this.memoizedHashCode = f;
            return f;
        }
        return i;
    }

    public final zy4 i() {
        return (zy4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
        } else {
            prb.b(ps9.j(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = na7.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        na7.c(this, sb, 0);
        return sb.toString();
    }
}
