package defpackage;

import android.content.ClipData;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class z55 implements Continuation, o4a, vd, aj2, aa3, pw5, fjc, wd1, OnSuccessListener, OnFailureListener, tf9, vz7, sf9, pb4 {
    public final byte a;
    public final Object b;

    public z55(s65 s65Var, p32 p32Var) {
        this.a = (byte) 4;
        this.b = s65Var;
    }

    @Override
    public final to6 S0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final boolean T1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final void a() {
        om5 om5Var = (om5) this.b;
        float progress = 1.0f - (om5Var.w.getProgress() * 0.143f);
        mf0 mf0Var = om5Var.a;
        mf0Var.setScaleX(progress);
        mf0Var.setScaleY(progress);
        om5Var.invalidate();
    }

    @Override
    public final boolean c(int i, View view) {
        return ((LanguageSelectActivity) this.b).l0(i, view);
    }

    @Override
    public final ca3 createDataSource() {
        return ((aa3) ((xi9) this.b).a).createDataSource();
    }

    @Override
    public final boolean d(wl4 wl4Var, int i, Bundle bundle) {
        ny2 ny2Var;
        hq hqVar = (hq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((rw5) wl4Var.b).h();
                Parcelable parcelable = (Parcelable) ((rw5) wl4Var.b).j();
                if (bundle == null) {
                    bundle = new Bundle();
                } else {
                    bundle = new Bundle(bundle);
                }
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        rw5 rw5Var = (rw5) wl4Var.b;
        ClipData clipData = new ClipData(rw5Var.getDescription(), new ClipData.Item(rw5Var.e()));
        if (i2 >= 31) {
            ny2Var = new my2(clipData, 2);
        } else {
            oy2 oy2Var = new oy2();
            oy2Var.b = clipData;
            oy2Var.c = (byte) 2;
            ny2Var = oy2Var;
        }
        ny2Var.c(rw5Var.i());
        ny2Var.setExtras(bundle);
        if (rrc.j(hqVar, ny2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        int i2;
        int a0;
        boolean[] zArr;
        gf6 gf6Var = (gf6) this.b;
        ArrayList arrayList = gf6Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            af6 af6Var = (af6) arrayList.get(i);
            int i3 = af6Var.a;
            int i4 = af6Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && af6Var.f) {
                    SharedPreferences e1 = lj7.e1();
                    boolean z = e1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = e1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    goa.y1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((wub) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (ye6.f()) {
                    gf6Var.e = m41.b0(gf6Var).M(new mi0(0.1f, cyb.v0(null, cyb.S5, false)), hi6.M0(2131748587, null)).j();
                    return;
                } else if (af6Var.a == 3 && Integer.bitCount(i4) > 1 && (!hi6.a0 ? f < view.getMeasuredWidth() - bm.M(75.0f) : f > bm.M(75.0f)) && (a0 = gf6Var.a0(i4)) != -1) {
                    gf6Var.n[a0] = !zArr[a0];
                    gf6Var.e0();
                    gf6Var.d0();
                    return;
                } else {
                    if ((ye6.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = ye6.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    ye6.i = i2;
                    ye6.k();
                    gf6Var.e0();
                }
            }
            l45.f();
        }
    }

    @Override
    public final long get() {
        return ((yk8) ((v64) this.b).a).getCaptionsVideoPosition();
    }

    @Override
    public final void i() {
        float f;
        yk8 yk8Var = (yk8) this.b;
        TextView textView = yk8Var.Z0;
        boolean a = yk8Var.g0.a();
        ImageView imageView = yk8Var.X0;
        imageView.animate().cancel();
        ViewPropertyAnimator animate = imageView.animate();
        float f2 = 0.6f;
        if (a) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        animate.alpha(f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        ViewPropertyAnimator animate2 = textView.animate();
        if (a) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override
    public final void l2(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final void o(de deVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((lj5) obj).a0(true);
                return;
            case 14:
                wz5 wz5Var = (wz5) obj;
                to6 to6Var = wz5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < to6Var.m(); i3++) {
                    arrayList.add(lj7.s1(wz5Var.a).X1(Long.valueOf(to6Var.j(i3))));
                }
                vi5 vi5Var = wz5Var.b2;
                if (vi5Var != null) {
                    vi5Var.f(0, arrayList);
                }
                wz5Var.dismiss();
                return;
            case 17:
                ((oi8) obj).run();
                return;
            case 19:
                ((b56) obj).a.K1.p();
                return;
            case 23:
                String str = LaunchActivity.D1;
                bm.g((StringBuilder) obj);
                return;
            case 26:
                xl6 xl6Var = (xl6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", xl6Var.J);
                bundle.putString("ephone", xl6Var.K);
                bundle.putString("phoneFormated", xl6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = xl6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = xl6Var.N;
                xl6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new pl6(xl6Var, bundle, tL_auth_resetLoginEmail, (byte) 1), 10);
                return;
            case 27:
                fm6 fm6Var = (fm6) obj;
                fm6Var.E.Q1(fm6Var.s, fm6Var.w, fm6Var.x);
                return;
            default:
                ym6 ym6Var = (ym6) obj;
                ko6 ko6Var = ym6Var.H;
                ko6Var.C1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                i2 = ((e) ko6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(deleteaccount, new r75(ym6Var, (byte) 7), 10);
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        ((q56) this.b).k(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((r56) this.b).a((String) obj);
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        r86 r86Var = (r86) this.b;
        uw5 I0 = bm.I0(nddVar, false);
        if (!r86Var.a.equals(I0)) {
            r86Var.a = I0;
            r86Var.requestLayout();
        }
        int childCount = r86Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            rrc.b(r86Var.getChildAt(i), nddVar);
        }
        return nddVar;
    }

    @Override
    public final void s(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                zi5 zi5Var = (zi5) obj;
                bj5 bj5Var = zi5Var.J;
                bj5Var.v0(zi5Var.I);
                if (zi5Var.h == null && !zi5Var.f.e() && zi5Var.b() == 0) {
                    bj5Var.s.e(false, true);
                }
                zi5Var.f();
                return;
            default:
                sz5 sz5Var = (sz5) obj;
                wz5 wz5Var = sz5Var.n;
                wz5Var.E0(sz5Var.f - 1);
                if (sz5Var.h == null && !sz5Var.e.e() && sz5Var.b() <= 2) {
                    wz5Var.p1.e(false, true);
                }
                sz5Var.f();
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        mo2 mo2Var = (mo2) this.b;
        mo2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((qm4) ((rm4) mo2Var.d)).c.u().delete();
            return mo2Var.F();
        }
        return task;
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        aq6 aq6Var = (aq6) this.b;
        aq6Var.setScaleX(bm.U1(1.0f, 1.019f, f));
        aq6Var.setScaleY(bm.U1(1.0f, 1.019f, f));
    }

    @Override
    public final to6 u1() {
        byte b = this.a;
        return null;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public z55(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(ArrayList arrayList) {
    }

    private final void e(ArrayList arrayList) {
    }

    @Override
    public final void E(float f, int i) {
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
