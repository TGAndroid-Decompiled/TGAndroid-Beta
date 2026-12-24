package defpackage;
public final class zqb implements Comparable {
    public final long a;
    public final byte[] b;

    public zqb(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((zqb) obj).a);
    }
}
