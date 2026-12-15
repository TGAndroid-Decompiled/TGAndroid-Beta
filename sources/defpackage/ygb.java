package defpackage;
public final class ygb implements Runnable {
    public final byte a;
    public final zgb b;

    public ygb(zgb zgbVar, byte b) {
        this.a = b;
        this.b = zgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zgb zgbVar = this.b;
        switch (b) {
            case 0:
                ahb ahbVar = zgbVar.v;
                ahbVar.s = 0;
                ahbVar.requestLayout();
                bhb bhbVar = ahbVar.L;
                bhbVar.L(bhbVar.getWidth(), bhbVar.getHeight());
                bhbVar.requestLayout();
                return;
            case 1:
                ahb ahbVar2 = zgbVar.v;
                ahbVar2.s = 0;
                ahbVar2.requestLayout();
                bhb bhbVar2 = ahbVar2.L;
                bhbVar2.L(bhbVar2.getWidth(), bhbVar2.getHeight());
                bhbVar2.requestLayout();
                return;
            case 2:
                zgbVar.v.post(new ygb(zgbVar, (byte) 3));
                return;
            default:
                zgbVar.v.y = true;
                return;
        }
    }
}
