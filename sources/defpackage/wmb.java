package defpackage;
public final class wmb implements Runnable {
    public final byte a;
    public final jnb b;

    public wmb(jnb jnbVar, byte b) {
        this.a = b;
        this.b = jnbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jnb jnbVar = this.b;
        switch (b) {
            case 0:
                jnbVar.m1.f();
                return;
            case 1:
                jnbVar.m1.f();
                return;
            case 2:
                jnbVar.dismiss();
                i57.e0(jnbVar.a).j2(jnbVar.getContext(), jnbVar.L1, 1, jnbVar.E1, false, false);
                return;
            case 3:
                cq7.w1(jnbVar.a).N3("stickers", jnbVar.E1, 1, null);
                return;
            default:
                jnbVar.dismiss();
                i57.e0(jnbVar.a).j2(jnbVar.getContext(), jnbVar.L1, 1, jnbVar.E1, false, false);
                return;
        }
    }
}
