package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class yg3 implements wf4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final ab7 f = new ab7(new mf3((byte) 17));
    public static final ab7 h = new ab7(new mf3((byte) 18));
    public zq9 a;
    public wuf b = new wuf((byte) 18);
    public boolean c;
    public boolean d;

    public final void a(int i, ArrayList arrayList) {
        switch (i) {
            case 0:
                arrayList.add(new f4());
                return;
            case 1:
                arrayList.add(new h4());
                return;
            case 2:
                arrayList.add(new ob(1));
                return;
            case 3:
                arrayList.add(new ll(1));
                return;
            case 4:
                tf4 p = f.p(0);
                if (p != null) {
                    arrayList.add(p);
                    return;
                } else {
                    arrayList.add(new at4());
                    return;
                }
            case 5:
                arrayList.add(new ew4());
                return;
            case 6:
                arrayList.add(new wz6(this.b, 0));
                return;
            case 7:
                arrayList.add(new jv7(1));
                return;
            case 8:
                wuf wufVar = this.b;
                int g = 512 | n05.g(3);
                bw4 bw4Var = b16.b;
                arrayList.add(new n05(wufVar, g, null, zq9.e, null));
                arrayList.add(new rv7(this.b, 0 | 160));
                return;
            case 9:
                arrayList.add(new Object());
                return;
            case 10:
                arrayList.add(new jf9());
                return;
            case 11:
                if (this.a == null) {
                    bw4 bw4Var2 = b16.b;
                    this.a = zq9.e;
                }
                arrayList.add(new prc(1, 0, this.b, new udc(0L), new re(0, this.a, (byte) 5)));
                return;
            case 12:
                ?? obj = new Object();
                obj.c = (byte) 0;
                obj.d = -1L;
                obj.f = -1;
                obj.g = -1L;
                arrayList.add(obj);
                return;
            case 13:
            default:
                return;
            case 14:
                arrayList.add(new is5(this.c ? 1 : 0, (byte) 1));
                return;
            case 15:
                tf4 p2 = h.p(new Object[0]);
                if (p2 != null) {
                    arrayList.add(p2);
                    return;
                }
                return;
            case 16:
                arrayList.add(new mf0(0, this.b));
                return;
            case 17:
                arrayList.add(new zo0((byte) 1));
                return;
            case 18:
                arrayList.add(new pf0((byte) 1));
                return;
            case 19:
                arrayList.add(new zo0((byte) 0));
                return;
            case 20:
                arrayList.add(new is5(this.d ? 1 : 0, (byte) 0));
                return;
            case 21:
                arrayList.add(new pf0((byte) 0));
                return;
        }
    }

    public final synchronized void b() {
    }

    @Override
    public final synchronized tf4[] e(Uri uri, Map map) {
        ArrayList arrayList;
        String str;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        if (list != null && !list.isEmpty()) {
            str = (String) list.get(0);
        } else {
            str = null;
        }
        int a = qaf.a(str);
        if (a != -1) {
            a(a, arrayList);
        }
        int b = qaf.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (tf4[]) arrayList.toArray(new tf4[0]);
    }
}
