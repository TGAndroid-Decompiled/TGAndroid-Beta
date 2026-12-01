package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
public abstract class zic {
    public final os a;
    public final os b;
    public final os c;

    public zic(os osVar, os osVar2, os osVar3) {
        this.a = osVar;
        this.b = osVar2;
        this.c = osVar3;
    }

    public abstract ajc a();

    public final Class b(Class cls) {
        String name = cls.getName();
        os osVar = this.c;
        Class cls2 = (Class) osVar.get(name);
        if (cls2 == null) {
            String name2 = cls.getPackage().getName();
            String simpleName = cls.getSimpleName();
            Class<?> cls3 = Class.forName(name2 + "." + simpleName + "Parcelizer", false, cls.getClassLoader());
            osVar.put(cls.getName(), cls3);
            return cls3;
        }
        return cls2;
    }

    public final Method c(String str) {
        os osVar = this.a;
        Method method = (Method) osVar.get(str);
        if (method == null) {
            System.currentTimeMillis();
            Method declaredMethod = Class.forName(str, true, zic.class.getClassLoader()).getDeclaredMethod("read", zic.class);
            osVar.put(str, declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public final Method d(Class cls) {
        String name = cls.getName();
        os osVar = this.b;
        Method method = (Method) osVar.get(name);
        if (method == null) {
            Class b = b(cls);
            System.currentTimeMillis();
            Method declaredMethod = b.getDeclaredMethod("write", cls, zic.class);
            osVar.put(cls.getName(), declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        if (!e(i2)) {
            return i;
        }
        return ((ajc) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((ajc) this).e.readParcelable(ajc.class.getClassLoader());
    }

    public final bjc h() {
        String readString = ((ajc) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (bjc) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            hic.g("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            hic.g("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            hic.g("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (!(e4.getCause() instanceof RuntimeException)) {
                hic.g("VersionedParcel encountered InvocationTargetException", e4);
                return null;
            }
            throw ((RuntimeException) e4.getCause());
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((ajc) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((ajc) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(bjc bjcVar) {
        if (bjcVar == null) {
            ((ajc) this).e.writeString(null);
            return;
        }
        try {
            ((ajc) this).e.writeString(b(bjcVar.getClass()).getName());
            ajc a = a();
            try {
                d(bjcVar.getClass()).invoke(null, bjcVar, a);
                Parcel parcel = a.e;
                int i = a.i;
                if (i >= 0) {
                    int i2 = a.d.get(i);
                    int dataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(dataPosition - i2);
                    parcel.setDataPosition(dataPosition);
                }
            } catch (ClassNotFoundException e) {
                hic.g("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                hic.g("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                hic.g("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    hic.g("VersionedParcel encountered InvocationTargetException", e4);
                    return;
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            hic.g(bjcVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
