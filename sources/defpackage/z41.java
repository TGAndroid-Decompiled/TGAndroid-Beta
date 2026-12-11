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
public final class z41 implements v77, fpd {
    public static final e31 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public z41(defpackage.ev7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z41.<init>(ev7):void");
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
    public final void b(zta ztaVar, t7 t7Var) {
        boolean z;
        if (ztaVar != null) {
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
    public final ArrayList d(vv5 vv5Var) {
        Bitmap createBitmap;
        if (((s0e) this.e) == null) {
            zzb();
        }
        if (((s0e) this.e) != null) {
            Bitmap bitmap = vv5Var.a;
            f5f.h(bitmap);
            int i = vv5Var.d;
            int i2 = vv5Var.b;
            int i3 = vv5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                s0e s0eVar = (s0e) this.e;
                f5f.h(s0eVar);
                hy7 hy7Var = new hy7(createBitmap);
                Parcel R = s0eVar.R();
                int i4 = lud.a;
                R.writeStrongBinder(hy7Var);
                R.writeInt(1);
                int r = i7f.r(R, 20293);
                i7f.q(R, 2, 4);
                R.writeInt(-1);
                i7f.s(R, r);
                Parcel T = s0eVar.T(R, 1);
                qpe[] qpeVarArr = (qpe[]) T.createTypedArray(qpe.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (qpe qpeVar : qpeVarArr) {
                    arrayList.add(new ur5(qpeVar.c, qpeVar.d, qpeVar.b, qpeVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new am7("Failed to run legacy image labeler.", e);
            }
        }
        throw new am7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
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
        xm0 xm0Var = (xm0) ((p05) this.d).b;
        return xm0Var.a(xm0Var.e);
    }

    @Override
    public final jm0 getButtonsGlassColorProvider() {
        return (p05) this.d;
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
        return (p05) this.d;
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
    public final ewb getMenuResourcesProvider() {
        return ((q05) this.e).d;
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
    public final zta getOpenMenuOverlay() {
        if (this.a) {
            return (zta) this.c;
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
    public final rm0 k(zta ztaVar) {
        rm0 c = ((q05) this.e).c.e.c(ztaVar, null, false);
        c.q((p05) this.d);
        zr8.r(c, am.M(14.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f2) {
        t45 t45Var = ((q05) this.e).c.f;
        if (t45Var != null) {
            t45Var.j(f2);
        }
        ((p05) this.d).a = f2;
    }

    @Override
    public final void zzb() {
        IInterface tcdVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((s0e) this.e) == null) {
            try {
                IBinder b = fv3.c(context, fv3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = dce.b;
                if (b == null) {
                    tcdVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof nje) {
                        tcdVar = (nje) queryLocalInterface;
                    } else {
                        tcdVar = new tcd(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                s0e Z = ((v6e) tcdVar).Z(new hy7(context), (d0f) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    g18.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new am7("Failed to create legacy image labeler.", e);
            } catch (cv3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        g18.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new am7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        s0e s0eVar = (s0e) this.e;
        if (s0eVar != null) {
            try {
                s0eVar.V(s0eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public z41(Context context, xr5 xr5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new d0f(1, -1, xr5Var.a, 1);
        m55.b.getClass();
        this.d = f65.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public z41(la4 la4Var, sr4 sr4Var, d1c d1cVar, rrf rrfVar, boolean z) {
        this.b = la4Var;
        this.c = sr4Var;
        this.d = d1cVar;
        this.e = rrfVar;
        this.a = z;
    }

    public z41(q05 q05Var, LinearLayout linearLayout, zta ztaVar) {
        this.e = q05Var;
        this.d = new p05(o2e.l(q05Var.d));
        this.b = linearLayout;
        this.c = ztaVar;
    }
}
