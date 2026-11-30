package defpackage;
public final class zab implements Runnable {
    public final byte a;
    public final abb b;

    public zab(abb abbVar, byte b) {
        this.a = b;
        this.b = abbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        abb abbVar = this.b;
        switch (b) {
            case 0:
                bbb bbbVar = abbVar.v;
                bbbVar.s = 0;
                bbbVar.requestLayout();
                cbb cbbVar = bbbVar.L;
                cbbVar.L(cbbVar.getWidth(), cbbVar.getHeight());
                cbbVar.requestLayout();
                return;
            case 1:
                bbb bbbVar2 = abbVar.v;
                bbbVar2.s = 0;
                bbbVar2.requestLayout();
                cbb cbbVar2 = bbbVar2.L;
                cbbVar2.L(cbbVar2.getWidth(), cbbVar2.getHeight());
                cbbVar2.requestLayout();
                return;
            case 2:
                abbVar.v.post(new zab(abbVar, (byte) 3));
                return;
            default:
                abbVar.v.y = true;
                return;
        }
    }
}
