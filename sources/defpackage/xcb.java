package defpackage;
public final class xcb implements Runnable {
    public final byte a;
    public final ycb b;

    public xcb(ycb ycbVar, byte b) {
        this.a = b;
        this.b = ycbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ycb ycbVar = this.b;
        switch (b) {
            case 0:
                zcb zcbVar = ycbVar.v;
                zcbVar.s = 0;
                zcbVar.requestLayout();
                adb adbVar = zcbVar.L;
                adbVar.L(adbVar.getWidth(), adbVar.getHeight());
                adbVar.requestLayout();
                return;
            case 1:
                zcb zcbVar2 = ycbVar.v;
                zcbVar2.s = 0;
                zcbVar2.requestLayout();
                adb adbVar2 = zcbVar2.L;
                adbVar2.L(adbVar2.getWidth(), adbVar2.getHeight());
                adbVar2.requestLayout();
                return;
            case 2:
                ycbVar.v.post(new xcb(ycbVar, (byte) 3));
                return;
            default:
                ycbVar.v.y = true;
                return;
        }
    }
}
