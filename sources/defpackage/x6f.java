package defpackage;
public final class x6f implements Comparable {
    public final int a;
    public final t6f b;

    public x6f(int i, t6f t6fVar) {
        this.a = i;
        this.b = t6fVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((x6f) obj).a);
    }
}
