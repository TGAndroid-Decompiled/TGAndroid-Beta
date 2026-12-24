package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicLong;
public final class x5f extends bq6 {
    public static final vb4[] w = {c48.c};
    public static final eyf x = eyf.c;
    public final Context d;
    public final rqb e;
    public final uxf f;
    public final zob h;
    public boolean n;
    public boolean r;
    public nyf s;

    public x5f(eo7 eo7Var, rqb rqbVar, uxf uxfVar, zob zobVar) {
        super((byte) 1);
        this.n = true;
        raf.i(eo7Var, "MlKitContext can not be null");
        raf.i(rqbVar, "SubjectSegmenterOptions can not be null");
        this.d = eo7Var.b();
        this.e = rqbVar;
        this.f = uxfVar;
        this.h = zobVar;
    }

    @Override
    public final synchronized void d() {
        IInterface iidVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((po7) Tasks.await(new n65(this.d, ne4.p, xo.g, m65.c).f(new fof(w, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                c48.b(this.d, w);
                this.r = true;
            }
            i(oof.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new fo7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            nyf nyfVar = this.s;
            if (nyfVar == null) {
                IBinder b = xv3.c(this.d, xv3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = qyf.a;
                if (b == null) {
                    iidVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof ryf) {
                        iidVar = (ryf) queryLocalInterface;
                    } else {
                        iidVar = new iid(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                o08 o08Var = new o08(this.d);
                this.e.getClass();
                rqb rqbVar = this.e;
                nyfVar = ((pyf) iidVar).Z(o08Var, new xyf(false, rqbVar.a, rqbVar.b, false, rqbVar.c));
                this.s = nyfVar;
            }
            try {
                nyfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(nyfVar.c);
                nyfVar.V(obtain, 1);
                i(oof.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                i(oof.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new fo7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            i(oof.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new fo7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void e() {
        try {
            nyf nyfVar = this.s;
            if (nyfVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(nyfVar.c);
                nyfVar.V(obtain, 2);
            }
            this.s = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.s = null;
        }
        this.n = true;
        uxf uxfVar = this.f;
        rof rofVar = rof.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        uxfVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (uxfVar.d(rofVar, elapsedRealtime)) {
            uxfVar.i.put(rofVar, Long.valueOf(elapsedRealtime));
            qac qacVar = new qac((byte) 4);
            qacVar.d = xnf.TYPE_THIN;
            m0c.c(1, new ne1(uxfVar, new oy(qacVar, 0), rofVar, uxfVar.c(), (byte) 5));
        }
    }

    @Override
    public final Object h(fx5 fx5Var) {
        pqb pqbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            nyf nyfVar = this.s;
            raf.h(nyfVar);
            hyf hyfVar = new hyf(-1, fx5Var.b, fx5Var.c, SystemClock.elapsedRealtime(), gbe.a(fx5Var.d));
            Bitmap bitmap = fx5Var.a;
            raf.h(bitmap);
            try {
                vyf Z = nyfVar.Z(new o08(bitmap), hyfVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        tyf tyfVar = (tyf) obj;
                        float[] fArr = tyfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new oqb(tyfVar.b, tyfVar.c, tyfVar.d, tyfVar.e, tyfVar.f));
                    }
                }
                j(oof.NO_ERROR, elapsedRealtime, this.n, fx5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                pqbVar = new pqb(arrayList);
            } catch (RemoteException e) {
                j(oof.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.n, fx5Var, null);
                throw new fo7("Failed to run thin subject segmenter.", e);
            }
        }
        return pqbVar;
    }

    public final void i(oof oofVar, long j) {
        this.f.b(new t30(j, this, oofVar), rof.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void j(oof oofVar, long j, boolean z, fx5 fx5Var, vyf vyfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new uwc(this, elapsedRealtime, oofVar, z, fx5Var, vyfVar), rof.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        b0e b0eVar = new b0e((byte) 7);
        b0eVar.d = this.e.a();
        b0eVar.b = oofVar;
        b0eVar.c = Boolean.valueOf(z);
        lbe lbeVar = new lbe(b0eVar);
        rof rofVar = rof.UNKNOWN_EVENT;
        m0c.c(1, new wmf(this.f, lbeVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        zob zobVar = this.h;
        short s = oofVar.a;
        synchronized (zobVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) zobVar.c).get() != -1 && elapsedRealtime2 - ((AtomicLong) zobVar.c).get() <= 1800000) {
                return;
            }
            ((ne4) zobVar.b).i(new wwb(0, Arrays.asList(new wn7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(zobVar, elapsedRealtime2, (byte) 13));
        }
    }
}
