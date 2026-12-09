package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class vz3 extends jte {
    public final jte a;
    public final ThreadPoolExecutor b;

    public vz3(jte jteVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = jteVar;
        this.b = threadPoolExecutor;
    }

    @Override
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override
    public final void b(t7d t7dVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(t7dVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
