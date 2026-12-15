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
public final class z41 implements w87, lrd {
    public static final e31 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public z41(defpackage.hw7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z41.<init>(hw7):void");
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
    public final void b(nva nvaVar, t7 t7Var) {
        boolean z;
        if (nvaVar != null) {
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
    public final ArrayList d(vw5 vw5Var) {
        Bitmap createBitmap;
        if (((y2e) this.e) == null) {
            zzb();
        }
        if (((y2e) this.e) != null) {
            Bitmap bitmap = vw5Var.a;
            n7f.h(bitmap);
            int i = vw5Var.d;
            int i2 = vw5Var.b;
            int i3 = vw5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                y2e y2eVar = (y2e) this.e;
                n7f.h(y2eVar);
                kz7 kz7Var = new kz7(createBitmap);
                Parcel R = y2eVar.R();
                int i4 = qwd.a;
                R.writeStrongBinder(kz7Var);
                R.writeInt(1);
                int r = q9f.r(R, 20293);
                q9f.q(R, 2, 4);
                R.writeInt(-1);
                q9f.s(R, r);
                Parcel T = y2eVar.T(R, 1);
                xre[] xreVarArr = (xre[]) T.createTypedArray(xre.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (xre xreVar : xreVarArr) {
                    arrayList.add(new us5(xreVar.c, xreVar.d, xreVar.b, xreVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new dn7("Failed to run legacy image labeler.", e);
            }
        }
        throw new dn7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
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
        xm0 xm0Var = (xm0) ((k15) this.d).b;
        return xm0Var.a(xm0Var.e);
    }

    @Override
    public final jm0 getButtonsGlassColorProvider() {
        return (k15) this.d;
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
        return (k15) this.d;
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
    public final cyb getMenuResourcesProvider() {
        return ((l15) this.e).d;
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
    public final nva getOpenMenuOverlay() {
        if (this.a) {
            return (nva) this.c;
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
    public final rm0 k(nva nvaVar) {
        rm0 c = ((l15) this.e).c.e.c(nvaVar, null, false);
        c.q((k15) this.d);
        ft8.s(c, bm.M(14.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f2) {
        m55 m55Var = ((l15) this.e).c.f;
        if (m55Var != null) {
            m55Var.j(f2);
        }
        ((k15) this.d).a = f2;
    }

    @Override
    public final void zzb() {
        IInterface yedVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((y2e) this.e) == null) {
            try {
                IBinder b = wv3.c(context, wv3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = jee.b;
                if (b == null) {
                    yedVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof tle) {
                        yedVar = (tle) queryLocalInterface;
                    } else {
                        yedVar = new yed(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                y2e Z = ((b9e) yedVar).Z(new kz7(context), (k2f) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    q28.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new dn7("Failed to create legacy image labeler.", e);
            } catch (tv3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        q28.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new dn7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        y2e y2eVar = (y2e) this.e;
        if (y2eVar != null) {
            try {
                y2eVar.V(y2eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public z41(Context context, xs5 xs5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new k2f(1, -1, xs5Var.a, 1);
        h65.b.getClass();
        this.d = a75.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public z41(cb4 cb4Var, is4 is4Var, g3c g3cVar, ytf ytfVar, boolean z) {
        this.b = cb4Var;
        this.c = is4Var;
        this.d = g3cVar;
        this.e = ytfVar;
        this.a = z;
    }

    public z41(l15 l15Var, LinearLayout linearLayout, nva nvaVar) {
        this.e = l15Var;
        this.d = new k15(u4e.l(l15Var.d));
        this.b = linearLayout;
        this.c = nvaVar;
    }
}
