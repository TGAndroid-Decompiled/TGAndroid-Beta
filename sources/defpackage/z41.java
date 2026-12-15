package defpackage;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Locale;
public final class z41 implements t87, hrd {
    public static final e31 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public z41(defpackage.ew7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z41.<init>(ew7):void");
    }

    public static void m(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(kva kvaVar, t7 t7Var) {
        boolean z;
        if (kvaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override
    public final ArrayList d(sw5 sw5Var) {
        Bitmap createBitmap;
        if (((u2e) this.e) == null) {
            zzb();
        }
        if (((u2e) this.e) != null) {
            Bitmap bitmap = sw5Var.a;
            j7f.h(bitmap);
            int i = sw5Var.d;
            int i2 = sw5Var.b;
            int i3 = sw5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                u2e u2eVar = (u2e) this.e;
                j7f.h(u2eVar);
                hz7 hz7Var = new hz7(createBitmap);
                Parcel R = u2eVar.R();
                int i4 = mwd.a;
                R.writeStrongBinder(hz7Var);
                R.writeInt(1);
                int r = m9f.r(R, 20293);
                m9f.q(R, 2, 4);
                R.writeInt(-1);
                m9f.s(R, r);
                Parcel T = u2eVar.T(R, 1);
                tre[] treVarArr = (tre[]) T.createTypedArray(tre.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (tre treVar : treVarArr) {
                    arrayList.add(new rs5(treVar.c, treVar.d, treVar.b, treVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new an7("Failed to run legacy image labeler.", e);
            }
        }
        throw new an7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        xm0 xm0Var = (xm0) ((h15) this.d).b;
        return xm0Var.a(xm0Var.e);
    }

    @Override
    public final jm0 getButtonsGlassColorProvider() {
        return (h15) this.d;
    }

    @Override
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override
    public final jm0 getMenuGlassColorProvider() {
        return (h15) this.d;
    }

    @Override
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final yxb getMenuResourcesProvider() {
        return ((i15) this.e).d;
    }

    @Override
    public final int getMenuRise() {
        return 0;
    }

    @Override
    public final int getMenuShiftX() {
        return 0;
    }

    @Override
    public final int getMenuShiftY() {
        return 0;
    }

    @Override
    public final View getMenuView() {
        return null;
    }

    @Override
    public final kva getOpenMenuOverlay() {
        if (this.a) {
            return (kva) this.c;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override
    public final rm0 k(kva kvaVar) {
        rm0 c = ((i15) this.e).c.e.c(kvaVar, null, false);
        c.q((h15) this.d);
        ct8.s(c, bm.M(14.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f2) {
        j55 j55Var = ((i15) this.e).c.f;
        if (j55Var != null) {
            j55Var.j(f2);
        }
        ((h15) this.d).a = f2;
    }

    @Override
    public final void zzb() {
        IInterface uedVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((u2e) this.e) == null) {
            try {
                IBinder b = vv3.c(context, vv3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = fee.b;
                if (b == null) {
                    uedVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof ple) {
                        uedVar = (ple) queryLocalInterface;
                    } else {
                        uedVar = new ued(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                u2e Z = ((x8e) uedVar).Z(new hz7(context), (g2f) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    m28.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new an7("Failed to create legacy image labeler.", e);
            } catch (sv3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        m28.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new an7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        u2e u2eVar = (u2e) this.e;
        if (u2eVar != null) {
            try {
                u2eVar.V(u2eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public z41(Context context, us5 us5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new g2f(1, -1, us5Var.a, 1);
        e65.b.getClass();
        this.d = x65.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public z41(bb4 bb4Var, hs4 hs4Var, c3c c3cVar, utf utfVar, boolean z) {
        this.b = bb4Var;
        this.c = hs4Var;
        this.d = c3cVar;
        this.e = utfVar;
        this.a = z;
    }

    public z41(i15 i15Var, LinearLayout linearLayout, kva kvaVar) {
        this.e = i15Var;
        this.d = new h15(q4e.l(i15Var.d));
        this.b = linearLayout;
        this.c = kvaVar;
    }
}
