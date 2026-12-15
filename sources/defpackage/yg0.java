package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class yg0 implements qz2, n03, Serializable {
    private final qz2 completion;

    public yg0(qz2 qz2Var) {
        this.completion = qz2Var;
    }

    public qz2 create(qz2 qz2Var) {
        qz2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public n03 getCallerFrame() {
        qz2 qz2Var = this.completion;
        if (qz2Var instanceof n03) {
            return (n03) qz2Var;
        }
        return null;
    }

    public final qz2 getCompletion() {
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
        bc3 bc3Var = (bc3) getClass().getAnnotation(bc3.class);
        String str2 = null;
        if (bc3Var == null) {
            return null;
        }
        int v = bc3Var.v();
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
                i3 = bc3Var.l()[i];
            }
            qn7 qn7Var = sqd.b;
            qn7 qn7Var2 = sqd.a;
            if (qn7Var == null) {
                try {
                    qn7 qn7Var3 = new qn7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    sqd.b = qn7Var3;
                    qn7Var = qn7Var3;
                } catch (Exception unused2) {
                    sqd.b = qn7Var2;
                    qn7Var = qn7Var2;
                }
            }
            if (qn7Var != qn7Var2 && (method = qn7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = qn7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = qn7Var.c;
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
                str = bc3Var.c();
            } else {
                str = str2 + '/' + bc3Var.c();
            }
            return new StackTraceElement(str, bc3Var.m(), bc3Var.f(), i3);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
    }

    public Object invokeSuspend(Object obj) {
        e9f.b(obj);
        return qjc.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        while (true) {
            yg0 yg0Var = this;
            qz2 qz2Var = yg0Var.completion;
            qz2Var.getClass();
            try {
                obj = yg0Var.invokeSuspend(obj);
                if (obj == m03.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new dn9(th);
            }
            yg0Var.releaseIntercepted();
            if (qz2Var instanceof yg0) {
                this = qz2Var;
            } else {
                qz2Var.resumeWith(obj);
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

    public qz2 create(Object obj, qz2 qz2Var) {
        qz2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
