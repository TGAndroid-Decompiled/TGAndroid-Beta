package defpackage;

import java.util.Map;
public final class xkd implements nx7 {
    public static final xkd b = new xkd((byte) 0);
    public static final xkd c = new xkd((byte) 1);
    public static final xkd d = new xkd((byte) 2);
    public static final xkd e = new xkd((byte) 3);
    public static final xkd f = new xkd((byte) 4);
    public static final xkd g = new xkd((byte) 5);
    public static final xkd h = new xkd((byte) 6);
    public static final xkd i = new xkd((byte) 7);
    public final byte a;

    public xkd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                ox7 ox7Var = (ox7) obj2;
                ox7Var.a(dld.f, entry.getKey());
                ox7Var.a(dld.g, entry.getValue());
                return;
            case 1:
                ox7 ox7Var2 = (ox7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                ox7 ox7Var3 = (ox7) obj2;
                ox7Var3.a(tld.f, entry2.getKey());
                ox7Var3.a(tld.g, entry2.getValue());
                return;
            case 3:
                ox7 ox7Var4 = (ox7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                ox7 ox7Var5 = (ox7) obj2;
                ox7Var5.a(tvd.f, entry3.getKey());
                ox7Var5.a(tvd.g, entry3.getValue());
                return;
            case 5:
                ox7 ox7Var6 = (ox7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                ox7 ox7Var7 = (ox7) obj2;
                ox7Var7.a(xxd.f, entry4.getKey());
                ox7Var7.a(xxd.g, entry4.getValue());
                return;
            default:
                ox7 ox7Var8 = (ox7) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
