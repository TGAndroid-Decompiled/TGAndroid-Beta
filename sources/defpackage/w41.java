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
public final class w41 implements y57, epg {
    public static final d31 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public w41(defpackage.jt7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w41.<init>(jt7):void");
    }

    public static void o(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(yoa yoaVar, t7 t7Var) {
        boolean z;
        if (yoaVar != null) {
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
    public final boolean d() {
        return false;
    }

    @Override
    public final ArrayList e(rt5 rt5Var) {
        Bitmap createBitmap;
        if (((p0h) this.e) == null) {
            zzb();
        }
        if (((p0h) this.e) != null) {
            Bitmap bitmap = rt5Var.a;
            z6i.h(bitmap);
            int i = rt5Var.d;
            int i2 = rt5Var.b;
            int i3 = rt5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                p0h p0hVar = (p0h) this.e;
                z6i.h(p0hVar);
                nw7 nw7Var = new nw7(createBitmap);
                Parcel R = p0hVar.R();
                int i4 = kug.a;
                R.writeStrongBinder(nw7Var);
                R.writeInt(1);
                int r = o8i.r(R, 20293);
                o8i.q(R, 2, 4);
                R.writeInt(-1);
                o8i.s(R, r);
                Parcel T = p0hVar.T(R, 1);
                mph[] mphVarArr = (mph[]) T.createTypedArray(mph.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (mph mphVar : mphVarArr) {
                    arrayList.add(new tp5(mphVar.c, mphVar.d, mphVar.b, mphVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new yj7("Failed to run legacy image labeler.", e);
            }
        }
        throw new yj7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        hn0 hn0Var = (hn0) ((wz4) this.d).b;
        return hn0Var.a(hn0Var.e);
    }

    @Override
    public final um0 getButtonsGlassColorProvider() {
        return (wz4) this.d;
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
    public final um0 getMenuGlassColorProvider() {
        return (wz4) this.d;
    }

    @Override
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override
    public final View getMenuLiftedView() {
        return null;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final wue getMenuResourcesProvider() {
        return ((xz4) this.e).d;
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
    public final yoa getOpenMenuOverlay() {
        if (this.a) {
            return (yoa) this.c;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final float j(RectF rectF) {
        zo6.b(this, rectF);
        return 0.0f;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override
    public final cn0 m(yoa yoaVar) {
        cn0 c = ((xz4) this.e).c.e.c(yoaVar, null, false);
        c.q((wz4) this.d);
        qp8.s(c, pm.M(14.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f2) {
        h45 h45Var = ((xz4) this.e).c.f;
        if (h45Var != null) {
            h45Var.l(f2);
        }
        ((wz4) this.d).a = f2;
    }

    @Override
    public final void zzb() {
        IInterface ycgVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((p0h) this.e) == null) {
            try {
                IBinder b = vu3.c(context, vu3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = ach.b;
                if (b == null) {
                    ycgVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof kjh) {
                        ycgVar = (kjh) queryLocalInterface;
                    } else {
                        ycgVar = new ycg(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                p0h Z = ((t6h) ycgVar).Z(new nw7(context), (zzh) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    b08.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new yj7("Failed to create legacy image labeler.", e);
            } catch (su3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        b08.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new yj7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        p0h p0hVar = (p0h) this.e;
        if (p0hVar != null) {
            try {
                p0hVar.V(p0hVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public w41(Context context, wp5 wp5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new zzh(1, -1, wp5Var.a, 1);
        b55.b.getClass();
        this.d = u55.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public w41(w94 w94Var, qq4 qq4Var, yze yzeVar, jri jriVar, boolean z) {
        this.b = w94Var;
        this.c = qq4Var;
        this.d = yzeVar;
        this.e = jriVar;
        this.a = z;
    }

    public w41(xz4 xz4Var, LinearLayout linearLayout, yoa yoaVar) {
        this.e = xz4Var;
        this.d = new wz4(u3h.m(xz4Var.d));
        this.b = linearLayout;
        this.c = yoaVar;
    }
}
