package defpackage;

import java.util.Arrays;
public final class z0e {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public z0e(String str, byte b) {
        this.a = b;
        switch (b) {
            case 5:
                kv9 kv9Var = new kv9((byte) 29, false);
                this.c = kv9Var;
                this.d = kv9Var;
                this.b = str;
                return;
            default:
                kv9 kv9Var2 = new kv9((byte) 27, false);
                this.c = kv9Var2;
                this.d = kv9Var2;
                this.b = str;
                return;
        }
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                kv9 kv9Var = (kv9) ((kv9) this.c).d;
                while (kv9Var != null) {
                    Object obj = kv9Var.c;
                    sb.append(str);
                    String str2 = (String) kv9Var.b;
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
                    kv9Var = (kv9) kv9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 5:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                kv9 kv9Var2 = (kv9) ((kv9) this.c).d;
                while (kv9Var2 != null) {
                    Object obj2 = kv9Var2.c;
                    sb2.append(str);
                    String str3 = (String) kv9Var2.b;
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
                    kv9Var2 = (kv9) kv9Var2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
