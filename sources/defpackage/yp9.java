package defpackage;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;
public final class yp9 {
    public final wp9 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final zp9 e;
    public int f;
    public int g;
    public zp9 h;

    public yp9(wp9 wp9Var, ArrayList arrayList, int i, int i2, zp9 zp9Var, int i3, int i4, zp9 zp9Var2) {
        this.a = wp9Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = zp9Var;
        this.f = i3;
        this.g = i4;
        this.h = zp9Var2;
    }

    public final TL_iv.RichText a(int i) {
        int i2;
        int i3;
        if (i == this.c) {
            i2 = this.d;
        } else {
            i2 = 0;
        }
        if (i == this.f) {
            i3 = this.g;
        } else {
            i3 = Integer.MAX_VALUE;
        }
        if (i2 == 0 && i3 == Integer.MAX_VALUE) {
            return (TL_iv.RichText) this.b.get(i);
        }
        return b(i).b(i2, i3);
    }

    public final zp9 b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        wp9 wp9Var = this.a;
        if (i == i2) {
            zp9 zp9Var = this.h;
            if (zp9Var == null) {
                TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
                IdentityHashMap identityHashMap = new IdentityHashMap();
                zp9 zp9Var2 = new zp9(richText, identityHashMap, wp9Var.o(richText, 0, identityHashMap).length(), 0);
                this.h = zp9Var2;
                return zp9Var2;
            }
            return zp9Var;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        return new zp9(richText2, identityHashMap2, wp9Var.o(richText2, 0, identityHashMap2).length(), 0);
    }
}
