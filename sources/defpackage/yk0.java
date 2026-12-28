package defpackage;

import java.lang.ref.WeakReference;
public final class yk0 implements Runnable {
    public final byte a;
    public final WeakReference b;

    public yk0(kl0 kl0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(kl0Var);
                return;
            default:
                this.b = new WeakReference(kl0Var);
                return;
        }
    }

    @Override
    public final void run() {
        byte b = this.a;
        WeakReference weakReference = this.b;
        switch (b) {
            case 0:
                if (weakReference.get() != null) {
                    ((zk0) weakReference.get()).Y();
                    return;
                }
                return;
            case 1:
                if (weakReference.get() != null) {
                    ((kl0) weakReference.get()).n = false;
                    return;
                }
                return;
            default:
                if (weakReference.get() != null) {
                    ((kl0) weakReference.get()).o = false;
                    return;
                }
                return;
        }
    }

    public yk0(zk0 zk0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(zk0Var);
    }
}
