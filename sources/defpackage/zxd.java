package defpackage;

import java.util.Arrays;
import java.util.HashMap;
public class zxd {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public zxd(String str, byte b) {
        this.a = b;
        switch (b) {
            case 7:
                zxd zxdVar = new zxd((byte) 1);
                this.c = zxdVar;
                this.d = zxdVar;
                this.b = str;
                return;
            default:
                bn9 bn9Var = new bn9((byte) 29);
                this.c = bn9Var;
                this.d = bn9Var;
                this.b = str;
                return;
        }
    }

    public final void a(int i, String str, String str2) {
        ((HashMap) this.b).put(str, str2);
        ((HashMap) this.c).put(str2, str);
        ((HashMap) this.d).put(str, Integer.valueOf(i));
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                bn9 bn9Var = (bn9) ((bn9) this.c).d;
                while (bn9Var != null) {
                    Object obj = bn9Var.c;
                    sb.append(str);
                    String str2 = (String) bn9Var.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj != null && obj.getClass().isArray()) {
                        String deepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    } else {
                        sb.append(obj);
                    }
                    bn9Var = (bn9) bn9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 7:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                zxd zxdVar = (zxd) ((zxd) this.c).d;
                while (zxdVar != null) {
                    Object obj2 = zxdVar.c;
                    sb2.append(str);
                    String str3 = (String) zxdVar.b;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append('=');
                    }
                    if (obj2 != null && obj2.getClass().isArray()) {
                        String deepToString2 = Arrays.deepToString(new Object[]{obj2});
                        sb2.append((CharSequence) deepToString2, 1, deepToString2.length() - 1);
                    } else {
                        sb2.append(obj2);
                    }
                    zxdVar = (zxd) zxdVar.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public zxd() {
        this.a = (byte) 0;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }

    public zxd(byte b) {
        this.a = b;
    }
}
