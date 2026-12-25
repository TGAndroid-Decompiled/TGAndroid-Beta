package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class y5g extends m4g {
    private static final Map zzb = new ConcurrentHashMap();
    protected f8g zzc;
    private int zzd;

    public y5g() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = f8g.e;
    }

    public static g6g b(g6g g6gVar) {
        int i;
        int size = g6gVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return g6gVar.zzg(i);
    }

    public static Object c(Method method, y5g y5gVar, Object... objArr) {
        try {
            return method.invoke(y5gVar, objArr);
        } catch (IllegalAccessException e) {
            qac.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    qac.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, y5g y5gVar) {
        y5gVar.d();
        zzb.put(cls, y5gVar);
    }

    public static y5g k(Class cls) {
        Map map = zzb;
        y5g y5gVar = (y5g) map.get(cls);
        if (y5gVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                y5gVar = (y5g) map.get(cls);
            } catch (ClassNotFoundException e) {
                fv3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (y5gVar == null) {
            try {
                y5g y5gVar2 = (y5g) ((y5g) j8g.a.allocateInstance(cls)).h(6, null);
                if (y5gVar2 != null) {
                    map.put(cls, y5gVar2);
                    return y5gVar2;
                }
                qac.e();
                return null;
            } catch (InstantiationException e2) {
                wfa.q(e2);
                return null;
            }
        }
        return y5gVar;
    }

    @Override
    public final int a(w7g w7gVar) {
        if (g()) {
            int d = w7gVar.d(this);
            if (d >= 0) {
                return d;
            }
            qac.g(bxb.i(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int d2 = w7gVar.d(this);
            if (d2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
                return d2;
            }
            qac.g(bxb.i(d2, "serialized size must be non-negative, was "));
            return 0;
        }
        return i;
    }

    public final void d() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return t7g.c.a(getClass()).b(this, (y5g) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean g() {
        if ((this.zzd & Integer.MIN_VALUE) != 0) {
            return true;
        }
        return false;
    }

    public abstract Object h(int i, y5g y5gVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int e = t7g.c.a(getClass()).e(this);
                this.zza = e;
                return e;
            }
            return i;
        }
        return t7g.c.a(getClass()).e(this);
    }

    public final int i() {
        if (g()) {
            int d = t7g.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            qac.g(bxb.i(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = t7g.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        qac.g(bxb.i(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final x5g j() {
        return (x5g) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = h7g.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        h7g.c(this, sb, 0);
        return sb.toString();
    }
}
