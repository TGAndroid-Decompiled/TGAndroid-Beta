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
public final class z41 implements q87, xqd {
    public static final e31 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public z41(defpackage.bw7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z41.<init>(bw7):void");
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
    public final void b(hva hvaVar, t7 t7Var) {
        boolean z;
        if (hvaVar != null) {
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
    public final ArrayList d(qw5 qw5Var) {
        Bitmap createBitmap;
        if (((k2e) this.e) == null) {
            zzb();
        }
        if (((k2e) this.e) != null) {
            Bitmap bitmap = qw5Var.a;
            z6f.h(bitmap);
            int i = qw5Var.d;
            int i2 = qw5Var.b;
            int i3 = qw5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                k2e k2eVar = (k2e) this.e;
                z6f.h(k2eVar);
                ez7 ez7Var = new ez7(createBitmap);
                Parcel R = k2eVar.R();
                int i4 = cwd.a;
                R.writeStrongBinder(ez7Var);
                R.writeInt(1);
                int r = c9f.r(R, 20293);
                c9f.q(R, 2, 4);
                R.writeInt(-1);
                c9f.s(R, r);
                Parcel T = k2eVar.T(R, 1);
                jre[] jreVarArr = (jre[]) T.createTypedArray(jre.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (jre jreVar : jreVarArr) {
                    arrayList.add(new ps5(jreVar.c, jreVar.d, jreVar.b, jreVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new xm7("Failed to run legacy image labeler.", e);
            }
        }
        throw new xm7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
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
        xm0 xm0Var = (xm0) ((f15) this.d).b;
        return xm0Var.a(xm0Var.e);
    }

    @Override
    public final jm0 getButtonsGlassColorProvider() {
        return (f15) this.d;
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
        return (f15) this.d;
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
    public final rxb getMenuResourcesProvider() {
        return ((g15) this.e).d;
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
    public final hva getOpenMenuOverlay() {
        if (this.a) {
            return (hva) this.c;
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
    public final rm0 k(hva hvaVar) {
        rm0 c = ((g15) this.e).c.e.c(hvaVar, null, false);
        c.q((f15) this.d);
        zs8.s(c, bm.M(14.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f2) {
        h55 h55Var = ((g15) this.e).c.f;
        if (h55Var != null) {
            h55Var.j(f2);
        }
        ((f15) this.d).a = f2;
    }

    @Override
    public final void zzb() {
        IInterface ledVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((k2e) this.e) == null) {
            try {
                IBinder b = tv3.c(context, tv3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = vde.b;
                if (b == null) {
                    ledVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof fle) {
                        ledVar = (fle) queryLocalInterface;
                    } else {
                        ledVar = new led(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                k2e Z = ((n8e) ledVar).Z(new ez7(context), (w1f) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    i28.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new xm7("Failed to create legacy image labeler.", e);
            } catch (qv3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        i28.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new xm7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        k2e k2eVar = (k2e) this.e;
        if (k2eVar != null) {
            try {
                k2eVar.V(k2eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public z41(Context context, ss5 ss5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new w1f(1, -1, ss5Var.a, 1);
        c65.b.getClass();
        this.d = v65.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public z41(za4 za4Var, fs4 fs4Var, u2c u2cVar, ktf ktfVar, boolean z) {
        this.b = za4Var;
        this.c = fs4Var;
        this.d = u2cVar;
        this.e = ktfVar;
        this.a = z;
    }

    public z41(g15 g15Var, LinearLayout linearLayout, hva hvaVar) {
        this.e = g15Var;
        this.d = new f15(g4e.l(g15Var.d));
        this.b = linearLayout;
        this.c = hvaVar;
    }
}
