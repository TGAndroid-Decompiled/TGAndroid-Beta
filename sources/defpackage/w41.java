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
public final class w41 implements y97, tud {
    public static final b31 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public w41(defpackage.kx7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w41.<init>(kx7):void");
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
    public final void b(mxa mxaVar, t7 t7Var) {
        boolean z;
        if (mxaVar != null) {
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
    public final ArrayList d(fx5 fx5Var) {
        Bitmap createBitmap;
        if (((h6e) this.e) == null) {
            zzb();
        }
        if (((h6e) this.e) != null) {
            Bitmap bitmap = fx5Var.a;
            raf.h(bitmap);
            int i = fx5Var.d;
            int i2 = fx5Var.b;
            int i3 = fx5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                h6e h6eVar = (h6e) this.e;
                raf.h(h6eVar);
                o08 o08Var = new o08(createBitmap);
                Parcel R = h6eVar.R();
                int i4 = a0e.a;
                R.writeStrongBinder(o08Var);
                R.writeInt(1);
                int r = ucf.r(R, 20293);
                ucf.q(R, 2, 4);
                R.writeInt(-1);
                ucf.s(R, r);
                Parcel T = h6eVar.T(R, 1);
                fve[] fveVarArr = (fve[]) T.createTypedArray(fve.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (fve fveVar : fveVarArr) {
                    arrayList.add(new ft5(fveVar.c, fveVar.d, fveVar.b, fveVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new fo7("Failed to run legacy image labeler.", e);
            }
        }
        throw new fo7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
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
        vm0 vm0Var = (vm0) ((r15) this.d).b;
        return vm0Var.a(vm0Var.e);
    }

    @Override
    public final im0 getButtonsGlassColorProvider() {
        return (r15) this.d;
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
    public final im0 getMenuGlassColorProvider() {
        return (r15) this.d;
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
    public final k0c getMenuResourcesProvider() {
        return ((s15) this.e).d;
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
    public final mxa getOpenMenuOverlay() {
        if (this.a) {
            return (mxa) this.c;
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
    public final qm0 k(mxa mxaVar) {
        qm0 c = ((s15) this.e).c.e.c(mxaVar, null, false);
        c.q((r15) this.d);
        vu8.s(c, bm.M(14.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f2) {
        v55 v55Var = ((s15) this.e).c.f;
        if (v55Var != null) {
            v55Var.l(f2);
        }
        ((r15) this.d).a = f2;
    }

    @Override
    public final void zzb() {
        IInterface iidVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((h6e) this.e) == null) {
            try {
                IBinder b = xv3.c(context, xv3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = she.b;
                if (b == null) {
                    iidVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof cpe) {
                        iidVar = (cpe) queryLocalInterface;
                    } else {
                        iidVar = new iid(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                h6e Z = ((jce) iidVar).Z(new o08(context), (s5f) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    c48.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new fo7("Failed to create legacy image labeler.", e);
            } catch (uv3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        c48.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new fo7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        h6e h6eVar = (h6e) this.e;
        if (h6eVar != null) {
            try {
                h6eVar.V(h6eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public w41(Context context, it5 it5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new s5f(1, -1, it5Var.a, 1);
        p65.b.getClass();
        this.d = i75.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public w41(za4 za4Var, is4 is4Var, w5c w5cVar, gxf gxfVar, boolean z) {
        this.b = za4Var;
        this.c = is4Var;
        this.d = w5cVar;
        this.e = gxfVar;
        this.a = z;
    }

    public w41(s15 s15Var, LinearLayout linearLayout, mxa mxaVar) {
        this.e = s15Var;
        this.d = new r15(v7e.m(s15Var.d));
        this.b = linearLayout;
        this.c = mxaVar;
    }
}
