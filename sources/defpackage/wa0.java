package defpackage;

import java.util.List;
public final class wa0 {
    public ya0 a;
    public List b;
    public List c;
    public Boolean d;
    public n13 e;
    public List f;
    public int g;
    public byte h;

    public final xa0 a() {
        ya0 ya0Var;
        if (this.h == 1 && (ya0Var = this.a) != null) {
            return new xa0(ya0Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        rfe.b(eu2.o("Missing required properties:", sb));
        return null;
    }
}
