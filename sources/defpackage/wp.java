package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.Surface;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.telegram.messenger.a;
public class wp {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public wp(byte b) {
        switch (b) {
            case 1:
                Paint paint = new Paint(1);
                this.a = paint;
                this.d = new RectF();
                this.f = new Matrix();
                Bitmap createBitmap = Bitmap.createBitmap(30, 40, Bitmap.Config.ARGB_8888);
                this.c = createBitmap;
                this.b = new Canvas(createBitmap);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(createBitmap, tileMode, tileMode);
                this.e = bitmapShader;
                paint.setShader(bitmapShader);
                r();
                return;
            case 2:
                this.a = new RectF();
                this.b = new RectF();
                this.c = new RectF();
                this.d = new RectF();
                return;
            case 4:
                this.a = new mx4((byte) 0);
                this.c = new IdentityHashMap();
                this.d = new ArrayList();
                this.e = new ArrayList();
                return;
            case 8:
                this.a = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                this.f = new ArrayList();
                return;
            default:
                this.a = new int[]{2131230859, 2131230857, 2131230783};
                this.b = new int[]{2131230807, 2131230842, 2131230814, 2131230809, 2131230810, 2131230813, 2131230812};
                this.c = new int[]{2131230856, 2131230858, 2131230800, 2131230852, 2131230853, 2131230854, 2131230855};
                this.d = new int[]{2131230832, 2131230798, 2131230831};
                this.e = new int[]{2131230850, 2131230860};
                this.f = new int[]{2131230786, 2131230792, 2131230787, 2131230793};
                return;
        }
    }

    public static boolean b(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList d(Context context, int i) {
        int c = wyb.c(context, 2130968728);
        return new ColorStateList(new int[][]{wyb.b, wyb.d, wyb.c, wyb.f}, new int[]{wyb.b(context, 2130968726), qo2.k(c, i), qo2.k(c, i), i});
    }

    public static j47 e(x84 x84Var, ys5 ys5Var, j47 j47Var, rzb rzbVar) {
        Object l;
        int i;
        uzb y0 = x84Var.y0();
        int A = x84Var.A();
        if (y0.p()) {
            l = null;
        } else {
            l = y0.l(A);
        }
        if (!x84Var.m() && !y0.p()) {
            i = y0.f(A, rzbVar, false).b(dkc.T(x84Var.k()) - rzbVar.e);
        } else {
            i = -1;
        }
        int i2 = i;
        for (int i3 = 0; i3 < ys5Var.size(); i3++) {
            j47 j47Var2 = (j47) ys5Var.get(i3);
            if (i(j47Var2, l, x84Var.m(), x84Var.k0(), x84Var.L(), i2)) {
                return j47Var2;
            }
        }
        if (!ys5Var.isEmpty() || j47Var == null || !i(j47Var, l, x84Var.m(), x84Var.k0(), x84Var.L(), i2)) {
            return null;
        }
        return j47Var;
    }

    public static LayerDrawable g(xk9 xk9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable g = xk9Var.g(context, 2131230846);
        Drawable g2 = xk9Var.g(context, 2131230847);
        if ((g instanceof BitmapDrawable) && g.getIntrinsicWidth() == dimensionPixelSize && g.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) g;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            g.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            g.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((g2 instanceof BitmapDrawable) && g2.getIntrinsicWidth() == dimensionPixelSize && g2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) g2;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            g2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            g2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, 16908288);
        layerDrawable.setId(1, 16908303);
        layerDrawable.setId(2, 16908301);
        return layerDrawable;
    }

    public static boolean i(j47 j47Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = j47Var.a;
        int i4 = j47Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (!z || i4 != i || j47Var.c != i2) {
            if (z || i4 != -1 || j47Var.e != i3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        int[] iArr = jt3.a;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = xp.b;
        }
        PorterDuff.Mode mode2 = xp.b;
        synchronized (xp.class) {
            h = xk9.h(i, mode);
        }
        mutate.setColorFilter(h);
    }

    public final void a(cq cqVar, j47 j47Var, uzb uzbVar) {
        if (j47Var != null) {
            if (uzbVar.b(j47Var.a) != -1) {
                cqVar.x(j47Var, uzbVar);
                return;
            }
            uzb uzbVar2 = (uzb) ((ng9) this.c).get(j47Var);
            if (uzbVar2 != null) {
                cqVar.x(j47Var, uzbVar2);
            }
        }
    }

    public final void c() {
        ((LocationManager) this.b).removeUpdates((xh6) this.c);
        ((LocationManager) this.b).removeUpdates((xh6) this.d);
        this.f = null;
        this.e = null;
    }

    public final ss6 f(ss6 ss6Var) {
        ArrayList arrayList = (ArrayList) this.d;
        if (ss6Var != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ss6 ss6Var2 = (ss6) arrayList.get(i);
                if (ss6Var2 == ss6Var || (ss6Var2.a == ss6Var.a && ss6Var2.b == ss6Var.b)) {
                    return ss6Var2;
                }
            }
            return null;
        }
        return null;
    }

    public final ColorStateList h(Context context, int i) {
        if (i == 2131230803) {
            return js.e(context, 2131099669);
        }
        if (i == 2131230849) {
            return js.e(context, 2131099672);
        }
        if (i == 2131230848) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            ColorStateList d = wyb.d(context, 2130968734);
            if (d != null && d.isStateful()) {
                int[] iArr3 = wyb.b;
                iArr[0] = iArr3;
                iArr2[0] = d.getColorForState(iArr3, 0);
                iArr[1] = wyb.e;
                iArr2[1] = wyb.c(context, 2130968727);
                iArr[2] = wyb.f;
                iArr2[2] = d.getDefaultColor();
            } else {
                iArr[0] = wyb.b;
                iArr2[0] = wyb.b(context, 2130968734);
                iArr[1] = wyb.e;
                iArr2[1] = wyb.c(context, 2130968727);
                iArr[2] = wyb.f;
                iArr2[2] = wyb.c(context, 2130968734);
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == 2131230791) {
            return d(context, wyb.c(context, 2130968726));
        } else {
            if (i == 2131230785) {
                return d(context, 0);
            }
            if (i == 2131230790) {
                return d(context, wyb.c(context, 2130968724));
            }
            if (i != 2131230844 && i != 2131230845) {
                if (b((int[]) this.b, i)) {
                    return wyb.d(context, 2130968729);
                }
                if (b((int[]) this.e, i)) {
                    return js.e(context, 2131099668);
                }
                if (b((int[]) this.f, i)) {
                    return js.e(context, 2131099667);
                }
                if (i == 2131230841) {
                    return js.e(context, 2131099670);
                }
                return null;
            }
            return js.e(context, 2131099671);
        }
    }

    public final void j(float f, float f2, float f3, float f4) {
        RectF rectF = ul.P;
        rectF.set(f, f2, f3, f4);
        RectF rectF2 = (RectF) this.d;
        if (rectF2.top == rectF.top && rectF2.bottom == rectF.bottom && rectF2.left == rectF.left && rectF2.right == rectF.right) {
            return;
        }
        rectF2.set(rectF);
        r();
    }

    public final void k(String str, Bundle bundle, boolean z) {
        String str2;
        String str3;
        bundle.putString("scope", "*");
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        ol4 ol4Var = (ol4) this.a;
        ol4Var.a();
        bundle.putString("gmp_app_id", ol4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((qk7) this.b).c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((qk7) this.b).a());
        qk7 qk7Var = (qk7) this.b;
        synchronized (qk7Var) {
            if (((String) qk7Var.e) == null) {
                qk7Var.f();
            }
            str2 = (String) qk7Var.e;
        }
        bundle.putString("app_ver_name", str2);
        ol4 ol4Var2 = (ol4) this.a;
        ol4Var2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(ol4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        if (z) {
            ol4 ol4Var3 = (ol4) this.a;
            ol4Var3.a();
            bundle.putString("Goog-Api-Key", ol4Var3.c.a);
        }
        try {
            String str4 = ((cb0) Tasks.await(((wl4) ((xl4) this.f)).f())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((wl4) ((xl4) this.f)).e()));
        bundle.putString("cliv", "fcm-25.1.3");
        bk5 bk5Var = (bk5) ((v39) this.e).get();
        sf3 sf3Var = (sf3) ((v39) this.d).get();
        if (bk5Var != null && sf3Var != null) {
            int a = ((md3) bk5Var).a();
            int i = 1;
            if (a != 1) {
                if (a != 1) {
                    if (a != 2) {
                        i = 3;
                        if (a != 3) {
                            if (a != 4) {
                                throw null;
                            }
                        } else {
                            i = 2;
                        }
                    }
                } else {
                    i = 0;
                }
                bundle.putString("Firebase-Client-Log-Type", Integer.toString(i));
                bundle.putString("Firebase-Client", sf3Var.a());
            }
        }
    }

    public final void l(float f, float f2, float f3, float f4) {
        Matrix matrix = (Matrix) this.f;
        matrix.reset();
        Bitmap bitmap = (Bitmap) this.c;
        matrix.postRotate(f4, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        matrix.postScale(f3, f3);
        matrix.postTranslate(f, f2);
        ((BitmapShader) this.e).setLocalMatrix(matrix);
    }

    public final void n() {
        LocationManager locationManager = (LocationManager) this.b;
        if (locationManager == null) {
            locationManager = (LocationManager) a.b.getSystemService("location");
            this.b = locationManager;
        }
        try {
            locationManager.requestLocationUpdates("gps", 1L, 0.0f, (xh6) this.c);
        } catch (Exception e) {
            if4.g(e, true);
        }
        try {
            ((LocationManager) this.b).requestLocationUpdates("network", 1L, 0.0f, (xh6) this.d);
        } catch (Exception e2) {
            if4.g(e2, true);
        }
        try {
            Location lastKnownLocation = ((LocationManager) this.b).getLastKnownLocation("gps");
            this.f = lastKnownLocation;
            if (lastKnownLocation == null) {
                this.f = ((LocationManager) this.b).getLastKnownLocation("network");
            }
        } catch (Exception e3) {
            if4.g(e3, true);
        }
        lx9 lx9Var = (lx9) this.e;
        if (lx9Var != null) {
            ul.r(lx9Var);
        }
        lx9 lx9Var2 = new lx9(this, (byte) 25);
        this.e = lx9Var2;
        ul.f3(lx9Var2, 5000L);
    }

    public void o() {
        if (((LocationManager) this.b) == null) {
            return;
        }
        lx9 lx9Var = (lx9) this.e;
        if (lx9Var != null) {
            ul.r(lx9Var);
        }
        c();
    }

    public final void p(boolean z) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.b;
        ArrayList arrayList3 = (ArrayList) this.a;
        for (int i = 0; i < arrayList3.size(); i++) {
            ((ValueAnimator) arrayList3.get(i)).cancel();
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(((Float) ((ArrayList) this.d).get(i)).floatValue(), 0.0f);
                ofFloat.addUpdateListener(new hcb(this, i, (byte) 0));
                ofFloat.setDuration(100L);
                ofFloat.start();
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ValueAnimator) arrayList2.get(i2)).cancel();
            if (z) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.e).get(i2)).floatValue(), 0.0f);
                ofFloat2.addUpdateListener(new hcb(this, i2, (byte) 1));
                ofFloat2.setDuration(100L);
                ofFloat2.start();
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((ValueAnimator) arrayList.get(i3)).cancel();
            if (z) {
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(((Float) ((ArrayList) this.f).get(i3)).floatValue(), 0.0f);
                ofFloat3.addUpdateListener(new hcb(this, i3, (byte) 2));
                ofFloat3.setDuration(100L);
                ofFloat3.start();
            }
        }
        arrayList.clear();
        arrayList2.clear();
        arrayList3.clear();
    }

    public final boolean q(tx4 tx4Var, kx4 kx4Var) {
        ss6 ss6Var;
        if (tx4Var != null && tx4Var != ((tx4) this.b)) {
            this.b = tx4Var;
            ((mx4) this.a).c(tx4Var, kx4Var);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            this.d = t(tx4Var.h, identityHashMap);
            this.e = t(tx4Var.i, identityHashMap);
            this.c = identityHashMap;
            pw4 pw4Var = tx4Var.e;
            if (pw4Var != null) {
                ss6Var = (ss6) identityHashMap.get(pw4Var);
            } else {
                ss6Var = null;
            }
            this.f = ss6Var;
            pw4 pw4Var2 = tx4Var.f;
            if (pw4Var2 != null) {
                ss6 ss6Var2 = (ss6) identityHashMap.get(pw4Var2);
            }
            pw4 pw4Var3 = tx4Var.g;
            if (pw4Var3 != null) {
                ss6 ss6Var3 = (ss6) identityHashMap.get(pw4Var3);
                return true;
            }
            return true;
        }
        return false;
    }

    public final void r() {
        Bitmap bitmap = (Bitmap) this.c;
        RectF rectF = (RectF) this.d;
        Matrix matrix = (Matrix) this.f;
        BitmapShader bitmapShader = (BitmapShader) this.e;
        if (bitmapShader == null) {
            return;
        }
        float width = rectF.width() / bitmap.getWidth();
        float height = rectF.height() / bitmap.getHeight();
        matrix.reset();
        matrix.postTranslate(rectF.left, rectF.top);
        matrix.preScale(width, height);
        bitmapShader.setLocalMatrix(matrix);
    }

    public final void s(uzb uzbVar) {
        ys5 ys5Var;
        cq cqVar = new cq(4);
        if (((ys5) this.b).isEmpty()) {
            a(cqVar, (j47) this.e, uzbVar);
            if (!Objects.equals((j47) this.f, (j47) this.e)) {
                a(cqVar, (j47) this.f, uzbVar);
            }
            if (!Objects.equals((j47) this.d, (j47) this.e) && !Objects.equals((j47) this.d, (j47) this.f)) {
                a(cqVar, (j47) this.d, uzbVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((ys5) this.b).size();
                ys5Var = (ys5) this.b;
                if (i >= size) {
                    break;
                }
                a(cqVar, (j47) ys5Var.get(i), uzbVar);
                i++;
            }
            if (!ys5Var.contains((j47) this.d)) {
                a(cqVar, (j47) this.d, uzbVar);
            }
        }
        this.c = cqVar.e(true);
    }

    public final ArrayList t(List list, IdentityHashMap identityHashMap) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            pw4 pw4Var = (pw4) list.get(i);
            ss6 ss6Var = (ss6) ((IdentityHashMap) this.c).get(pw4Var);
            if (ss6Var == null) {
                ss6Var = new ss6(pw4Var, (mx4) this.a);
            }
            identityHashMap.put(pw4Var, ss6Var);
            arrayList.add(ss6Var);
        }
        return arrayList;
    }

    public wp(int i, int i2) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.d = new RectF();
        this.f = new Matrix();
        Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, i), Math.max(1, i2), Bitmap.Config.ARGB_8888);
        this.c = createBitmap;
        this.b = new Canvas(createBitmap);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(createBitmap, tileMode, tileMode);
        this.e = bitmapShader;
        paint.setShader(bitmapShader);
        r();
    }

    public wp(er6 er6Var, MediaFormat mediaFormat, or4 or4Var, Surface surface, MediaCrypto mediaCrypto, wm6 wm6Var) {
        this.a = er6Var;
        this.b = mediaFormat;
        this.c = or4Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = wm6Var;
    }

    public wp(rea reaVar) {
        this.c = new xh6(this, (byte) 1);
        this.d = new xh6(this, (byte) 1);
        this.a = reaVar;
    }
}
