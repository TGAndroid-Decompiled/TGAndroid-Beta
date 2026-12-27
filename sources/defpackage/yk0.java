package defpackage;
public final class yk0 {
    public int a;
    public int b;
    public String c;

    public static g1 a() {
        ?? obj = new Object();
        obj.b = 0;
        obj.c = "";
        return obj;
    }

    public final String toString() {
        gnf gnfVar;
        int i = this.a;
        int i2 = vsf.a;
        puf pufVar = gnf.c;
        Integer valueOf = Integer.valueOf(i);
        if (!pufVar.containsKey(valueOf)) {
            gnfVar = gnf.RESPONSE_CODE_UNSPECIFIED;
        } else {
            gnfVar = (gnf) pufVar.get(valueOf);
        }
        return qz6.o("Response Code: ", gnfVar.toString(), ", Debug Message: ", this.c);
    }
}
