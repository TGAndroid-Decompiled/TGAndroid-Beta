package defpackage;
public final class yl4 implements Runnable {
    public final byte a;
    public final am4 b;
    public final int[] c;

    public yl4(am4 am4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = am4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        am4 am4Var = this.b;
        switch (b) {
            case 0:
                am4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                am4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
