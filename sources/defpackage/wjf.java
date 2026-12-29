package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class wjf implements kki {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public wjf() {
        this.a = -1L;
        this.f = new vjf(this);
        this.c = new ArrayList();
    }

    public final void a() {
        if (!this.b) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ujf) obj).b();
        }
        this.b = false;
    }

    public final void b() {
        View view;
        if (this.b) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ujf ujfVar = (ujf) obj;
            long j = this.a;
            if (j >= 0) {
                ujfVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) ujfVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((yjf) this.e) != null) {
                ujfVar.d((vjf) this.f);
            }
            View view2 = (View) ujfVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.b = true;
    }

    @Override
    public final cz zza() {
        long j = this.a;
        boolean z = this.b;
        nli nliVar = (nli) this.f;
        vn2 vn2Var = new vn2((byte) 25, false);
        sbg sbgVar = new sbg((byte) 20);
        sbgVar.b = Long.valueOf(j & Long.MAX_VALUE);
        sbgVar.c = (hbi) this.d;
        sbgVar.d = Boolean.valueOf(z);
        vn2Var.b = new w9i(sbgVar);
        qsh.x.getClass();
        Bitmap bitmap = ((bx5) this.e).a;
        ryh.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        ul9 ul9Var = new ul9((byte) 29, false);
        ul9Var.b = i9i.BITMAP;
        ul9Var.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        vn2Var.c = new l9i(ul9Var);
        vn2Var.d = ((qsh) this.c).e.a();
        if (nliVar != null) {
            ArrayList arrayList = nliVar.d;
            nfg nfgVar = dgg.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            p7i.a(length, array);
            vn2Var.f = dgg.m(length, array);
            ArrayList arrayList2 = nliVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    lli lliVar = (lli) obj;
                    zzf zzfVar = new zzf((byte) 24, false);
                    zzfVar.b = Integer.valueOf(lliVar.c & Integer.MAX_VALUE);
                    zzfVar.c = Integer.valueOf(lliVar.d & Integer.MAX_VALUE);
                    zzfVar.d = Integer.valueOf(lliVar.e & Integer.MAX_VALUE);
                    zzfVar.e = Integer.valueOf(lliVar.f & Integer.MAX_VALUE);
                    fii fiiVar = new fii(zzfVar);
                    int i3 = i + 1;
                    int length2 = objArr.length;
                    if (length2 < i3) {
                        int i4 = length2 + (length2 >> 1) + 1;
                        if (i4 < i3) {
                            i4 = Integer.highestOneBit(i) << 1;
                        }
                        if (i4 < 0) {
                            i4 = Integer.MAX_VALUE;
                        }
                        objArr = Arrays.copyOf(objArr, i4);
                    }
                    objArr[i] = fiiVar;
                    i = i3;
                }
                vn2Var.e = dgg.m(i, objArr);
            }
        }
        sve sveVar = new sve((byte) 4);
        sveVar.d = qai.TYPE_THIN;
        sveVar.g = new dhi(vn2Var);
        return new cz(sveVar, 0);
    }

    public wjf(qsh qshVar, long j, hbi hbiVar, boolean z, bx5 bx5Var, nli nliVar) {
        this.c = qshVar;
        this.a = j;
        this.d = hbiVar;
        this.b = z;
        this.e = bx5Var;
        this.f = nliVar;
    }
}
