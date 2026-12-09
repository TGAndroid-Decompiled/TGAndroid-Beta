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
public final class z41 implements h87, mpd {
    public static final e31 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public z41(defpackage.qv7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z41.<init>(qv7):void");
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
    public final void b(gua guaVar, t7 t7Var) {
        boolean z;
        if (guaVar != null) {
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
    public final ArrayList d(wv5 wv5Var) {
        Bitmap createBitmap;
        if (((y0e) this.e) == null) {
            zzb();
        }
        if (((y0e) this.e) != null) {
            Bitmap bitmap = wv5Var.a;
            o5f.h(bitmap);
            int i = wv5Var.d;
            int i2 = wv5Var.b;
            int i3 = wv5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                y0e y0eVar = (y0e) this.e;
                o5f.h(y0eVar);
                uy7 uy7Var = new uy7(createBitmap);
                Parcel R = y0eVar.R();
                int i4 = rud.a;
                R.writeStrongBinder(uy7Var);
                R.writeInt(1);
                int r = r7f.r(R, 20293);
                r7f.q(R, 2, 4);
                R.writeInt(-1);
                r7f.s(R, r);
                Parcel T = y0eVar.T(R, 1);
                ype[] ypeVarArr = (ype[]) T.createTypedArray(ype.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (ype ypeVar : ypeVarArr) {
                    arrayList.add(new vr5(ypeVar.c, ypeVar.d, ypeVar.b, ypeVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new nm7("Failed to run legacy image labeler.", e);
            }
        }
        throw new nm7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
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
        wm0 wm0Var = (wm0) ((p05) this.d).b;
        return wm0Var.a(wm0Var.e);
    }

    @Override
    public final im0 getButtonsGlassColorProvider() {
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
    public final im0 getMenuGlassColorProvider() {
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
    public final iwb getMenuResourcesProvider() {
        return ((q05) this.e).d;
    }

    @Override
    public final int getMenuRise() {
        return 0;
    }

    @Override
    public final View getMenuView() {
        return null;
    }

    @Override
    public final gua getOpenMenuOverlay() {
        if (this.a) {
            return (gua) this.c;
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
    public final qm0 k(gua guaVar) {
        qm0 c = ((q05) this.e).c.e.c(guaVar, null, false);
        c.q((p05) this.d);
        js8.r(c, bm.M(14.0f), 6.0f);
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
        IInterface addVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((y0e) this.e) == null) {
            try {
                IBinder b = hv3.c(context, hv3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = kce.b;
                if (b == null) {
                    addVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof uje) {
                        addVar = (uje) queryLocalInterface;
                    } else {
                        addVar = new add(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                y0e Z = ((c7e) addVar).Z(new uy7(context), (m0f) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    r18.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new nm7("Failed to create legacy image labeler.", e);
            } catch (ev3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        r18.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new nm7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        y0e y0eVar = (y0e) this.e;
        if (y0eVar != null) {
            try {
                y0eVar.V(y0eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public z41(Context context, yr5 yr5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new m0f(1, -1, yr5Var.a, 1);
        m55.b.getClass();
        this.d = f65.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public z41(ma4 ma4Var, ur4 ur4Var, i1c i1cVar, zrf zrfVar, boolean z) {
        this.b = ma4Var;
        this.c = ur4Var;
        this.d = i1cVar;
        this.e = zrfVar;
        this.a = z;
    }

    public z41(q05 q05Var, LinearLayout linearLayout, gua guaVar) {
        this.e = q05Var;
        this.d = new p05(v2e.l(q05Var.d));
        this.b = linearLayout;
        this.c = guaVar;
    }
}
