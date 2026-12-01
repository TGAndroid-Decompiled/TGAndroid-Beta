package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class zof extends nnf {
    private static final Map zzb = new ConcurrentHashMap();
    protected grf zzc;
    private int zzd;

    public zof() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = grf.e;
    }

    public static hpf b(hpf hpfVar) {
        int i;
        int size = hpfVar.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size << 1;
        }
        return hpfVar.zzg(i);
    }

    public static Object c(Method method, zof zofVar, Object... objArr) {
        try {
            return method.invoke(zofVar, objArr);
        } catch (IllegalAccessException e) {
            hic.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    hic.g("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void e(Class cls, zof zofVar) {
        zofVar.d();
        zzb.put(cls, zofVar);
    }

    public static zof k(Class cls) {
        Map map = zzb;
        zof zofVar = (zof) map.get(cls);
        if (zofVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zofVar = (zof) map.get(cls);
            } catch (ClassNotFoundException e) {
                dt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (zofVar == null) {
            try {
                zof zofVar2 = (zof) ((zof) krf.a.allocateInstance(cls)).h(6, null);
                if (zofVar2 != null) {
                    map.put(cls, zofVar2);
                    return zofVar2;
                }
                nmb.c();
                return null;
            } catch (InstantiationException e2) {
                ska.k(e2);
                return null;
            }
        }
        return zofVar;
    }

    @Override
    public final int a(xqf xqfVar) {
        if (g()) {
            int d = xqfVar.d(this);
            if (d >= 0) {
                return d;
            }
            nmb.g(jm9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int d2 = xqfVar.d(this);
            if (d2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
                return d2;
            }
            nmb.g(jm9.j(d2, "serialized size must be non-negative, was "));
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
        return uqf.c.a(getClass()).b(this, (zof) obj);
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

    public abstract Object h(int i, zof zofVar);

    public final int hashCode() {
        if (!g()) {
            int i = this.zza;
            if (i == 0) {
                int e = uqf.c.a(getClass()).e(this);
                this.zza = e;
                return e;
            }
            return i;
        }
        return uqf.c.a(getClass()).e(this);
    }

    public final int i() {
        if (g()) {
            int d = uqf.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            nmb.g(jm9.j(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = uqf.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | d2;
            return d2;
        }
        nmb.g(jm9.j(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final yof j() {
        return (yof) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = iqf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        iqf.c(this, sb, 0);
        return sb.toString();
    }
}
