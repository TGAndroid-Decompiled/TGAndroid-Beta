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
public final class vue extends qk6 {
    public static final da4[] k = {ew7.c};
    public static final bnf l = bnf.c;
    public final Context d;
    public final ehb e;
    public final rmf f;
    public final nmb g;
    public boolean h = true;
    public boolean i;
    public knf j;

    public vue(ni7 ni7Var, ehb ehbVar, rmf rmfVar, nmb nmbVar) {
        hze.i(ni7Var, "MlKitContext can not be null");
        hze.i(ehbVar, "SubjectSegmenterOptions can not be null");
        this.d = ni7Var.b();
        this.e = ehbVar;
        this.f = rmfVar;
        this.g = nmbVar;
    }

    @Override
    public final synchronized void b() {
        IInterface e7dVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((zi7) Tasks.await(new z15(this.d, tb4.p, xo.g, y15.c).f(new ddf(k, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.i) {
                ew7.b(this.d, k);
                this.i = true;
            }
            f(mdf.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new oi7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            knf knfVar = this.j;
            if (knfVar == null) {
                IBinder b = eu3.c(this.d, eu3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = nnf.a;
                if (b == null) {
                    e7dVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof onf) {
                        e7dVar = (onf) queryLocalInterface;
                    } else {
                        e7dVar = new e7d(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                gt7 gt7Var = new gt7(this.d);
                this.e.getClass();
                ehb ehbVar = this.e;
                knfVar = ((mnf) e7dVar).Z(gt7Var, new unf(false, ehbVar.a, ehbVar.b, false, ehbVar.c));
                this.j = knfVar;
            }
            try {
                knfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(knfVar.c);
                knfVar.V(obtain, 1);
                f(mdf.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                f(mdf.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new oi7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            f(mdf.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new oi7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void c() {
        try {
            knf knfVar = this.j;
            if (knfVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(knfVar.c);
                knfVar.V(obtain, 2);
            }
            this.j = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.j = null;
        }
        this.h = true;
        rmf rmfVar = this.f;
        pdf pdfVar = pdf.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        rmfVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (rmfVar.d(pdfVar, elapsedRealtime)) {
            rmfVar.i.put(pdfVar, Long.valueOf(elapsedRealtime));
            ?? obj = new Object();
            obj.c = vcf.TYPE_THIN;
            yqb.c(1, new ee1(rmfVar, new ry((q0c) obj, 0), pdfVar, rmfVar.c(), (byte) 4));
        }
    }

    @Override
    public final Object e(es5 es5Var) {
        chb chbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            knf knfVar = this.j;
            hze.h(knfVar);
            enf enfVar = new enf(-1, es5Var.b, es5Var.c, SystemClock.elapsedRealtime(), a0e.a(es5Var.d));
            Bitmap bitmap = es5Var.a;
            hze.h(bitmap);
            try {
                snf Z = knfVar.Z(new gt7(bitmap), enfVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        qnf qnfVar = (qnf) obj;
                        float[] fArr = qnfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new bhb(qnfVar.b, qnfVar.c, qnfVar.d, qnfVar.e, qnfVar.f));
                    }
                }
                g(mdf.NO_ERROR, elapsedRealtime, this.h, es5Var, Z);
                this.h = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                chbVar = new chb(arrayList);
            } catch (RemoteException e) {
                g(mdf.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.h, es5Var, null);
                throw new oi7("Failed to run thin subject segmenter.", e);
            }
        }
        return chbVar;
    }

    public final void f(mdf mdfVar, long j) {
        this.f.b(new m30(j, this, mdfVar), pdf.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void g(mdf mdfVar, long j, boolean z, es5 es5Var, snf snfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new dmc(this, elapsedRealtime, mdfVar, z, es5Var, snfVar), pdf.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        dvd dvdVar = new dvd((byte) 4);
        dvdVar.d = this.e.a();
        dvdVar.b = mdfVar;
        dvdVar.c = Boolean.valueOf(z);
        i0e i0eVar = new i0e(dvdVar);
        pdf pdfVar = pdf.UNKNOWN_EVENT;
        yqb.c(1, new tbf(this.f, i0eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        nmb nmbVar = this.g;
        short s = mdfVar.a;
        synchronized (nmbVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) nmbVar.c).get() != -1 && elapsedRealtime2 - ((AtomicLong) nmbVar.c).get() <= 1800000) {
                return;
            }
            ((tb4) nmbVar.b).i(new jnb(0, Arrays.asList(new fi7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new gi2(nmbVar, elapsedRealtime2, (byte) 11));
        }
    }
}
