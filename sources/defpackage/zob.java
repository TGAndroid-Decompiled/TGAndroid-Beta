package defpackage;
public final class zob implements Comparable {
    public final long a;
    public final byte[] b;

    public zob(long j, byte[] bArr) {
        this.a = j;
        this.b = bArr;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((zob) obj).a);
    }
}
