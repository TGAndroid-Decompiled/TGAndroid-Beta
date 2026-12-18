package defpackage;
public final class wob implements Runnable {
    public final byte a;
    public final xob b;

    public wob(xob xobVar, byte b) {
        this.a = b;
        this.b = xobVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xob xobVar = this.b;
        switch (b) {
            case 0:
                yob yobVar = xobVar.v;
                yobVar.s = 0;
                yobVar.requestLayout();
                zob zobVar = yobVar.O;
                zobVar.L(zobVar.getWidth(), zobVar.getHeight());
                zobVar.requestLayout();
                return;
            case 1:
                yob yobVar2 = xobVar.v;
                yobVar2.s = 0;
                yobVar2.requestLayout();
                zob zobVar2 = yobVar2.O;
                zobVar2.L(zobVar2.getWidth(), zobVar2.getHeight());
                zobVar2.requestLayout();
                return;
            case 2:
                xobVar.v.post(new wob(xobVar, (byte) 3));
                return;
            default:
                xobVar.v.y = true;
                return;
        }
    }
}
