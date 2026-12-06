package defpackage;
public final class wo6 {
    public final uo3 a;

    public wo6(jbd jbdVar, lbd lbdVar, fr8 fr8Var) {
        this.a = new uo3(jbdVar, lbdVar, fr8Var, (byte) 16);
    }

    public static int a(uo3 uo3Var, Object obj, Object obj2) {
        int i;
        int size;
        int h;
        int size2;
        int h2;
        jbd jbdVar = (jbd) uo3Var.b;
        int i2 = zd4.c;
        int i3 = 1;
        int g = sm2.g(1);
        kbd kbdVar = nbd.d;
        if (jbdVar == kbdVar) {
            g <<= 1;
        }
        switch (jbdVar.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                i = 8;
                break;
            case 1:
                ((Float) obj).getClass();
                i = 4;
                break;
            case 2:
                i = sm2.i(((Long) obj).longValue());
                break;
            case 3:
                i = sm2.i(((Long) obj).longValue());
                break;
            case 4:
                i = sm2.i(((Integer) obj).intValue());
                break;
            case 5:
                ((Long) obj).getClass();
                i = 8;
                break;
            case 6:
                ((Integer) obj).getClass();
                i = 4;
                break;
            case 7:
                ((Boolean) obj).getClass();
                i = 1;
                break;
            case 8:
                if (obj instanceof r61) {
                    size = ((r61) obj).size();
                    h = sm2.h(size);
                    i = size + h;
                    break;
                } else {
                    i = sm2.f((String) obj);
                    break;
                }
            case 9:
                i = ((hy4) ((p3) obj)).a(null);
                break;
            case 10:
                size = ((hy4) ((p3) obj)).a(null);
                h = sm2.h(size);
                i = size + h;
                break;
            case 11:
                if (obj instanceof r61) {
                    size = ((r61) obj).size();
                    h = sm2.h(size);
                } else {
                    size = ((byte[]) obj).length;
                    h = sm2.h(size);
                }
                i = size + h;
                break;
            case 12:
                i = sm2.h(((Integer) obj).intValue());
                break;
            case 13:
                i = sm2.i(((Integer) obj).intValue());
                break;
            case 14:
                ((Integer) obj).getClass();
                i = 4;
                break;
            case 15:
                ((Long) obj).getClass();
                i = 8;
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                i = sm2.h((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                i = sm2.i((longValue << 1) ^ (longValue >> 63));
                break;
            default:
                ql4.i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        int i4 = i + g;
        lbd lbdVar = (lbd) uo3Var.c;
        int g2 = sm2.g(2);
        if (lbdVar == kbdVar) {
            g2 <<= 1;
        }
        switch (lbdVar.ordinal()) {
            case 0:
                ((Double) obj2).getClass();
                i3 = 8;
                break;
            case 1:
                ((Float) obj2).getClass();
                i3 = 4;
                break;
            case 2:
                i3 = sm2.i(((Long) obj2).longValue());
                break;
            case 3:
                i3 = sm2.i(((Long) obj2).longValue());
                break;
            case 4:
                i3 = sm2.i(((Integer) obj2).intValue());
                break;
            case 5:
                ((Long) obj2).getClass();
                i3 = 8;
                break;
            case 6:
                ((Integer) obj2).getClass();
                i3 = 4;
                break;
            case 7:
                ((Boolean) obj2).getClass();
                break;
            case 8:
                if (obj2 instanceof r61) {
                    size2 = ((r61) obj2).size();
                    h2 = sm2.h(size2);
                    i3 = h2 + size2;
                    break;
                } else {
                    i3 = sm2.f((String) obj2);
                    break;
                }
            case 9:
                i3 = ((hy4) ((p3) obj2)).a(null);
                break;
            case 10:
                size2 = ((hy4) ((p3) obj2)).a(null);
                h2 = sm2.h(size2);
                i3 = h2 + size2;
                break;
            case 11:
                if (obj2 instanceof r61) {
                    size2 = ((r61) obj2).size();
                    h2 = sm2.h(size2);
                } else {
                    size2 = ((byte[]) obj2).length;
                    h2 = sm2.h(size2);
                }
                i3 = h2 + size2;
                break;
            case 12:
                i3 = sm2.h(((Integer) obj2).intValue());
                break;
            case 13:
                i3 = sm2.i(((Integer) obj2).intValue());
                break;
            case 14:
                ((Integer) obj2).getClass();
                i3 = 4;
                break;
            case 15:
                ((Long) obj2).getClass();
                i3 = 8;
                break;
            case 16:
                int intValue2 = ((Integer) obj2).intValue();
                i3 = sm2.h((intValue2 << 1) ^ (intValue2 >> 31));
                break;
            case 17:
                long longValue2 = ((Long) obj2).longValue();
                i3 = sm2.i((longValue2 << 1) ^ (longValue2 >> 63));
                break;
            default:
                ql4.i("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return i3 + g2 + i4;
    }
}
