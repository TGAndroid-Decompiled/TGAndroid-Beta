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
public final class z41 implements u87, jrd {
    public static final e31 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public z41(defpackage.fw7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z41.<init>(fw7):void");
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
    public final void b(lva lvaVar, t7 t7Var) {
        boolean z;
        if (lvaVar != null) {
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
    public final ArrayList d(tw5 tw5Var) {
        Bitmap createBitmap;
        if (((w2e) this.e) == null) {
            zzb();
        }
        if (((w2e) this.e) != null) {
            Bitmap bitmap = tw5Var.a;
            l7f.h(bitmap);
            int i = tw5Var.d;
            int i2 = tw5Var.b;
            int i3 = tw5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                w2e w2eVar = (w2e) this.e;
                l7f.h(w2eVar);
                iz7 iz7Var = new iz7(createBitmap);
                Parcel R = w2eVar.R();
                int i4 = owd.a;
                R.writeStrongBinder(iz7Var);
                R.writeInt(1);
                int r = o9f.r(R, 20293);
                o9f.q(R, 2, 4);
                R.writeInt(-1);
                o9f.s(R, r);
                Parcel T = w2eVar.T(R, 1);
                vre[] vreVarArr = (vre[]) T.createTypedArray(vre.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (vre vreVar : vreVarArr) {
                    arrayList.add(new ss5(vreVar.c, vreVar.d, vreVar.b, vreVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new bn7("Failed to run legacy image labeler.", e);
            }
        }
        throw new bn7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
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
        xm0 xm0Var = (xm0) ((i15) this.d).b;
        return xm0Var.a(xm0Var.e);
    }

    @Override
    public final jm0 getButtonsGlassColorProvider() {
        return (i15) this.d;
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
        return (i15) this.d;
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
    public final ayb getMenuResourcesProvider() {
        return ((j15) this.e).d;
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
    public final lva getOpenMenuOverlay() {
        if (this.a) {
            return (lva) this.c;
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
    public final rm0 k(lva lvaVar) {
        rm0 c = ((j15) this.e).c.e.c(lvaVar, null, false);
        c.q((i15) this.d);
        dt8.s(c, bm.M(14.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f2) {
        k55 k55Var = ((j15) this.e).c.f;
        if (k55Var != null) {
            k55Var.j(f2);
        }
        ((i15) this.d).a = f2;
    }

    @Override
    public final void zzb() {
        IInterface wedVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((w2e) this.e) == null) {
            try {
                IBinder b = wv3.c(context, wv3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = hee.b;
                if (b == null) {
                    wedVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof rle) {
                        wedVar = (rle) queryLocalInterface;
                    } else {
                        wedVar = new wed(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                w2e Z = ((z8e) wedVar).Z(new iz7(context), (i2f) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    n28.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new bn7("Failed to create legacy image labeler.", e);
            } catch (tv3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        n28.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new bn7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        w2e w2eVar = (w2e) this.e;
        if (w2eVar != null) {
            try {
                w2eVar.V(w2eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public z41(Context context, vs5 vs5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new i2f(1, -1, vs5Var.a, 1);
        f65.b.getClass();
        this.d = y65.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public z41(cb4 cb4Var, is4 is4Var, e3c e3cVar, wtf wtfVar, boolean z) {
        this.b = cb4Var;
        this.c = is4Var;
        this.d = e3cVar;
        this.e = wtfVar;
        this.a = z;
    }

    public z41(j15 j15Var, LinearLayout linearLayout, lva lvaVar) {
        this.e = j15Var;
        this.d = new i15(s4e.l(j15Var.d));
        this.b = linearLayout;
        this.c = lvaVar;
    }
}
