package defpackage;
public final class xbd {
    public static final xbd c;
    public static final xbd d;
    public static final xbd e;
    public static final xbd f;
    public static final xbd[] h;
    public static final p64 n;
    public final char a;
    public final char b;

    static {
        xbd xbdVar = new xbd("OBJ", 0, '{', '}');
        c = xbdVar;
        xbd xbdVar2 = new xbd("LIST", 1, '[', ']');
        d = xbdVar2;
        xbd xbdVar3 = new xbd("MAP", 2, '{', '}');
        e = xbdVar3;
        xbd xbdVar4 = new xbd("POLY_OBJ", 3, '[', ']');
        f = xbdVar4;
        xbd[] xbdVarArr = {xbdVar, xbdVar2, xbdVar3, xbdVar4};
        h = xbdVarArr;
        n = new p64(xbdVarArr);
    }

    public xbd(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static xbd valueOf(String str) {
        return (xbd) Enum.valueOf(xbd.class, str);
    }

    public static xbd[] values() {
        return (xbd[]) h.clone();
    }
}
