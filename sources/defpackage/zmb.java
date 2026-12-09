package defpackage;
public final class zmb implements Comparable {
    public final long a;
    public final byte[] b;

    public zmb(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((zmb) obj).a);
    }
}
