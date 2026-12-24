package defpackage;
public final class xf5 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public xf5(int i, int[] iArr, pc6 pc6Var) {
        this.a = (byte) 5;
        this.b = i;
        this.c = iArr;
        this.d = pc6Var;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf5.a():void");
    }

    private final void b() {
        kz8 kz8Var = (kz8) this.c;
        yx1 yx1Var = ((io1) this.d).b;
        int i = yx1.Xd;
        int i2 = this.b;
        yx1Var.ab(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        kz8Var.b(z);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf5.run():void");
    }

    public xf5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public xf5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
