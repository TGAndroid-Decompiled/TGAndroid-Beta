package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class vye extends yoe {
    private static Map<Object, vye> zzd = new ConcurrentHashMap();
    protected zaf zzb;
    private int zzc;

    public vye() {
        this.zza = 0;
        this.zzb = zaf.f;
        this.zzc = -1;
    }

    public static Object e(Method method, vye vyeVar, Object... objArr) {
        try {
            return method.invoke(vyeVar, objArr);
        } catch (IllegalAccessException e) {
            rkc.f("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    rkc.f("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static vye f(Class cls) {
        vye vyeVar = zzd.get(cls);
        if (vyeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                vyeVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                xt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (vyeVar == null) {
            try {
                vye vyeVar2 = (vye) ((vye) sbf.a.allocateInstance(cls)).d(6);
                if (vyeVar2 != null) {
                    zzd.put(cls, vyeVar2);
                    return vyeVar2;
                }
                knb.c();
                return null;
            } catch (InstantiationException e2) {
                cqa.k(e2);
                return null;
            }
        }
        return vyeVar;
    }

    public static void g(Class cls, vye vyeVar) {
        zzd.put(cls, vyeVar);
    }

    public static h0f i() {
        return eze.d;
    }

    @Override
    public final void b(int i) {
        this.zzc = i;
    }

    @Override
    public final int c() {
        return this.zzc;
    }

    public abstract Object d(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        n7f n7fVar = n7f.c;
        n7fVar.getClass();
        return n7fVar.a(getClass()).f(this, (vye) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i == -1) {
            n7f n7fVar = n7f.c;
            n7fVar.getClass();
            int zzb = n7fVar.a(getClass()).zzb(this);
            this.zzc = zzb;
            return zzb;
        }
        return i;
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        n7f n7fVar = n7f.c;
        n7fVar.getClass();
        int g = n7fVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        awd.c(this, sb, 0);
        return sb.toString();
    }
}
