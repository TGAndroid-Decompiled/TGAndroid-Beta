package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class yg0 implements dz2, a03, Serializable {
    private final dz2 completion;

    public yg0(dz2 dz2Var) {
        this.completion = dz2Var;
    }

    public dz2 create(dz2 dz2Var) {
        dz2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public a03 getCallerFrame() {
        dz2 dz2Var = this.completion;
        if (dz2Var instanceof a03) {
            return (a03) dz2Var;
        }
        return null;
    }

    public final dz2 getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        Object obj;
        Integer num;
        int i2;
        nb3 nb3Var = (nb3) getClass().getAnnotation(nb3.class);
        String str2 = null;
        if (nb3Var == null) {
            return null;
        }
        int v = nb3Var.v();
        if (v <= 1) {
            int i3 = -1;
            try {
                Field declaredField = getClass().getDeclaredField("label");
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(this);
                if (obj2 instanceof Integer) {
                    num = (Integer) obj2;
                } else {
                    num = null;
                }
                if (num != null) {
                    i2 = num.intValue();
                } else {
                    i2 = 0;
                }
                i = i2 - 1;
            } catch (Exception unused) {
                i = -1;
            }
            if (i >= 0) {
                i3 = nb3Var.l()[i];
            }
            nm7 nm7Var = mod.b;
            nm7 nm7Var2 = mod.a;
            if (nm7Var == null) {
                try {
                    nm7 nm7Var3 = new nm7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    mod.b = nm7Var3;
                    nm7Var = nm7Var3;
                } catch (Exception unused2) {
                    mod.b = nm7Var2;
                    nm7Var = nm7Var2;
                }
            }
            if (nm7Var != nm7Var2 && (method = nm7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = nm7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = nm7Var.c;
                if (method3 != null) {
                    obj = method3.invoke(invoke2, null);
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str2 = obj;
                }
            }
            if (str2 == null) {
                str = nb3Var.c();
            } else {
                str = str2 + '/' + nb3Var.c();
            }
            return new StackTraceElement(str, nb3Var.m(), nb3Var.f(), i3);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
    }

    public Object invokeSuspend(Object obj) {
        w6f.b(obj);
        return mhc.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        while (true) {
            yg0 yg0Var = this;
            dz2 dz2Var = yg0Var.completion;
            dz2Var.getClass();
            try {
                obj = yg0Var.invokeSuspend(obj);
                if (obj == zz2.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new ul9(th);
            }
            yg0Var.releaseIntercepted();
            if (dz2Var instanceof yg0) {
                this = dz2Var;
            } else {
                dz2Var.resumeWith(obj);
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public dz2 create(Object obj, dz2 dz2Var) {
        dz2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
