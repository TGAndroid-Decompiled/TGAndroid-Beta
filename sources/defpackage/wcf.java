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
public final class wcf extends tu6 {
    public static final lf4[] w = {a98.c};
    public static final en2 x = en2.c;
    public final Context d;
    public final kwb e;
    public final s4g f;
    public final jzf h;
    public boolean n;
    public boolean r;
    public l5g s;

    public wcf(ts7 ts7Var, kwb kwbVar, s4g s4gVar, jzf jzfVar) {
        super((byte) 1);
        this.n = true;
        mif.i(ts7Var, "MlKitContext can not be null");
        mif.i(kwbVar, "SubjectSegmenterOptions can not be null");
        this.d = ts7Var.b();
        this.e = kwbVar;
        this.f = s4gVar;
        this.h = jzfVar;
    }

    @Override
    public final synchronized void h() {
        IInterface kpdVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((et7) Tasks.await(new ta5(this.d, di4.p, yo.g, sa5.c).f(new evf(w, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                a98.b(this.d, w);
                this.r = true;
            }
            w(nvf.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new us7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            l5g l5gVar = this.s;
            if (l5gVar == null) {
                IBinder b = jy3.c(this.d, jy3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = o5g.a;
                if (b == null) {
                    kpdVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof p5g) {
                        kpdVar = (p5g) queryLocalInterface;
                    } else {
                        kpdVar = new kpd(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                l58 l58Var = new l58(this.d);
                this.e.getClass();
                kwb kwbVar = this.e;
                l5gVar = ((n5g) kpdVar).Z(l58Var, new v5g(false, kwbVar.a, kwbVar.b, false, kwbVar.c));
                this.s = l5gVar;
            }
            try {
                l5gVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(l5gVar.c);
                l5gVar.V(obtain, 1);
                w(nvf.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                w(nvf.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new us7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            w(nvf.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new us7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void l() {
        try {
            l5g l5gVar = this.s;
            if (l5gVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(l5gVar.c);
                l5gVar.V(obtain, 2);
            }
            this.s = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.s = null;
        }
        this.n = true;
        s4g s4gVar = this.f;
        qvf qvfVar = qvf.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        s4gVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (s4gVar.d(qvfVar, elapsedRealtime)) {
            s4gVar.i.put(qvfVar, Long.valueOf(elapsedRealtime));
            ?? obj = new Object();
            obj.c = wuf.TYPE_THIN;
            mke.a(1, new if1(s4gVar, new ty((wk4) obj, 0), qvfVar, s4gVar.c(), (byte) 5));
        }
    }

    @Override
    public final Object u(q16 q16Var) {
        iwb iwbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            l5g l5gVar = this.s;
            mif.h(l5gVar);
            f5g f5gVar = new f5g(-1, q16Var.b, q16Var.c, SystemClock.elapsedRealtime(), kke.a(q16Var.d));
            Bitmap bitmap = q16Var.a;
            mif.h(bitmap);
            try {
                t5g Z = l5gVar.Z(new l58(bitmap), f5gVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        r5g r5gVar = (r5g) obj;
                        float[] fArr = r5gVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new hwb(r5gVar.b, r5gVar.c, r5gVar.d, r5gVar.e, r5gVar.f));
                    }
                }
                x(nvf.NO_ERROR, elapsedRealtime, this.n, q16Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                iwbVar = new iwb(arrayList);
            } catch (RemoteException e) {
                x(nvf.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.n, q16Var, null);
                throw new us7("Failed to run thin subject segmenter.", e);
            }
        }
        return iwbVar;
    }

    public final void w(nvf nvfVar, long j) {
        this.f.b(new d40(j, this, nvfVar), qvf.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void x(nvf nvfVar, long j, boolean z, q16 q16Var, t5g t5gVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new v3d(this, elapsedRealtime, nvfVar, z, q16Var, t5gVar), qvf.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        r2e r2eVar = new r2e((byte) 10);
        r2eVar.d = this.e.a();
        r2eVar.b = nvfVar;
        r2eVar.c = Boolean.valueOf(z);
        jie jieVar = new jie(r2eVar);
        qvf qvfVar = qvf.UNKNOWN_EVENT;
        mke.a(1, new utf(this.f, jieVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        jzf jzfVar = this.h;
        short s = nvfVar.a;
        synchronized (jzfVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) jzfVar.b).get() != -1 && elapsedRealtime2 - ((AtomicLong) jzfVar.b).get() <= 1800000) {
                return;
            }
            ((di4) jzfVar.a).i(new p2c(0, Arrays.asList(new ls7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new mk2(jzfVar, elapsedRealtime2, (byte) 15));
        }
    }
}
