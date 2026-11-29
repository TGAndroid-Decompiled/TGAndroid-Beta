package defpackage;
public final class w2d implements Comparable {
    public final int a;
    public final s2d b;

    public w2d(int i, s2d s2dVar) {
        this.a = i;
        this.b = s2dVar;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((w2d) obj).a);
    }
}
