package defpackage;
public final class znf implements mj1 {
    public final s8f a;

    public znf(s8f s8fVar) {
        this.a = s8fVar;
    }

    @Override
    public final void a(mqf mqfVar) {
        g4h.i(mqfVar, "channel must not be null");
    }

    @Override
    public final void b(mqf mqfVar) {
        g4h.i(mqfVar, "channel must not be null");
    }

    @Override
    public final void c(mqf mqfVar) {
        g4h.i(mqfVar, "channel must not be null");
    }

    @Override
    public final void d(mqf mqfVar) {
        g4h.i(mqfVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && znf.class == obj.getClass() && this.a == ((znf) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
