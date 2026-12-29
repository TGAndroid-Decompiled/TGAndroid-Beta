package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class wcb implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public wcb(zhe zheVar, int i, ArrayList arrayList, sp6 sp6Var, sp6 sp6Var2) {
        this.a = (byte) 2;
        this.c = zheVar;
        this.b = i;
        this.e = arrayList;
        this.d = sp6Var;
        this.f = sp6Var2;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        switch (this.a) {
            case 0:
                fdb fdbVar = (fdb) this.c;
                int i3 = this.b;
                List list = (List) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                fk8 fk8Var = (fk8) this.f;
                if (fdbVar.M != null && !fdbVar.H) {
                    Matrix matrix = new Matrix();
                    matrix.postScale(1.0f / fdbVar.M.getWidth(), 1.0f / fdbVar.M.getHeight());
                    matrix.postTranslate(-0.5f, -0.5f);
                    matrix.postRotate(i3);
                    matrix.postTranslate(0.5f, 0.5f);
                    int i4 = (i3 / 90) % 2;
                    Bitmap bitmap = fdbVar.M;
                    if (i4 != 0) {
                        matrix.postScale(bitmap.getHeight(), fdbVar.M.getWidth());
                    } else {
                        matrix.postScale(bitmap.getWidth(), fdbVar.M.getHeight());
                    }
                    if (list.isEmpty()) {
                        cdb cdbVar = new cdb(fdbVar);
                        cdbVar.h.set(0.0f, 0.0f, fdbVar.M.getWidth(), fdbVar.M.getHeight());
                        cdbVar.i.set(cdbVar.h);
                        matrix.mapRect(cdbVar.i);
                        cdbVar.c = i3;
                        Bitmap e = fdbVar.e(0, 0, fdbVar.M, false);
                        cdbVar.d = e;
                        if (e == null) {
                            ug4.g(new RuntimeException("createSmoothEdgesSegmentedImage failed on empty image"), true);
                            return;
                        }
                        cdbVar.f = cdbVar.g();
                        fdb.d(cdbVar, fdbVar.a0, fdbVar.b0);
                        fdbVar.S = cdbVar.j;
                        fdbVar.T = cdbVar.k;
                        arrayList.add(cdbVar);
                        nm.h3(new p1b(fdbVar, arrayList, fk8Var, cdbVar, (byte) 8));
                        fdbVar.I = cdbVar;
                        fdbVar.H = true;
                        fdbVar.y = false;
                        return;
                    }
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        edb edbVar = (edb) list.get(i5);
                        cdb cdbVar2 = new cdb(fdbVar);
                        cdbVar2.h.set(edbVar.b, edbVar.c, i + edbVar.d, i2 + edbVar.e);
                        cdbVar2.i.set(cdbVar2.h);
                        matrix.mapRect(cdbVar2.i);
                        cdbVar2.c = i3;
                        Bitmap e2 = fdbVar.e(edbVar.b, edbVar.c, edbVar.a, false);
                        cdbVar2.d = e2;
                        if (e2 != null) {
                            cdbVar2.f = cdbVar2.g();
                            fdb.d(cdbVar2, fdbVar.a0, fdbVar.b0);
                            fdbVar.S = cdbVar2.j;
                            fdbVar.T = cdbVar2.k;
                            arrayList.add(cdbVar2);
                        }
                    }
                    fdbVar.I = null;
                    fdbVar.H = true;
                    fdbVar.y = false;
                    nm.h3(new o1b(fdbVar, arrayList, (byte) 21));
                    return;
                }
                return;
            case 1:
                ((uhb) this.c).m(this.b, (mhb) this.d, (cl2) this.e, ((String[]) this.f)[0]);
                return;
            case 2:
                zhe zheVar = (zhe) this.c;
                int i6 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                sp6 sp6Var = (sp6) this.d;
                sp6 sp6Var2 = (sp6) this.f;
                ArrayList arrayList3 = zheVar.o;
                sp6 sp6Var3 = zheVar.i;
                sp6 sp6Var4 = zheVar.h;
                ArrayList arrayList4 = zheVar.g;
                if (i6 == zheVar.c) {
                    arrayList4.clear();
                    arrayList4.addAll(arrayList2);
                    sp6Var4.b();
                    for (int i7 = 0; i7 < sp6Var.m(); i7++) {
                        sp6Var4.k(sp6Var.j(i7), (k2d) sp6Var.n(i7));
                    }
                    sp6Var3.b();
                    for (int i8 = 0; i8 < sp6Var2.m(); i8++) {
                        sp6Var3.k(sp6Var2.j(i8), (bxb) sp6Var2.n(i8));
                    }
                    zheVar.e = true;
                    zheVar.f = false;
                    if (zheVar.d == 0 && !arrayList4.isEmpty()) {
                        zheVar.d = ((Long) arrayList4.get(0)).longValue();
                    }
                    ArrayList arrayList5 = new ArrayList(arrayList3);
                    arrayList3.clear();
                    for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                        yhe yheVar = (yhe) arrayList5.get(i9);
                        zheVar.c(yheVar.a, yheVar.b);
                    }
                    return;
                }
                return;
            case 3:
                xv4 xv4Var = (xv4) this.d;
                int i10 = this.b;
                String str = (String) this.e;
                am0 am0Var = (am0) this.f;
                if (((c) this.c).R() && !xv4Var.L) {
                    yaf.c(i10, str, xv4Var, am0Var);
                    return;
                }
                return;
            case 4:
                ((VoIPService) this.c).lambda$startConferenceGroupCall$36((TLObject) this.d, this.b, (String) this.e, (TLRPC.TL_error) this.f);
                return;
            default:
                int i11 = this.b;
                sd0 sd0Var = (sd0) this.d;
                k2d k2dVar = (k2d) this.e;
                ((int[]) this.c)[0] = i11;
                sd0Var.p(k2dVar);
                ((cg0) this.f).g(k2dVar, sd0Var);
                return;
        }
    }

    public wcb(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = str;
        this.f = obj3;
    }

    public wcb(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
