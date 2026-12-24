package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class xxf extends lwf {
    private static final Map zzb = new ConcurrentHashMap();
    protected e0g zzc;
    private int zzd;

    public xxf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = e0g.e;
    }

    public static fyf b(fyf fyfVar) {
        int i;
        int size = fyfVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return fyfVar.zzg(i);
    }

    public static Object c(Method method, xxf xxfVar, Object... objArr) {
        try {
            return method.invoke(xxfVar, objArr);
        } catch (IllegalAccessException e) {
            xhc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    xhc.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, xxf xxfVar) {
        xxfVar.d();
        zzb.put(cls, xxfVar);
    }

    public static xxf k(Class cls) {
        Map map = zzb;
        xxf xxfVar = (xxf) map.get(cls);
        if (xxfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                xxfVar = (xxf) map.get(cls);
            } catch (ClassNotFoundException e) {
                xu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (xxfVar == null) {
            try {
                xxf xxfVar2 = (xxf) ((xxf) i0g.a.allocateInstance(cls)).h(6, null);
                if (xxfVar2 != null) {
                    map.put(cls, xxfVar2);
                    return xxfVar2;
                }
                cub.a();
                return null;
            } catch (InstantiationException e2) {
                ila.m(e2);
                return null;
            }
        }
        return xxfVar;
    }

    @Override
    public final int a(vzf vzfVar) {
        if (g()) {
            int d = vzfVar.d(this);
            if (d >= 0) {
                return d;
            }
            cub.b(nu9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int d2 = vzfVar.d(this);
            if (d2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
                return d2;
            }
            cub.b(nu9.k(d2, "serialized size must be non-negative, was "));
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
        return szf.c.a(getClass()).b(this, (xxf) obj);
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

    public abstract Object h(int i, xxf xxfVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int e = szf.c.a(getClass()).e(this);
                this.zza = e;
                return e;
            }
            return i;
        }
        return szf.c.a(getClass()).e(this);
    }

    public final int i() {
        if (g()) {
            int d = szf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            cub.b(nu9.k(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = szf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        cub.b(nu9.k(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final wxf j() {
        return (wxf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = gzf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        gzf.c(this, sb, 0);
        return sb.toString();
    }
}
