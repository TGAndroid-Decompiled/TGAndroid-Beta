package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class wb2 implements Runnable {
    public final byte a;
    public final ec2 b;

    public wb2(ec2 ec2Var, byte b) {
        this.a = b;
        this.b = ec2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ec2 ec2Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = ec2Var.n;
                p5b p5bVar = (p5b) atomicReference.get();
                if (p5bVar != null) {
                    ec2Var.removeView(p5bVar);
                    atomicReference.set(null);
                    return;
                }
                return;
            case 1:
                AtomicReference atomicReference2 = ec2Var.w;
                p5b p5bVar2 = (p5b) atomicReference2.get();
                if (p5bVar2 != null) {
                    ec2Var.removeView(p5bVar2);
                    atomicReference2.set(null);
                    if (!ec2Var.b) {
                        ec2Var.setClipChildren(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                ec2Var.n0 = false;
                ec2Var.l0.c(false);
                if (ec2Var.a()) {
                    ec2Var.f();
                    return;
                }
                return;
        }
    }
}
