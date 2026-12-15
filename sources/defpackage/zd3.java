package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class zd3 implements fb4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final x37 f = new x37(new yc3((byte) 12));
    public static final x37 h = new x37(new yc3((byte) 13));
    public li9 a;
    public ytf b = new ytf((byte) 17);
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
                arrayList.add(new kk(1));
                return;
            case 4:
                cb4 B = f.B(0);
                if (B != null) {
                    arrayList.add(B);
                    return;
                } else {
                    arrayList.add(new co4());
                    return;
                }
            case 5:
                arrayList.add(new er4());
                return;
            case 6:
                arrayList.add(new qs6(this.b, 0));
                return;
            case 7:
                arrayList.add(new go7(1));
                return;
            case 8:
                ytf ytfVar = this.b;
                int g = 512 | iv4.g(3);
                zu5 zu5Var = bv5.b;
                arrayList.add(new iv4(ytfVar, g, null, li9.e, null));
                arrayList.add(new oo7(this.b, 160));
                return;
            case 9:
                arrayList.add(new Object());
                return;
            case 10:
                arrayList.add(new z69());
                return;
            case 11:
                if (this.a == null) {
                    zu5 zu5Var2 = bv5.b;
                    this.a = li9.e;
                }
                arrayList.add(new vgc(1, 0, this.b, new g3c(0L), new qd(0, this.a, (byte) 6)));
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
                arrayList.add(new jm5(this.c ? 1 : 0, (byte) 1));
                return;
            case 15:
                cb4 B2 = h.B(new Object[0]);
                if (B2 != null) {
                    arrayList.add(B2);
                    return;
                }
                return;
            case 16:
                arrayList.add(new be0(0, this.b));
                return;
            case 17:
                arrayList.add(new in0((byte) 1));
                return;
            case 18:
                arrayList.add(new ee0((byte) 1));
                return;
            case 19:
                arrayList.add(new in0((byte) 0));
                return;
            case 20:
                arrayList.add(new jm5(this.d ? 1 : 0, (byte) 0));
                return;
            case 21:
                arrayList.add(new ee0((byte) 0));
                return;
        }
    }

    @Override
    public final synchronized cb4[] f(Uri uri, Map map) {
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
        int a = qwe.a(str);
        if (a != -1) {
            a(a, arrayList);
        }
        int b = qwe.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (cb4[]) arrayList.toArray(new cb4[0]);
    }
}
