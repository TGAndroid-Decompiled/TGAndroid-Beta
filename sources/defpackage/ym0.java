package defpackage;

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class ym0 implements pic {
    public final byte a;

    public ym0(xi1 xi1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final void a(Object obj) {
        s87 messageObject;
        s87 messageObject2;
        int i;
        switch (this.a) {
            case 0:
                View view = (View) obj;
                if (view instanceof cb) {
                    ((cb) view).setChecked(false);
                    return;
                }
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                return;
            case 3:
                xi1.f1((View) obj);
                return;
            case 4:
                View view2 = (View) obj;
                if ((view2 instanceof ld2) && (messageObject = ((ld2) view2).getMessageObject()) != null) {
                    messageObject.M1 = true;
                    return;
                }
                return;
            case 5:
                View view3 = (View) obj;
                if ((view3 instanceof ld2) && (messageObject2 = ((ld2) view3).getMessageObject()) != null) {
                    messageObject2.M1 = true;
                    messageObject2.H = true;
                    return;
                }
                return;
            case 6:
                View view4 = (View) obj;
                if (view4 instanceof f69) {
                    ((f69) view4).c.invalidate();
                    return;
                }
                return;
            case 7:
                View view5 = (View) obj;
                view5.setAlpha(1.0f);
                view5.setTranslationX(0.0f);
                view5.setTranslationY(0.0f);
                return;
            case 8:
                ((View) obj).setTranslationY(0.0f);
                return;
            case 9:
                ((mi3) ((View) obj)).invalidate();
                return;
            case 10:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                return;
            case 11:
                View view6 = (View) obj;
                if (view6 instanceof ey0) {
                    ((ey0) view6).getTextView().invalidate();
                    return;
                } else {
                    view6.invalidate();
                    return;
                }
            case 12:
                ((View) obj).invalidate();
                return;
            case 13:
                ((d95) obj).a();
                return;
            case 14:
                ((d95) obj).b();
                return;
            case 15:
                ((Boolean) obj).getClass();
                return;
            case 16:
                View view7 = (View) obj;
                if (view7 instanceof cb) {
                    ((cb) view7).setChecked(false);
                    return;
                }
                return;
            case 17:
                Integer num = (Integer) obj;
                return;
            case 18:
                View view8 = (View) obj;
                if (view8 instanceof c57) {
                    c57 c57Var = (c57) view8;
                    c57Var.b.invalidate();
                    c57Var.c.invalidate();
                    return;
                } else if (view8 instanceof f69) {
                    ((f69) view8).c.invalidate();
                    return;
                } else {
                    view8.invalidate();
                    return;
                }
            case 19:
                Long l = (Long) obj;
                if (l != null && l.longValue() != Long.MAX_VALUE) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(ProfileActivity.Q2(l.longValue()));
                        return;
                    }
                    return;
                }
                ol.d3(new qk6((byte) 7));
                return;
            case 20:
                SurfaceTexture surfaceTexture2 = (SurfaceTexture) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                return;
            case 21:
                SurfaceTexture surfaceTexture3 = (SurfaceTexture) obj;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (surfaceTexture3 != null) {
                    surfaceTexture3.release();
                    return;
                }
                return;
            case 22:
                Boolean bool2 = (Boolean) obj;
                RectF rectF = ProfileActivity.Z6;
                return;
            case 23:
                View view9 = (View) obj;
                if (view9 instanceof f69) {
                    ((f69) view9).d.a(false, true);
                    return;
                }
                return;
            case 24:
                HashSet hashSet = (HashSet) obj;
                String str = of6.D0().B.f;
                hashSet.addAll(oj9.c0());
                SharedPreferences.Editor edit = yg7.e1().edit();
                if (hashSet.size() == 1 && TextUtils.equals((CharSequence) hashSet.iterator().next(), str)) {
                    edit.remove("translate_button_restricted_languages");
                } else {
                    edit.putStringSet("translate_button_restricted_languages", hashSet);
                }
                edit.putInt("translate_button_restricted_languages_version", 2).apply();
                oj9.s = false;
                for (int i2 = 0; i2 < 4; i2++) {
                    try {
                        yg7.s1(i2).j4.f();
                    } catch (Exception unused) {
                    }
                }
                return;
            case 25:
                ds7 e = ds7.e();
                if (((Boolean) obj).booleanValue()) {
                    i = 99;
                } else {
                    i = 100;
                }
                e.k(i, 4);
                return;
            case 26:
                View view10 = (View) obj;
                view10.setScaleX(1.0f);
                view10.setScaleY(1.0f);
                return;
            case 27:
                String str2 = (String) obj;
                return;
            case 28:
                View view11 = (View) obj;
                if (view11 instanceof q8b) {
                    ((q8b) view11).a(true);
                    return;
                }
                return;
            default:
                View view12 = (View) obj;
                if (view12 instanceof q8b) {
                    ((q8b) view12).c(true);
                    return;
                }
                return;
        }
    }

    public ym0(byte b) {
        this.a = b;
    }
}
