package defpackage;
public final class zg1 extends pyb implements Comparable {
    public long s;

    @Override
    public final int compareTo(Object obj) {
        zg1 zg1Var = (zg1) obj;
        if (isEndOfStream() != zg1Var.isEndOfStream()) {
            if (isEndOfStream()) {
                return 1;
            }
            return -1;
        }
        long j = this.e - zg1Var.e;
        if (j == 0) {
            j = this.s - zg1Var.s;
            if (j == 0) {
                return 0;
            }
        }
        if (j > 0) {
            return 1;
        }
        return -1;
    }
}
