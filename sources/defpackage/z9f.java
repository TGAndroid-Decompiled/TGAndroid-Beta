package defpackage;
public abstract class z9f {
    public static x6f a;

    public static int a(int i, int i2) {
        if (i2 >= 0) {
            int i3 = i + (i >> 1) + 1;
            if (i3 < i2) {
                i3 = Integer.highestOneBit(i2 - 1) << 1;
            }
            if (i3 < 0) {
                return Integer.MAX_VALUE;
            }
            return i3;
        }
        c17.c("cannot store more than MAX_VALUE elements");
        return 0;
    }

    public static synchronized f9f b(k8f k8fVar) {
        f9f f9fVar;
        synchronized (z9f.class) {
            x6f x6fVar = a;
            if (x6fVar == null) {
                x6fVar = new x6f((byte) 1);
                a = x6fVar;
            }
            f9fVar = (f9f) x6fVar.c(k8fVar);
        }
        return f9fVar;
    }
}
