package defpackage;
public final class zod {
    public static final zod c;
    public static final zod d;
    public static final zod e;
    public static final zod f;
    public static final zod[] h;
    public static final ea4 n;
    public final char a;
    public final char b;

    static {
        zod zodVar = new zod("OBJ", 0, '{', '}');
        c = zodVar;
        zod zodVar2 = new zod("LIST", 1, '[', ']');
        d = zodVar2;
        zod zodVar3 = new zod("MAP", 2, '{', '}');
        e = zodVar3;
        zod zodVar4 = new zod("POLY_OBJ", 3, '[', ']');
        f = zodVar4;
        zod[] zodVarArr = {zodVar, zodVar2, zodVar3, zodVar4};
        h = zodVarArr;
        n = new ea4(zodVarArr);
    }

    public zod(String str, int i, char c2, char c3) {
        this.a = c2;
        this.b = c3;
    }

    public static zod valueOf(String str) {
        return (zod) Enum.valueOf(zod.class, str);
    }

    public static zod[] values() {
        return (zod[]) h.clone();
    }
}
