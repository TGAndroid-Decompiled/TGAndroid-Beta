package defpackage;
public final class yb5 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public yb5(int i, int[] iArr, b76 b76Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = b76Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb5.a():void");
    }

    private final void b() {
        aq8 aq8Var = (aq8) this.c;
        hw1 hw1Var = ((qm1) this.d).b;
        int i = hw1.Qd;
        int i2 = this.b;
        hw1Var.Ua(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        aq8Var.b(z);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb5.run():void");
    }

    public yb5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public yb5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
