package defpackage;

import java.util.Map;
public final class xqd implements m08 {
    public static final xqd b = new xqd((byte) 0);
    public static final xqd c = new xqd((byte) 1);
    public static final xqd d = new xqd((byte) 2);
    public static final xqd e = new xqd((byte) 3);
    public static final xqd f = new xqd((byte) 4);
    public static final xqd g = new xqd((byte) 5);
    public static final xqd h = new xqd((byte) 6);
    public static final xqd i = new xqd((byte) 7);
    public final byte a;

    public xqd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                n08 n08Var = (n08) obj2;
                n08Var.a(drd.f, entry.getKey());
                n08Var.a(drd.g, entry.getValue());
                return;
            case 1:
                n08 n08Var2 = (n08) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                n08 n08Var3 = (n08) obj2;
                n08Var3.a(trd.f, entry2.getKey());
                n08Var3.a(trd.g, entry2.getValue());
                return;
            case 3:
                n08 n08Var4 = (n08) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                n08 n08Var5 = (n08) obj2;
                n08Var5.a(v1e.f, entry3.getKey());
                n08Var5.a(v1e.g, entry3.getValue());
                return;
            case 5:
                n08 n08Var6 = (n08) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                n08 n08Var7 = (n08) obj2;
                n08Var7.a(z3e.f, entry4.getKey());
                n08Var7.a(z3e.g, entry4.getValue());
                return;
            default:
                n08 n08Var8 = (n08) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
