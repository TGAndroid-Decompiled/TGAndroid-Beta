package defpackage;
public final class z12 extends so {
    public final byte b;
    public final o22 c;

    public z12(o22 o22Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = o22Var;
                super("openProgress", (byte) 0);
                return;
            default:
                this.c = o22Var;
                return;
        }
    }

    @Override
    public final void c(java.lang.Object r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z12.c(java.lang.Object, float):void");
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                g22 g22Var = (g22) obj;
                return Float.valueOf(this.c.X1);
            default:
                o22 o22Var = (o22) obj;
                return Float.valueOf(0.0f);
        }
    }
}
