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
public final class xze extends hn6 {
    public static final eb4[] w = {m08.c};
    public static final esf x = esf.c;
    public final Context d;
    public final vlb e;
    public final urf f;
    public final bec h;
    public boolean n;
    public boolean r;
    public nsf s;

    public xze(gl7 gl7Var, vlb vlbVar, urf urfVar, bec becVar) {
        super((byte) 1);
        this.n = true;
        r4f.i(gl7Var, "MlKitContext can not be null");
        r4f.i(vlbVar, "SubjectSegmenterOptions can not be null");
        this.d = gl7Var.b();
        this.e = vlbVar;
        this.f = urfVar;
        this.h = becVar;
    }

    @Override
    public final synchronized void d() {
        IInterface hcdVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((rl7) Tasks.await(new g45(this.d, wd4.p, po.g, f45.c).f(new gif(w, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                m08.b(this.d, w);
                this.r = true;
            }
            i(pif.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new hl7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            nsf nsfVar = this.s;
            if (nsfVar == null) {
                IBinder b = dv3.c(this.d, dv3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = qsf.a;
                if (b == null) {
                    hcdVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof rsf) {
                        hcdVar = (rsf) queryLocalInterface;
                    } else {
                        hcdVar = new hcd(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                px7 px7Var = new px7(this.d);
                this.e.getClass();
                vlb vlbVar = this.e;
                nsfVar = ((psf) hcdVar).Z(px7Var, new xsf(false, vlbVar.a, vlbVar.b, false, vlbVar.c));
                this.s = nsfVar;
            }
            try {
                nsfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(nsfVar.c);
                nsfVar.V(obtain, 1);
                i(pif.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                i(pif.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new hl7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            i(pif.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new hl7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void e() {
        try {
            nsf nsfVar = this.s;
            if (nsfVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(nsfVar.c);
                nsfVar.V(obtain, 2);
            }
            this.s = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.s = null;
        }
        this.n = true;
        urf urfVar = this.f;
        sif sifVar = sif.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        urfVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (urfVar.d(sifVar, elapsedRealtime)) {
            urfVar.i.put(sifVar, Long.valueOf(elapsedRealtime));
            ?? obj = new Object();
            obj.c = yhf.TYPE_THIN;
            pvb.c(1, new je1(urfVar, new jy((ng4) obj, 0), sifVar, urfVar.c(), (byte) 5));
        }
    }

    @Override
    public final Object h(su5 su5Var) {
        tlb tlbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            nsf nsfVar = this.s;
            r4f.h(nsfVar);
            hsf hsfVar = new hsf(-1, su5Var.b, su5Var.c, SystemClock.elapsedRealtime(), k5e.a(su5Var.d));
            Bitmap bitmap = su5Var.a;
            r4f.h(bitmap);
            try {
                vsf Z = nsfVar.Z(new px7(bitmap), hsfVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        tsf tsfVar = (tsf) obj;
                        float[] fArr = tsfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new slb(tsfVar.b, tsfVar.c, tsfVar.d, tsfVar.e, tsfVar.f));
                    }
                }
                j(pif.NO_ERROR, elapsedRealtime, this.n, su5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                tlbVar = new tlb(arrayList);
            } catch (RemoteException e) {
                j(pif.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.n, su5Var, null);
                throw new hl7("Failed to run thin subject segmenter.", e);
            }
        }
        return tlbVar;
    }

    public final void i(pif pifVar, long j) {
        this.f.b(new p30(j, this, pifVar), sif.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void j(pif pifVar, long j, boolean z, su5 su5Var, vsf vsfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new zqc(this, elapsedRealtime, pifVar, z, su5Var, vsfVar), sif.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        g0e g0eVar = new g0e((byte) 4);
        g0eVar.d = this.e.a();
        g0eVar.b = pifVar;
        g0eVar.c = Boolean.valueOf(z);
        l5e l5eVar = new l5e(g0eVar);
        sif sifVar = sif.UNKNOWN_EVENT;
        pvb.c(1, new xgf(this.f, l5eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        bec becVar = this.h;
        short s = pifVar.a;
        synchronized (becVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) becVar.c).get() != -1 && elapsedRealtime2 - ((AtomicLong) becVar.c).get() <= 1800000) {
                return;
            }
            ((wd4) becVar.b).i(new asb(0, Arrays.asList(new yk7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ti2(becVar, elapsedRealtime2, (byte) 12));
        }
    }
}
