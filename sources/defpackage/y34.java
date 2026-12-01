package defpackage;
public final class y34 implements gs5 {
    public final boolean a;

    public y34(boolean z) {
        this.a = z;
    }

    @Override
    public final vq7 b() {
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
