package defpackage;
public final class wgb implements Runnable {
    public final byte a;
    public final xgb b;

    public wgb(xgb xgbVar, byte b) {
        this.a = b;
        this.b = xgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xgb xgbVar = this.b;
        switch (b) {
            case 0:
                ygb ygbVar = xgbVar.v;
                ygbVar.s = 0;
                ygbVar.requestLayout();
                zgb zgbVar = ygbVar.O;
                zgbVar.L(zgbVar.getWidth(), zgbVar.getHeight());
                zgbVar.requestLayout();
                return;
            case 1:
                ygb ygbVar2 = xgbVar.v;
                ygbVar2.s = 0;
                ygbVar2.requestLayout();
                zgb zgbVar2 = ygbVar2.O;
                zgbVar2.L(zgbVar2.getWidth(), zgbVar2.getHeight());
                zgbVar2.requestLayout();
                return;
            case 2:
                xgbVar.v.post(new wgb(xgbVar, (byte) 3));
                return;
            default:
                xgbVar.v.y = true;
                return;
        }
    }
}
