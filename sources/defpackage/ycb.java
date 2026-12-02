package defpackage;
public final class ycb implements Runnable {
    public final byte a;
    public final zcb b;

    public ycb(zcb zcbVar, byte b) {
        this.a = b;
        this.b = zcbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zcb zcbVar = this.b;
        switch (b) {
            case 0:
                adb adbVar = zcbVar.v;
                adbVar.s = 0;
                adbVar.requestLayout();
                bdb bdbVar = adbVar.L;
                bdbVar.L(bdbVar.getWidth(), bdbVar.getHeight());
                bdbVar.requestLayout();
                return;
            case 1:
                adb adbVar2 = zcbVar.v;
                adbVar2.s = 0;
                adbVar2.requestLayout();
                bdb bdbVar2 = adbVar2.L;
                bdbVar2.L(bdbVar2.getWidth(), bdbVar2.getHeight());
                bdbVar2.requestLayout();
                return;
            case 2:
                zcbVar.v.post(new ycb(zcbVar, (byte) 3));
                return;
            default:
                zcbVar.v.y = true;
                return;
        }
    }
}
