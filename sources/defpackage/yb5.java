package defpackage;
public final class yb5 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public yb5(int i, int[] iArr, ui5 ui5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = ui5Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb5.a():void");
    }

    private final void b() {
        kq8 kq8Var = (kq8) this.c;
        kw1 kw1Var = ((tm1) this.d).b;
        int i = kw1.Md;
        int i2 = this.b;
        kw1Var.Ta(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        kq8Var.b(z);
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
