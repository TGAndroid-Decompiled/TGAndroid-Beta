package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
public final class zff implements qgi {
    public long a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;

    public zff() {
        this.a = -1L;
        this.f = new yff(this);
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
            ((xff) obj).b();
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
            xff xffVar = (xff) obj;
            long j = this.a;
            if (j >= 0) {
                xffVar.c(j);
            }
            BaseInterpolator baseInterpolator = (BaseInterpolator) this.d;
            if (baseInterpolator != null && (view = (View) xffVar.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (((bgf) this.e) != null) {
                xffVar.d((yff) this.f);
            }
            View view2 = (View) xffVar.a.get();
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
        thi thiVar = (thi) this.f;
        un2 un2Var = new un2((byte) 25, false);
        y7g y7gVar = new y7g((byte) 21);
        y7gVar.b = Long.valueOf(j & Long.MAX_VALUE);
        y7gVar.c = (o7i) this.d;
        y7gVar.d = Boolean.valueOf(z);
        un2Var.b = new d6i(y7gVar);
        woh.x.getClass();
        Bitmap bitmap = ((zw5) this.e).a;
        dvh.h(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        ?? obj = new Object();
        obj.a = p5i.BITMAP;
        obj.b = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        un2Var.c = new s5i(obj);
        un2Var.d = ((woh) this.c).e.a();
        if (thiVar != null) {
            ArrayList arrayList = thiVar.d;
            tbg tbgVar = jcg.f;
            Object[] array = arrayList.toArray();
            int length = array.length;
            x3i.a(length, array);
            un2Var.f = jcg.m(length, array);
            ArrayList arrayList2 = thiVar.a;
            if (!arrayList2.isEmpty()) {
                Object[] objArr = new Object[4];
                int size = arrayList2.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    rhi rhiVar = (rhi) obj2;
                    fha fhaVar = new fha((byte) 24, false);
                    fhaVar.b = Integer.valueOf(rhiVar.c & Integer.MAX_VALUE);
                    fhaVar.c = Integer.valueOf(rhiVar.d & Integer.MAX_VALUE);
                    fhaVar.d = Integer.valueOf(rhiVar.e & Integer.MAX_VALUE);
                    fhaVar.e = Integer.valueOf(rhiVar.f & Integer.MAX_VALUE);
                    lei leiVar = new lei(fhaVar);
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
                    objArr[i] = leiVar;
                    i = i3;
                }
                un2Var.e = jcg.m(i, objArr);
            }
        }
        rse rseVar = new rse((byte) 4);
        rseVar.d = x6i.TYPE_THIN;
        rseVar.g = new jdi(un2Var);
        return new cz(rseVar, 0);
    }

    public zff(woh wohVar, long j, o7i o7iVar, boolean z, zw5 zw5Var, thi thiVar) {
        this.c = wohVar;
        this.a = j;
        this.d = o7iVar;
        this.b = z;
        this.e = zw5Var;
        this.f = thiVar;
    }
}
