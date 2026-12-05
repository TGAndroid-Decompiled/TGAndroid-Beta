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
public final class x35 implements Continuation, i2a, nd, fi2, e93, iu5, pgc, jd1, OnSuccessListener, OnFailureListener, jd9, ux7, id9, sa4 {
    public final byte a;
    public final Object b;

    public x35(q45 q45Var, k32 k32Var) {
        this.a = (byte) 4;
        this.b = q45Var;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        sn6 sn6Var = (sn6) this.b;
        sn6Var.setScaleX(pl.T1(1.0f, 1.019f, f));
        sn6Var.setScaleY(pl.T1(1.0f, 1.019f, f));
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        j66 j66Var = (j66) this.b;
        nu5 I0 = pl.I0(tadVar, false);
        if (!j66Var.a.equals(I0)) {
            j66Var.a = I0;
            j66Var.requestLayout();
        }
        int childCount = j66Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            zoc.b(j66Var.getChildAt(i), tadVar);
        }
        return tadVar;
    }

    @Override
    public final boolean D1(int i) {
        byte b = this.a;
        return true;
    }

    @Override
    public final lm6 E0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void Y1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override
    public final void b() {
        ik5 ik5Var = (ik5) this.b;
        float progress = 1.0f - (ik5Var.w.getProgress() * 0.143f);
        bf0 bf0Var = ik5Var.a;
        bf0Var.setScaleX(progress);
        bf0Var.setScaleY(progress);
        ik5Var.invalidate();
    }

    @Override
    public final boolean c(int i, View view) {
        return ((LanguageSelectActivity) this.b).k0(i, view);
    }

    @Override
    public final lm6 c1() {
        byte b = this.a;
        return null;
    }

    @Override
    public final g93 createDataSource() {
        return ((e93) ((p35) this.b).a).createDataSource();
    }

    @Override
    public final boolean d(yi4 yi4Var, int i, Bundle bundle) {
        ux2 ux2Var;
        up upVar = (up) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((ku5) yi4Var.b).g();
                Parcelable parcelable = (Parcelable) ((ku5) yi4Var.b).k();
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
        ku5 ku5Var = (ku5) yi4Var.b;
        ClipData clipData = new ClipData(ku5Var.getDescription(), new ClipData.Item(ku5Var.e()));
        if (i2 >= 31) {
            ux2Var = new tx2(clipData, 2);
        } else {
            vx2 vx2Var = new vx2();
            vx2Var.b = clipData;
            vx2Var.c = (byte) 2;
            ux2Var = vx2Var;
        }
        ux2Var.c(ku5Var.h());
        ux2Var.setExtras(bundle);
        if (zoc.j(upVar, ux2Var.build()) != null) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        int i2;
        int Z;
        boolean[] zArr;
        zc6 zc6Var = (zc6) this.b;
        ArrayList arrayList = zc6Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            tc6 tc6Var = (tc6) arrayList.get(i);
            int i3 = tc6Var.a;
            int i4 = tc6Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && tc6Var.f) {
                    SharedPreferences e1 = kh7.e1();
                    boolean z = e1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = e1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    tla.x1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((dsb) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (rc6.f()) {
                    zc6Var.e = c41.b0(zc6Var).M(new bi0(0.1f, lvb.w0(null, lvb.Y5, false)), ag6.M0(2131748612, null)).j();
                    return;
                } else if (tc6Var.a == 3 && Integer.bitCount(i4) > 1 && (!ag6.a0 ? f < view.getMeasuredWidth() - pl.M(75.0f) : f > pl.M(75.0f)) && (Z = zc6Var.Z(i4)) != -1) {
                    zc6Var.n[Z] = !zArr[Z];
                    zc6Var.d0();
                    zc6Var.c0();
                    return;
                } else {
                    if ((rc6.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = rc6.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    rc6.i = i2;
                    rc6.k();
                    zc6Var.d0();
                }
            }
            n25.f();
        }
    }

    @Override
    public final long get() {
        return ((ri8) ((ap3) this.b).a).getCaptionsVideoPosition();
    }

    @Override
    public final void k() {
        float f;
        ri8 ri8Var = (ri8) this.b;
        TextView textView = ri8Var.s1;
        boolean a = ri8Var.z0.a();
        ImageView imageView = ri8Var.q1;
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
    public final void n(qd qdVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((fh5) obj).Z(true);
                return;
            case 14:
                qx5 qx5Var = (qx5) obj;
                lm6 lm6Var = qx5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < lm6Var.m(); i3++) {
                    arrayList.add(kh7.s1(qx5Var.a).X1(Long.valueOf(lm6Var.j(i3))));
                }
                og5 og5Var = qx5Var.b2;
                if (og5Var != null) {
                    og5Var.f(0, arrayList);
                }
                qx5Var.dismiss();
                return;
            case 17:
                ((hg8) obj).run();
                return;
            case 19:
                ((v26) obj).a.d2.p();
                return;
            case 23:
                String str = LaunchActivity.C1;
                pl.g((StringBuilder) obj);
                return;
            case 26:
                qj6 qj6Var = (qj6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", qj6Var.J);
                bundle.putString("ephone", qj6Var.K);
                bundle.putString("phoneFormated", qj6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = qj6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = qj6Var.N;
                qj6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new ij6(qj6Var, bundle, tL_auth_resetLoginEmail, (byte) 1), 10);
                return;
            case 27:
                yj6 yj6Var = (yj6) obj;
                yj6Var.E.O1(yj6Var.s, yj6Var.w, yj6Var.x);
                return;
            default:
                qk6 qk6Var = (qk6) obj;
                dm6 dm6Var = qk6Var.H;
                dm6Var.B1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                i2 = ((e) dm6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(deleteaccount, new p55(qk6Var, (byte) 7), 10);
                return;
        }
    }

    @Override
    public final void o(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                sg5 sg5Var = (sg5) obj;
                ug5 ug5Var = sg5Var.J;
                ug5Var.u0(sg5Var.I);
                if (sg5Var.h == null && !sg5Var.f.e() && sg5Var.b() == 0) {
                    ug5Var.s.e(false, true);
                }
                sg5Var.f();
                return;
            default:
                mx5 mx5Var = (mx5) obj;
                qx5 qx5Var = mx5Var.n;
                qx5Var.E0(mx5Var.f - 1);
                if (mx5Var.h == null && !mx5Var.e.e() && mx5Var.b() <= 2) {
                    qx5Var.p1.e(false, true);
                }
                mx5Var.f();
                return;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        ((k36) this.b).l(exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ((l36) this.b).a((String) obj);
    }

    @Override
    public final Object then(Task task) {
        Exception exception;
        rn2 rn2Var = (rn2) this.b;
        rn2Var.getClass();
        if (!task.isSuccessful() && (exception = task.getException()) != null && !TextUtils.isEmpty(exception.getMessage()) && exception.getMessage().contains("FID_ALREADY_USED:")) {
            Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
            ((ul4) ((vl4) rn2Var.d)).c.m().delete();
            return rn2Var.E();
        }
        return task;
    }

    public x35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(ArrayList arrayList) {
    }

    private final void e(ArrayList arrayList) {
    }

    @Override
    public final void J(float f, int i) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
