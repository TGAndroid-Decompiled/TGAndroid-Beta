package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class wg3 implements uf4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final la7 f = new la7(new kf3((byte) 17));
    public static final la7 h = new la7(new kf3((byte) 18));
    public zp9 a;
    public ntf b = new ntf((byte) 18);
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
                rf4 p = f.p(0);
                if (p != null) {
                    arrayList.add(p);
                    return;
                } else {
                    arrayList.add(new ys4());
                    return;
                }
            case 5:
                arrayList.add(new cw4());
                return;
            case 6:
                arrayList.add(new hz6(this.b, 0));
                return;
            case 7:
                arrayList.add(new vu7(1));
                return;
            case 8:
                ntf ntfVar = this.b;
                int g = 512 | l05.g(3);
                zv4 zv4Var = x06.b;
                arrayList.add(new l05(ntfVar, g, null, zp9.e, null));
                arrayList.add(new dv7(this.b, 0 | 160));
                return;
            case 9:
                arrayList.add(new Object());
                return;
            case 10:
                arrayList.add(new ke9());
                return;
            case 11:
                if (this.a == null) {
                    zv4 zv4Var2 = x06.b;
                    this.a = zp9.e;
                }
                arrayList.add(new gqc(1, 0, this.b, new kcc(0L), new re(0, this.a, (byte) 5)));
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
                arrayList.add(new es5(this.c ? 1 : 0, (byte) 1));
                return;
            case 15:
                rf4 p2 = h.p(new Object[0]);
                if (p2 != null) {
                    arrayList.add(p2);
                    return;
                }
                return;
            case 16:
                arrayList.add(new mf0(0, this.b));
                return;
            case 17:
                arrayList.add(new yo0((byte) 1));
                return;
            case 18:
                arrayList.add(new pf0((byte) 1));
                return;
            case 19:
                arrayList.add(new yo0((byte) 0));
                return;
            case 20:
                arrayList.add(new es5(this.d ? 1 : 0, (byte) 0));
                return;
            case 21:
                arrayList.add(new pf0((byte) 0));
                return;
        }
    }

    public final synchronized void b() {
    }

    @Override
    public final synchronized rf4[] e(Uri uri, Map map) {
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
        int a = n9f.a(str);
        if (a != -1) {
            a(a, arrayList);
        }
        int b = n9f.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (rf4[]) arrayList.toArray(new rf4[0]);
    }
}
