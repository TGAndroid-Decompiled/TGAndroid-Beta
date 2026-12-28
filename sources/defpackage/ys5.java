package defpackage;

import java.util.Arrays;
public final class ys5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public ys5(float f, int i, String str, String str2) {
        int i2 = feh.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ys5)) {
            return false;
        }
        ys5 ys5Var = (ys5) obj;
        if (tth.a(this.a, ys5Var.a) && Float.compare(this.b, ys5Var.b) == 0 && this.c == ys5Var.c && tth.a(this.d, ys5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        y7g y7gVar = new y7g(ys5.class.getSimpleName(), (byte) 11);
        y7g y7gVar2 = new y7g((byte) 8);
        ((y7g) y7gVar.d).d = y7gVar2;
        y7gVar.d = y7gVar2;
        y7gVar2.b = this.a;
        y7gVar2.c = "text";
        String valueOf = String.valueOf(this.b);
        y7g y7gVar3 = new y7g((byte) 8);
        ((y7g) y7gVar.d).d = y7gVar3;
        y7gVar.d = y7gVar3;
        y7gVar3.b = valueOf;
        y7gVar3.c = "confidence";
        String valueOf2 = String.valueOf(this.c);
        y7g y7gVar4 = new y7g((byte) 8);
        ((y7g) y7gVar.d).d = y7gVar4;
        y7gVar4.b = valueOf2;
        y7gVar4.c = "index";
        y7g y7gVar5 = new y7g((byte) 8);
        y7gVar4.d = y7gVar5;
        y7gVar.d = y7gVar5;
        y7gVar5.b = this.d;
        y7gVar5.c = "mid";
        return y7gVar.toString();
    }
}
