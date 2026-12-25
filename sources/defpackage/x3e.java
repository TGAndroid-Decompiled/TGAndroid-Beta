package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;
public class x3e {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public x3e(String str, byte b) {
        this.a = b;
        switch (b) {
            case 6:
                x3e x3eVar = new x3e((byte) 3);
                this.c = x3eVar;
                this.d = x3eVar;
                this.b = str;
                return;
            case 11:
                x3e x3eVar2 = new x3e((byte) 5);
                this.c = x3eVar2;
                this.d = x3eVar2;
                this.b = str;
                return;
            default:
                x3e x3eVar3 = new x3e((byte) 1);
                this.c = x3eVar3;
                this.d = x3eVar3;
                this.b = str;
                return;
        }
    }

    public final void a(int i, String str, String str2) {
        ((HashMap) this.b).put(str, str2);
        ((HashMap) this.c).put(str2, str);
        ((HashMap) this.d).put(str, Integer.valueOf(i));
    }

    public final void b(Object obj, String str) {
        x3e x3eVar = new x3e((byte) 1);
        ((x3e) this.d).d = x3eVar;
        this.d = x3eVar;
        x3eVar.c = obj;
        x3eVar.b = str;
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                x3e x3eVar = (x3e) ((x3e) this.c).d;
                while (x3eVar != null) {
                    Object obj = x3eVar.c;
                    sb.append(str);
                    String str2 = (String) x3eVar.b;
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
                    x3eVar = (x3e) x3eVar.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 6:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                x3e x3eVar2 = (x3e) ((x3e) this.c).d;
                while (x3eVar2 != null) {
                    Object obj2 = x3eVar2.c;
                    sb2.append(str);
                    String str3 = (String) x3eVar2.b;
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
                    x3eVar2 = (x3e) x3eVar2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            case 11:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                x3e x3eVar3 = (x3e) ((x3e) this.c).d;
                while (x3eVar3 != null) {
                    Object obj3 = x3eVar3.c;
                    sb3.append(str);
                    String str4 = (String) x3eVar3.b;
                    if (str4 != null) {
                        sb3.append(str4);
                        sb3.append('=');
                    }
                    if (obj3 != null && obj3.getClass().isArray()) {
                        String deepToString3 = Arrays.deepToString(new Object[]{obj3});
                        sb3.append((CharSequence) deepToString3, 1, deepToString3.length() - 1);
                    } else {
                        sb3.append(obj3);
                    }
                    x3eVar3 = (x3e) x3eVar3.d;
                    str = ", ";
                }
                sb3.append('}');
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    public x3e() {
        this.a = (byte) 4;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }

    public x3e(lq9 lq9Var) {
        this.a = (byte) 0;
        this.d = lq9Var;
        this.c = new AtomicLong((tg1.b.nextLong() & 65535) * 10000);
    }

    public x3e(byte b) {
        this.a = b;
    }
}
