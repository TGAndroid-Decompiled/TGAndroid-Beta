package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class w8g extends g8g {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public w8g(xe6 xe6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = xe6Var;
    }

    @Override
    public final void a(Status status) {
        this.b.trySetException(new np(status));
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override
    public final void c(uk9 uk9Var, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(y7g y7gVar) {
        try {
            k(y7gVar);
        } catch (DeadObjectException e) {
            a(b9g.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(b9g.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final tc4[] f(y7g y7gVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((k8g) obj).a.b;
            default:
                k8g k8gVar = (k8g) y7gVar.f.get((xe6) obj);
                if (k8gVar == null) {
                    return null;
                }
                return k8gVar.a.b;
        }
    }

    @Override
    public final boolean g(y7g y7gVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((k8g) obj).a.c;
            default:
                k8g k8gVar = (k8g) y7gVar.f.get((xe6) obj);
                if (k8gVar != null && k8gVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(y7g y7gVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((k8g) obj).a.d;
            default:
                k8g k8gVar = (k8g) y7gVar.f.get((xe6) obj);
                if (k8gVar != null) {
                    return k8gVar.a.d;
                }
                return -1;
        }
    }

    public final void k(y7g y7gVar) {
        switch (this.c) {
            case 0:
                k8g k8gVar = (k8g) this.d;
                l8g l8gVar = k8gVar.a;
                l8gVar.e.a.accept(y7gVar.b, this.b);
                xe6 xe6Var = l8gVar.a.b;
                if (xe6Var != null) {
                    y7gVar.f.put(xe6Var, k8gVar);
                    return;
                }
                return;
            default:
                k8g k8gVar2 = (k8g) y7gVar.f.remove((xe6) this.d);
                if (k8gVar2 != null) {
                    ((dj9) k8gVar2.b.c).b.accept(y7gVar.b, this.b);
                    k8gVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public w8g(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public w8g(k8g k8gVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = k8gVar;
    }

    private final void i(uk9 uk9Var, boolean z) {
    }

    private final void j(uk9 uk9Var, boolean z) {
    }
}
