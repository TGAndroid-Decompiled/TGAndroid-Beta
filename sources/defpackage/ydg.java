package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class ydg extends o3g {
    private static final Map zzb = new ConcurrentHashMap();
    protected cqg zzc;
    private int zzd;

    public ydg() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = cqg.f;
    }

    public static final boolean c(ydg ydgVar, boolean z) {
        byte byteValue = ((Byte) ydgVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean e = dmg.c.a(ydgVar.getClass()).e(ydgVar);
        if (z) {
            ydgVar.d(2);
        }
        return e;
    }

    public static ydg h(Class cls) {
        Map map = zzb;
        ydg ydgVar = (ydg) map.get(cls);
        if (ydgVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ydgVar = (ydg) map.get(cls);
            } catch (ClassNotFoundException e) {
                bv3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (ydgVar == null) {
            try {
                ydg ydgVar2 = (ydg) ((ydg) hrg.a.allocateInstance(cls)).d(6);
                if (ydgVar2 != null) {
                    map.put(cls, ydgVar2);
                    return ydgVar2;
                }
                dld.a();
                return null;
            } catch (InstantiationException e2) {
                oga.r(e2);
                return null;
            }
        }
        return ydgVar;
    }

    public static Object i(Method method, ydg ydgVar, Object... objArr) {
        try {
            return method.invoke(ydgVar, objArr);
        } catch (IllegalAccessException e) {
            zwd.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    zwd.h("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static void k(Class cls, ydg ydgVar) {
        ydgVar.j();
        zzb.put(cls, ydgVar);
    }

    @Override
    public final int b(vmg vmgVar) {
        if (m()) {
            int f = vmgVar.f(this);
            if (f >= 0) {
                return f;
            }
            dld.b(ayb.i(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int f2 = vmgVar.f(this);
            if (f2 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
                return f2;
            }
            dld.b(ayb.i(f2, "serialized size must be non-negative, was "));
            return 0;
        }
        return i;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = dmg.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            dld.b(ayb.i(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = dmg.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | f2;
            return f2;
        }
        dld.b(ayb.i(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return dmg.c.a(getClass()).c(this, (ydg) obj);
    }

    public final acg f() {
        return (acg) d(5);
    }

    public final acg g() {
        acg acgVar = (acg) d(5);
        if (!acgVar.a.equals(this)) {
            if (!acgVar.b.m()) {
                ydg ydgVar = (ydg) acgVar.a.d(4);
                dmg.c.a(ydgVar.getClass()).zzg(ydgVar, acgVar.b);
                acgVar.b = ydgVar;
            }
            ydg ydgVar2 = acgVar.b;
            dmg.c.a(ydgVar2.getClass()).zzg(ydgVar2, this);
        }
        return acgVar;
    }

    public final int hashCode() {
        if (!m()) {
            int i = this.zza;
            if (i == 0) {
                int d = dmg.c.a(getClass()).d(this);
                this.zza = d;
                return d;
            }
            return i;
        }
        return dmg.c.a(getClass()).d(this);
    }

    public final void j() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final void l() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean m() {
        if ((this.zzd & Integer.MIN_VALUE) != 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = alg.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        alg.c(this, sb, 0);
        return sb.toString();
    }
}
