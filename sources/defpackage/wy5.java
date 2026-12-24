package defpackage;

import java.util.Arrays;
public final class wy5 {
    public final String a;
    public final float b;
    public final int c;
    public final String d;

    public wy5(float f, int i, String str, String str2) {
        int i2 = s4f.a;
        this.a = str == null ? "" : str;
        this.b = f;
        this.c = i;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wy5)) {
            return false;
        }
        wy5 wy5Var = (wy5) obj;
        if (tjf.a(this.a, wy5Var.a) && Float.compare(this.b, wy5Var.b) == 0 && this.c == wy5Var.c && tjf.a(this.d, wy5Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b), Integer.valueOf(this.c), this.d});
    }

    public final String toString() {
        g5e g5eVar = new g5e(wy5.class.getSimpleName(), (byte) 6);
        g5e g5eVar2 = new g5e((byte) 3);
        ((g5e) g5eVar.d).d = g5eVar2;
        g5eVar.d = g5eVar2;
        g5eVar2.c = this.a;
        g5eVar2.b = "text";
        String valueOf = String.valueOf(this.b);
        g5e g5eVar3 = new g5e((byte) 3);
        ((g5e) g5eVar.d).d = g5eVar3;
        g5eVar.d = g5eVar3;
        g5eVar3.c = valueOf;
        g5eVar3.b = "confidence";
        String valueOf2 = String.valueOf(this.c);
        g5e g5eVar4 = new g5e((byte) 3);
        ((g5e) g5eVar.d).d = g5eVar4;
        g5eVar4.c = valueOf2;
        g5eVar4.b = "index";
        g5e g5eVar5 = new g5e((byte) 3);
        g5eVar4.d = g5eVar5;
        g5eVar.d = g5eVar5;
        g5eVar5.c = this.d;
        g5eVar5.b = "mid";
        return g5eVar.toString();
    }
}
