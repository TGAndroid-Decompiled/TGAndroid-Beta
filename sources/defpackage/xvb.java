package defpackage;
public final class xvb extends IllegalStateException {
    public final byte a;
    public final int b;

    public xvb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xvb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && xvb.class == obj.getClass()) {
                xvb xvbVar = (xvb) obj;
                if (this.a == xvbVar.a && this.b == xvbVar.b) {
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
