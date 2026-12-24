package defpackage;
public final class yib implements Runnable {
    public final byte a;
    public final zib b;

    public yib(zib zibVar, byte b) {
        this.a = b;
        this.b = zibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zib zibVar = this.b;
        switch (b) {
            case 0:
                ajb ajbVar = zibVar.v;
                ajbVar.s = 0;
                ajbVar.requestLayout();
                bjb bjbVar = ajbVar.L;
                bjbVar.L(bjbVar.getWidth(), bjbVar.getHeight());
                bjbVar.requestLayout();
                return;
            case 1:
                ajb ajbVar2 = zibVar.v;
                ajbVar2.s = 0;
                ajbVar2.requestLayout();
                bjb bjbVar2 = ajbVar2.L;
                bjbVar2.L(bjbVar2.getWidth(), bjbVar2.getHeight());
                bjbVar2.requestLayout();
                return;
            case 2:
                zibVar.v.post(new yib(zibVar, (byte) 3));
                return;
            default:
                zibVar.v.y = true;
                return;
        }
    }
}
