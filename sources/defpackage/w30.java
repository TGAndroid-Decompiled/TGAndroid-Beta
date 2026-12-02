package defpackage;
public final class w30 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public w30(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        boolean z;
        e11 e11Var = (e11) this.b;
        Runnable runnable = (Runnable) this.c;
        synchronized (e11Var.g) {
            z = e11Var.h;
        }
        if (!z) {
            runnable.run();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w30.run():void");
    }
}
