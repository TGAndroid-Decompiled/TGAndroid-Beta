package defpackage;

import java.util.Arrays;
public final class vzd {
    public final adf a;
    public final Boolean b;
    public final bkf c;

    public vzd(ewd ewdVar) {
        this.a = (adf) ewdVar.b;
        this.b = (Boolean) ewdVar.c;
        this.c = (bkf) ewdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vzd)) {
            return false;
        }
        vzd vzdVar = (vzd) obj;
        if (txe.a(this.a, vzdVar.a) && txe.a(this.b, vzdVar.b) && txe.a(null, null) && txe.a(this.c, vzdVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
