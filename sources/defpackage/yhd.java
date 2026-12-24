package defpackage;
public final class yhd {
    public static final yhd c;
    public static final yhd d;
    public static final yhd e;
    public static final yhd f;
    public static final yhd[] h;
    public static final g74 n;
    public final char a;
    public final char b;

    static {
        yhd yhdVar = new yhd("OBJ", 0, '{', '}');
        c = yhdVar;
        yhd yhdVar2 = new yhd("LIST", 1, '[', ']');
        d = yhdVar2;
        yhd yhdVar3 = new yhd("MAP", 2, '{', '}');
        e = yhdVar3;
        yhd yhdVar4 = new yhd("POLY_OBJ", 3, '[', ']');
        f = yhdVar4;
        yhd[] yhdVarArr = {yhdVar, yhdVar2, yhdVar3, yhdVar4};
        h = yhdVarArr;
        n = new g74(yhdVarArr);
    }

    public yhd(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static yhd valueOf(String str) {
        return (yhd) Enum.valueOf(yhd.class, str);
    }

    public static yhd[] values() {
        return (yhd[]) h.clone();
    }
}
