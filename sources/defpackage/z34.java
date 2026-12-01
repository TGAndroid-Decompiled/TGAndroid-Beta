package defpackage;
public final class z34 implements hs5 {
    public final boolean a;

    public z34(boolean z) {
        this.a = z;
    }

    @Override
    public final uq7 b() {
        return null;
    }

    @Override
    public final boolean isActive() {
        return this.a;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Empty{");
        if (this.a) {
            str = "Active";
        } else {
            str = "New";
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
