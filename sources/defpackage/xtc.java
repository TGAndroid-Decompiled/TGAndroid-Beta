package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
public final class xtc implements yld {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public xtc(Context context, Looper looper, xlb xlbVar) {
        this.c = new pob(context.getApplicationContext(), (byte) 3);
        this.d = xlbVar.a(looper, null);
        this.e = xlbVar.a(Looper.getMainLooper(), null);
    }

    @Override
    public final ArrayList a(jt5 jt5Var) {
        if (((bgf) this.e) == null) {
            zzb();
        }
        bgf bgfVar = (bgf) this.e;
        w1f.h(bgfVar);
        if (!this.a) {
            try {
                bgfVar.V(bgfVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new wj7("Failed to init thin image labeler.", e);
            }
        }
        int i = jt5Var.b;
        int i2 = jt5Var.c;
        int a = p2e.a(jt5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = jt5Var.a;
        w1f.h(bitmap);
        iv7 iv7Var = new iv7(bitmap);
        try {
            Parcel R = bgfVar.R();
            int i3 = erd.a;
            R.writeStrongBinder(iv7Var);
            R.writeInt(1);
            int r = x3f.r(R, 20293);
            x3f.q(R, 1, 4);
            R.writeInt(-1);
            x3f.q(R, 2, 4);
            R.writeInt(i);
            x3f.q(R, 3, 4);
            R.writeInt(i2);
            x3f.q(R, 4, 4);
            R.writeInt(a);
            x3f.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            x3f.s(R, r);
            Parcel T = bgfVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(lgf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                lgf lgfVar = (lgf) obj;
                arrayList.add(new ip5(lgfVar.b, lgfVar.d, lgfVar.a, lgfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new wj7("Failed to run thin image labeler.", e2);
        }
    }

    public final void b(boolean z, boolean z2) {
        zlb zlbVar = (zlb) this.d;
        if (z && z2) {
            zlbVar.e(new v04(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((zlb) this.e).a.postDelayed(new roc(this, atomicBoolean, (byte) 13), 1000L);
        zlbVar.e(new pa1(this, atomicBoolean, z, z2, (byte) 6));
    }

    public final void c(boolean z) {
        if (this.b != z) {
            this.b = z;
            if (this.a) {
                b(true, z);
            }
        }
    }

    @Override
    public final void zzb() {
        IInterface n9dVar;
        Context context = (Context) this.c;
        if (((bgf) this.e) != null) {
            return;
        }
        try {
            IBinder b = eu3.c(context, eu3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = ggf.b;
            if (b == null) {
                n9dVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof igf) {
                    n9dVar = (igf) queryLocalInterface;
                } else {
                    n9dVar = new n9d(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((dgf) n9dVar).Z(new iv7(context), new qgf(((lp5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new wj7("Failed to create thin image labeler.", e);
        } catch (bu3 unused) {
            if (!this.b) {
                gy7.a(context);
                this.b = true;
            }
            throw new wj7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        bgf bgfVar = (bgf) this.e;
        if (bgfVar != null) {
            try {
                bgfVar.V(bgfVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public xtc(Context context, lp5 lp5Var) {
        this.c = context;
        this.d = lp5Var;
    }
}
