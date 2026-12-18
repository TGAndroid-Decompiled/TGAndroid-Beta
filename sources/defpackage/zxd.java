package defpackage;

import java.util.Map;
public final class zxd implements j58 {
    public static final zxd b = new zxd((byte) 0);
    public static final zxd c = new zxd((byte) 1);
    public static final zxd d = new zxd((byte) 2);
    public static final zxd e = new zxd((byte) 3);
    public static final zxd f = new zxd((byte) 4);
    public static final zxd g = new zxd((byte) 5);
    public static final zxd h = new zxd((byte) 6);
    public static final zxd i = new zxd((byte) 7);
    public final byte a;

    public zxd(byte b2) {
        this.a = b2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                k58 k58Var = (k58) obj2;
                k58Var.a(fyd.f, entry.getKey());
                k58Var.a(fyd.g, entry.getValue());
                return;
            case 1:
                k58 k58Var2 = (k58) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                k58 k58Var3 = (k58) obj2;
                k58Var3.a(vyd.f, entry2.getKey());
                k58Var3.a(vyd.g, entry2.getValue());
                return;
            case 3:
                k58 k58Var4 = (k58) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                k58 k58Var5 = (k58) obj2;
                k58Var5.a(r8e.f, entry3.getKey());
                k58Var5.a(r8e.g, entry3.getValue());
                return;
            case 5:
                k58 k58Var6 = (k58) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                k58 k58Var7 = (k58) obj2;
                k58Var7.a(vae.f, entry4.getKey());
                k58Var7.a(vae.g, entry4.getValue());
                return;
            default:
                k58 k58Var8 = (k58) obj2;
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
