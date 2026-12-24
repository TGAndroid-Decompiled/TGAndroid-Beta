package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class yg0 implements nz2, k03, Serializable {
    private final nz2 completion;

    public yg0(nz2 nz2Var) {
        this.completion = nz2Var;
    }

    public nz2 create(nz2 nz2Var) {
        nz2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override
    public k03 getCallerFrame() {
        nz2 nz2Var = this.completion;
        if (nz2Var instanceof k03) {
            return (k03) nz2Var;
        }
        return null;
    }

    public final nz2 getCompletion() {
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
        wb3 wb3Var = (wb3) getClass().getAnnotation(wb3.class);
        String str2 = null;
        if (wb3Var == null) {
            return null;
        }
        int v = wb3Var.v();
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
                i3 = wb3Var.l()[i];
            }
            so7 so7Var = ztd.b;
            so7 so7Var2 = ztd.a;
            if (so7Var == null) {
                try {
                    so7 so7Var3 = new so7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    ztd.b = so7Var3;
                    so7Var = so7Var3;
                } catch (Exception unused2) {
                    ztd.b = so7Var2;
                    so7Var = so7Var2;
                }
            }
            if (so7Var != so7Var2 && (method = so7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = so7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = so7Var.c;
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
                str = wb3Var.c();
            } else {
                str = str2 + '/' + wb3Var.c();
            }
            return new StackTraceElement(str, wb3Var.m(), wb3Var.f(), i3);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
    }

    public Object invokeSuspend(Object obj) {
        icf.b(obj);
        return emc.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        while (true) {
            yg0 yg0Var = this;
            nz2 nz2Var = yg0Var.completion;
            nz2Var.getClass();
            try {
                obj = yg0Var.invokeSuspend(obj);
                if (obj == j03.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new ap9(th);
            }
            yg0Var.releaseIntercepted();
            if (nz2Var instanceof yg0) {
                this = nz2Var;
            } else {
                nz2Var.resumeWith(obj);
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

    public nz2 create(Object obj, nz2 nz2Var) {
        nz2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
