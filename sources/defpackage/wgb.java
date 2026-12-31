package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class wgb extends bhb {
    public final bhb c;
    public final double d;
    public final double[] e;
    public final bhb[] f;

    public wgb(bhb bhbVar, double d, double[] dArr, bhb[] bhbVarArr) {
        this.c = bhbVar;
        this.d = d;
        this.e = dArr;
        this.f = bhbVarArr;
    }

    @Override
    public final Object c(wz4 wz4Var) {
        vgb vgbVar;
        List list;
        float f;
        int i;
        int i2;
        int i3;
        double[] dArr = this.e;
        vgb vgbVar2 = null;
        if (dArr.length == 0) {
            return null;
        }
        double f2 = bhb.f(this.c.c(wz4Var), 0.0f);
        int i4 = (f2 > dArr[0] ? 1 : (f2 == dArr[0] ? 0 : -1));
        bhb[] bhbVarArr = this.f;
        if (i4 <= 0) {
            return bhbVarArr[0].c(wz4Var);
        }
        int length = dArr.length - 1;
        if (f2 >= dArr[length]) {
            return bhbVarArr[length].c(wz4Var);
        }
        int i5 = 0;
        while (i5 < length) {
            int i6 = i5 + 1;
            if (f2 < dArr[i6]) {
                break;
            }
            i5 = i6;
        }
        int i7 = i5 + 1;
        double d = dArr[i7];
        double d2 = dArr[i5];
        double d3 = d - d2;
        double d4 = f2 - d2;
        double d5 = 0.0d;
        if (d3 != 0.0d) {
            double d6 = this.d;
            if (d6 != 1.0d) {
                d4 = Math.pow(d6, d4) - 1.0d;
                d3 = Math.pow(d6, d3) - 1.0d;
            }
            d5 = d4 / d3;
        }
        Object c = bhbVarArr[i5].c(wz4Var);
        Object c2 = bhbVarArr[i7].c(wz4Var);
        if ((c instanceof Double) && (c2 instanceof Double)) {
            Double d7 = (Double) c;
            return Double.valueOf(((((Double) c2).doubleValue() - d7.doubleValue()) * d5) + d7.doubleValue());
        }
        if (c instanceof vgb) {
            vgbVar = (vgb) c;
        } else if (c instanceof String) {
            vgbVar = bhb.d((String) c);
        } else {
            vgbVar = null;
        }
        if (c2 instanceof vgb) {
            vgbVar2 = (vgb) c2;
        } else if (c2 instanceof String) {
            vgbVar2 = bhb.d((String) c2);
        }
        if (vgbVar != null && vgbVar2 != null) {
            int i8 = vgbVar.a;
            int i9 = vgbVar2.a;
            float f3 = (float) d5;
            int i10 = i8 >>> 24;
            return new vgb((Math.round((((i9 >>> 24) - i10) * f3) + i10) << 24) | (Math.round(((((i9 >> 16) & 255) - i) * f3) + ((i8 >> 16) & 255)) << 16) | (Math.round(((((i9 >> 8) & 255) - i2) * f3) + ((i8 >> 8) & 255)) << 8) | Math.round((((i9 & 255) - i3) * f3) + (i8 & 255)));
        }
        if ((c instanceof List) && (c2 instanceof List)) {
            List list2 = (List) c;
            if (list2.size() == ((List) c2).size()) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    arrayList.add(Double.valueOf(((bhb.f(list.get(i11), 0.0f) - f) * d5) + bhb.f(list2.get(i11), 0.0f)));
                }
                return arrayList;
            }
        }
        if (d5 < 0.5d) {
            return c;
        }
        return c2;
    }
}
