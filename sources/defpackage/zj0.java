package defpackage;
public final class zj0 {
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
        xog xogVar;
        int i = this.a;
        int i2 = mug.a;
        fwg fwgVar = xog.c;
        Integer valueOf = Integer.valueOf(i);
        if (!fwgVar.containsKey(valueOf)) {
            xogVar = xog.RESPONSE_CODE_UNSPECIFIED;
        } else {
            xogVar = (xog) fwgVar.get(valueOf);
        }
        return zo6.p("Response Code: ", xogVar.toString(), ", Debug Message: ", this.c);
    }
}
