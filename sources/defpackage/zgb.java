package defpackage;
public final class zgb extends IllegalStateException {
    public final byte a;
    public final int b;

    public zgb(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zgb.<init>(int, int):void");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && zgb.class == obj.getClass()) {
                zgb zgbVar = (zgb) obj;
                if (this.a == zgbVar.a && this.b == zgbVar.b) {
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
