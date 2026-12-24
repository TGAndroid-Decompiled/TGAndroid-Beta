package defpackage;
public final class yxb extends IllegalStateException {
    public final byte a;
    public final int b;

    public yxb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yxb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && yxb.class == obj.getClass()) {
                yxb yxbVar = (yxb) obj;
                if (this.a == yxbVar.a && this.b == yxbVar.b) {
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
