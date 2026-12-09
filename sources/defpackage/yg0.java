package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class yg0 implements gz2, d03, Serializable {
    private final gz2 completion;

    public yg0(gz2 gz2Var) {
        this.completion = gz2Var;
    }

    public gz2 create(gz2 gz2Var) {
        gz2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public d03 getCallerFrame() {
        gz2 gz2Var = this.completion;
        if (gz2Var instanceof d03) {
            return (d03) gz2Var;
        }
        return null;
    }

    public final gz2 getCompletion() {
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
        pb3 pb3Var = (pb3) getClass().getAnnotation(pb3.class);
        String str2 = null;
        if (pb3Var == null) {
            return null;
        }
        int v = pb3Var.v();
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
                i3 = pb3Var.l()[i];
            }
            an7 an7Var = tod.b;
            an7 an7Var2 = tod.a;
            if (an7Var == null) {
                try {
                    an7 an7Var3 = new an7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    tod.b = an7Var3;
                    an7Var = an7Var3;
                } catch (Exception unused2) {
                    tod.b = an7Var2;
                    an7Var = an7Var2;
                }
            }
            if (an7Var != an7Var2 && (method = an7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = an7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = an7Var.c;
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
                str = pb3Var.c();
            } else {
                str = str2 + '/' + pb3Var.c();
            }
            return new StackTraceElement(str, pb3Var.m(), pb3Var.f(), i3);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
    }

    public Object invokeSuspend(Object obj) {
        f7f.b(obj);
        return whc.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        while (true) {
            yg0 yg0Var = this;
            gz2 gz2Var = yg0Var.completion;
            gz2Var.getClass();
            try {
                obj = yg0Var.invokeSuspend(obj);
                if (obj == c03.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new cm9(th);
            }
            yg0Var.releaseIntercepted();
            if (gz2Var instanceof yg0) {
                this = gz2Var;
            } else {
                gz2Var.resumeWith(obj);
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

    public gz2 create(Object obj, gz2 gz2Var) {
        gz2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
