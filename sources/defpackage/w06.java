package defpackage;

import java.util.concurrent.CancellationException;
public final class w06 extends CancellationException {
    public final transient v06 a;

    public w06(String str, Throwable th, v06 v06Var) {
        super(str);
        this.a = v06Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof w06) {
                w06 w06Var = (w06) obj;
                if (!hx5.a(w06Var.getMessage(), getMessage()) || !hx5.a(w06Var.a, this.a) || !hx5.a(w06Var.getCause(), getCause())) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        int i;
        String message = getMessage();
        message.getClass();
        int hashCode = (this.a.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        if (cause != null) {
            i = cause.hashCode();
        } else {
            i = 0;
        }
        return hashCode + i;
    }

    @Override
    public final String toString() {
        return super.toString() + "; job=" + this.a;
    }
}
