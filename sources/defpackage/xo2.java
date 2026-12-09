package defpackage;
public final class xo2 implements tv4 {
    public final byte a;

    public xo2(byte b) {
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        yo2 yo2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                rz2 rz2Var = (rz2) obj2;
                str.getClass();
                rz2Var.getClass();
                if (str.length() == 0) {
                    return rz2Var.toString();
                }
                return str + ", " + rz2Var;
            case 1:
                tz2 tz2Var = (tz2) obj;
                rz2 rz2Var2 = (rz2) obj2;
                tz2Var.getClass();
                rz2Var2.getClass();
                tz2 minusKey = tz2Var.minusKey(rz2Var2.getKey());
                g54 g54Var = g54.a;
                if (minusKey != g54Var) {
                    pl2 pl2Var = pl2.b;
                    wz2 wz2Var = (wz2) minusKey.get(pl2Var);
                    if (wz2Var == null) {
                        yo2Var = new yo2(rz2Var2, minusKey);
                    } else {
                        tz2 minusKey2 = minusKey.minusKey(pl2Var);
                        if (minusKey2 == g54Var) {
                            return new yo2(wz2Var, rz2Var2);
                        }
                        yo2Var = new yo2(wz2Var, new yo2(rz2Var2, minusKey2));
                    }
                    return yo2Var;
                }
                return rz2Var2;
            case 2:
                rz2 rz2Var3 = (rz2) obj2;
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((tz2) obj).plus((rz2) obj2);
            case 4:
                return ((tz2) obj).plus((rz2) obj2);
            case 5:
                rz2 rz2Var4 = (rz2) obj2;
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                rz2 rz2Var5 = (rz2) obj2;
                return obj;
            case 7:
                if (obj == null) {
                    rz2 rz2Var6 = (rz2) obj2;
                    return null;
                }
                ffc.d();
                return null;
            default:
                rz2 rz2Var7 = (rz2) obj2;
                return (tzb) obj;
        }
    }
}
