package defpackage;
public final class wg4 implements Runnable {
    public final byte a;
    public final yg4 b;
    public final int[] c;

    public wg4(yg4 yg4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = yg4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        yg4 yg4Var = this.b;
        switch (b) {
            case 0:
                yg4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                yg4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
