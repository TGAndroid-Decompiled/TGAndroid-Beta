package defpackage;
public final class web implements Runnable {
    public final byte a;
    public final xeb b;

    public web(xeb xebVar, byte b) {
        this.a = b;
        this.b = xebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xeb xebVar = this.b;
        switch (b) {
            case 0:
                yeb yebVar = xebVar.v;
                yebVar.s = 0;
                yebVar.requestLayout();
                zeb zebVar = yebVar.L;
                zebVar.L(zebVar.getWidth(), zebVar.getHeight());
                zebVar.requestLayout();
                return;
            case 1:
                yeb yebVar2 = xebVar.v;
                yebVar2.s = 0;
                yebVar2.requestLayout();
                zeb zebVar2 = yebVar2.L;
                zebVar2.L(zebVar2.getWidth(), zebVar2.getHeight());
                zebVar2.requestLayout();
                return;
            case 2:
                xebVar.v.post(new web(xebVar, (byte) 3));
                return;
            default:
                xebVar.v.y = true;
                return;
        }
    }
}
