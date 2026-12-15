package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class zd3 implements eb4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final u37 f = new u37(new yc3((byte) 12));
    public static final u37 h = new u37(new yc3((byte) 13));
    public ii9 a;
    public utf b = new utf((byte) 17);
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
                bb4 B = f.B(0);
                if (B != null) {
                    arrayList.add(B);
                    return;
                } else {
                    arrayList.add(new bo4());
                    return;
                }
            case 5:
                arrayList.add(new dr4());
                return;
            case 6:
                arrayList.add(new ns6(this.b, 0));
                return;
            case 7:
                arrayList.add(new do7(1));
                return;
            case 8:
                utf utfVar = this.b;
                int g = 512 | fv4.g(3);
                wu5 wu5Var = yu5.b;
                arrayList.add(new fv4(utfVar, g, null, ii9.e, null));
                arrayList.add(new lo7(this.b, 160));
                return;
            case 9:
                arrayList.add(new Object());
                return;
            case 10:
                arrayList.add(new w69());
                return;
            case 11:
                if (this.a == null) {
                    wu5 wu5Var2 = yu5.b;
                    this.a = ii9.e;
                }
                arrayList.add(new rgc(1, 0, this.b, new c3c(0L), new qd(0, this.a, (byte) 6)));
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
                arrayList.add(new gm5(this.c ? 1 : 0, (byte) 1));
                return;
            case 15:
                bb4 B2 = h.B(new Object[0]);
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
                arrayList.add(new gm5(this.d ? 1 : 0, (byte) 0));
                return;
            case 21:
                arrayList.add(new ee0((byte) 0));
                return;
        }
    }

    @Override
    public final synchronized bb4[] f(Uri uri, Map map) {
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
        int a = mwe.a(str);
        if (a != -1) {
            a(a, arrayList);
        }
        int b = mwe.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (bb4[]) arrayList.toArray(new bb4[0]);
    }
}
