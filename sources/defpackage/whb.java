package defpackage;
public final class whb extends IllegalStateException {
    public final byte a;
    public final int b;

    public whb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.whb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && whb.class == obj.getClass()) {
                whb whbVar = (whb) obj;
                if (this.a == whbVar.a && this.b == whbVar.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
