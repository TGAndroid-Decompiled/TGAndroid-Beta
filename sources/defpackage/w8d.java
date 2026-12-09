package defpackage;
public final class w8d implements Comparable {
    public final int a;
    public final s8d b;

    public w8d(int i, s8d s8dVar) {
        this.a = i;
        this.b = s8dVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((w8d) obj).a);
    }
}
