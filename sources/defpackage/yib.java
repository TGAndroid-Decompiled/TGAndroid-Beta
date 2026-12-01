package defpackage;
public final class yib extends IllegalStateException {
    public final byte a;
    public final int b;

    public yib(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yib.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && yib.class == obj.getClass()) {
                yib yibVar = (yib) obj;
                if (this.a == yibVar.a && this.b == yibVar.b) {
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
