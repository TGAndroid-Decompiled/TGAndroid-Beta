package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class xw4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, xw4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected xec unknownFields;

    public xw4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = xec.f;
    }

    public static xw4 d(Class cls) {
        xw4 xw4Var = defaultInstanceMap.get(cls);
        if (xw4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                xw4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                dt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (xw4Var == null) {
            try {
                xw4 xw4Var2 = (xw4) ((xw4) ifc.a.allocateInstance(cls)).c(6);
                if (xw4Var2 != null) {
                    defaultInstanceMap.put(cls, xw4Var2);
                    return xw4Var2;
                }
                rmb.c();
                return null;
            } catch (InstantiationException e2) {
                wka.k(e2);
                return null;
            }
        }
        return xw4Var;
    }

    public static Object e(Method method, xw4 xw4Var, Object... objArr) {
        try {
            return method.invoke(xw4Var, objArr);
        } catch (IllegalAccessException e) {
            nic.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    nic.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean f(xw4 xw4Var, boolean z) {
        byte byteValue = ((Byte) xw4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        h19 h19Var = h19.c;
        h19Var.getClass();
        boolean d = h19Var.a(xw4Var.getClass()).d(xw4Var);
        if (z) {
            xw4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, xw4 xw4Var) {
        xw4Var.h();
        defaultInstanceMap.put(cls, xw4Var);
    }

    @Override
    public final int a(zy9 zy9Var) {
        int g;
        int g2;
        if (g()) {
            if (zy9Var == null) {
                h19 h19Var = h19.c;
                h19Var.getClass();
                g2 = h19Var.a(getClass()).g(this);
            } else {
                g2 = zy9Var.g(this);
            }
            if (g2 >= 0) {
                return g2;
            }
            rmb.g(nm9.j(g2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (zy9Var == null) {
            h19 h19Var2 = h19.c;
            h19Var2.getClass();
            g = h19Var2.a(getClass()).g(this);
        } else {
            g = zy9Var.g(this);
        }
        k(g);
        return g;
    }

    @Override
    public final void b(am2 am2Var) {
        h19 h19Var = h19.c;
        h19Var.getClass();
        zy9 a = h19Var.a(getClass());
        l25 l25Var = am2Var.a;
        if (l25Var == null) {
            l25Var = new l25(am2Var);
        }
        a.i(this, l25Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        h19 h19Var = h19.c;
        h19Var.getClass();
        return h19Var.a(getClass()).e(this, (xw4) obj);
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
            h19 h19Var = h19.c;
            h19Var.getClass();
            return h19Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i == 0) {
            h19 h19Var2 = h19.c;
            h19Var2.getClass();
            int f = h19Var2.a(getClass()).f(this);
            this.memoizedHashCode = f;
            return f;
        }
        return i;
    }

    public final xw4 i() {
        return (xw4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
        } else {
            rmb.g(nm9.j(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = m77.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        m77.c(this, sb, 0);
        return sb.toString();
    }
}
