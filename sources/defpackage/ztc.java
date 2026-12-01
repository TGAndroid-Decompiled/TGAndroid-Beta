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
public final class ztc implements zld {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public ztc(Context context, Looper looper, ylb ylbVar) {
        this.c = new qob(context.getApplicationContext(), (byte) 3);
        this.d = ylbVar.a(looper, null);
        this.e = ylbVar.a(Looper.getMainLooper(), null);
    }

    @Override
    public final ArrayList a(it5 it5Var) {
        if (((cgf) this.e) == null) {
            zzb();
        }
        cgf cgfVar = (cgf) this.e;
        x1f.h(cgfVar);
        if (!this.a) {
            try {
                cgfVar.V(cgfVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new wj7("Failed to init thin image labeler.", e);
            }
        }
        int i = it5Var.b;
        int i2 = it5Var.c;
        int a = q2e.a(it5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = it5Var.a;
        x1f.h(bitmap);
        jv7 jv7Var = new jv7(bitmap);
        try {
            Parcel R = cgfVar.R();
            int i3 = frd.a;
            R.writeStrongBinder(jv7Var);
            R.writeInt(1);
            int r = y3f.r(R, 20293);
            y3f.q(R, 1, 4);
            R.writeInt(-1);
            y3f.q(R, 2, 4);
            R.writeInt(i);
            y3f.q(R, 3, 4);
            R.writeInt(i2);
            y3f.q(R, 4, 4);
            R.writeInt(a);
            y3f.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            y3f.s(R, r);
            Parcel T = cgfVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(mgf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                mgf mgfVar = (mgf) obj;
                arrayList.add(new hp5(mgfVar.b, mgfVar.d, mgfVar.a, mgfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new wj7("Failed to run thin image labeler.", e2);
        }
    }

    public final void b(boolean z, boolean z2) {
        amb ambVar = (amb) this.d;
        if (z && z2) {
            ambVar.e(new u04(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((amb) this.e).a.postDelayed(new olc(this, atomicBoolean, (byte) 14), 1000L);
        ambVar.e(new pa1(this, atomicBoolean, z, z2, (byte) 6));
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
        IInterface o9dVar;
        Context context = (Context) this.c;
        if (((cgf) this.e) != null) {
            return;
        }
        try {
            IBinder b = du3.c(context, du3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = hgf.b;
            if (b == null) {
                o9dVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof jgf) {
                    o9dVar = (jgf) queryLocalInterface;
                } else {
                    o9dVar = new o9d(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((egf) o9dVar).Z(new jv7(context), new rgf(((kp5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new wj7("Failed to create thin image labeler.", e);
        } catch (au3 unused) {
            if (!this.b) {
                hy7.a(context);
                this.b = true;
            }
            throw new wj7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        cgf cgfVar = (cgf) this.e;
        if (cgfVar != null) {
            try {
                cgfVar.V(cgfVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public ztc(Context context, kp5 kp5Var) {
        this.c = context;
        this.d = kp5Var;
    }
}
