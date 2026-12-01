package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Bundle;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xf5 extends e implements kr7, xq5 {
    public TLRPC.FileLocation E;
    public TLRPC.FileLocation F;
    public TLRPC.InputFile G;
    public TLRPC.InputFile H;
    public TLRPC.VideoSize I;
    public String J;
    public double K;
    public ArrayList L;
    public boolean M;
    public boolean N;
    public yq5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public t69 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public qf4 Y;
    public wf5 Z;
    public vf5 a;
    public ub9 b;
    public tv3 c;
    public wb0 d;
    public m81 e;
    public ri1 f;
    public AnimatorSet h;
    public si1 n;
    public final bc0 r;
    public FrameLayout s;
    public xr4 w;
    public m8 x;
    public Drawable y;

    public xf5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new bc0((atb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override
    public final void I(float f) {
        si1 si1Var = this.n;
        if (si1Var == null) {
            return;
        }
        si1Var.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        si1 si1Var = this.n;
        if (si1Var == null) {
            return;
        }
        si1Var.setProgress(0.0f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new mi1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.H6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.y6));
        hashSet.add(Integer.valueOf(etb.n6));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.d6));
    }

    public final String c0(int i) {
        return getMessagesController().X1((Long) this.L.get(i)).first_name;
    }

    @Override
    public final android.view.View createView(android.content.Context r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf5.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final void d0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(vi7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = fg7.s5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof ag5) {
                            ((ag5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == or7.S) {
            this.W = 0;
            this.N = false;
            xr4 xr4Var = this.w;
            if (xr4Var != null) {
                xr4Var.f(false, true);
            }
            tv3 tv3Var = this.c;
            if (tv3Var != null) {
                tv3Var.setEnabled(true);
            }
        } else if (i == or7.R) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            wf5 wf5Var = this.Z;
            if (wf5Var != null) {
                wf5Var.a(this, longValue);
            } else {
                or7.f(this.currentAccount).k(or7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new ov1(bundle), true);
            }
            if (this.G != null || this.H != null || this.I != null) {
                getMessagesController().z(longValue, null, this.G, this.H, this.I, this.K, this.J, this.E, this.F, null);
            }
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        if (this.O.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.O.c && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    public final void e0(boolean z, boolean z2) {
        if (this.f == null) {
            return;
        }
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (z2) {
            this.h = new AnimatorSet();
            if (z) {
                this.n.setVisibility(0);
                AnimatorSet animatorSet2 = this.h;
                ri1 ri1Var = this.f;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(ri1Var, property, 0.0f), ObjectAnimator.ofFloat(this.n, property, 1.0f));
            } else {
                this.f.setVisibility(0);
                AnimatorSet animatorSet3 = this.h;
                ri1 ri1Var2 = this.f;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(ri1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.n, property2, 0.0f));
            }
            this.h.setDuration(180L);
            this.h.addListener(new eh4((byte) 6, this, z));
            this.h.start();
            return;
        }
        ri1 ri1Var3 = this.f;
        if (z) {
            ri1Var3.setAlpha(1.0f);
            this.f.setVisibility(4);
            this.n.setAlpha(1.0f);
            this.n.setVisibility(0);
            return;
        }
        ri1Var3.setAlpha(1.0f);
        this.f.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.n.setVisibility(4);
    }

    @Override
    public final sh8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l7));
        arrayList.add(new eub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.m7));
        arrayList.add(new eub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.n7));
        arrayList.add(new eub(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Oi));
        arrayList.add(new eub(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Pi));
        arrayList.add(new eub(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.k6));
        arrayList.add(new eub(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l6));
        arrayList.add(new eub(this.b, 4, new Class[]{ag5.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.Ri));
        return arrayList;
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.O.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        tv3 tv3Var = this.c;
        if (tv3Var != null && tv3Var.e) {
            if (z) {
                tv3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        xf5 xf5Var;
        or7.f(this.currentAccount).b(this, 2);
        or7.f(this.currentAccount).b(this, or7.R);
        or7.f(this.currentAccount).b(this, or7.S);
        yq5 yq5Var = new yq5(2, true, true);
        this.O = yq5Var;
        yq5Var.a = this;
        yq5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = ute.c(i, 1, longArray[i], this.L);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.L.size(); i2++) {
            Long l = (Long) this.L.get(i2);
            if (getMessagesController().X1(l) == null) {
                arrayList.add(l);
            }
        }
        if (!arrayList.isEmpty()) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            xf5Var = this;
            vi7.a0(this.currentAccount).a.c(new e95(xf5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                zd4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                xf5Var.getMessagesController().i4((TLRPC.User) obj, true, false);
            }
        } else {
            xf5Var = this;
        }
        xf5Var.X = xf5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        or7.f(this.currentAccount).n(this, 2);
        or7.f(this.currentAccount).n(this, or7.R);
        or7.f(this.currentAccount).n(this, or7.S);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        tv3 tv3Var = this.c;
        if (tv3Var != null) {
            tv3Var.q();
        }
        gl.z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        tv3 tv3Var = this.c;
        if (tv3Var != null) {
            tv3Var.u();
        }
        this.O.i();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.O.j(i, strArr, iArr);
    }

    @Override
    public final void onResume() {
        super.onResume();
        tv3 tv3Var = this.c;
        if (tv3Var != null) {
            tv3Var.v();
        }
        vf5 vf5Var = this.a;
        if (vf5Var != null) {
            vf5Var.f();
        }
        this.O.k();
        gl.W2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            xr4 xr4Var = this.w;
            if (xr4Var != null) {
                xr4Var.updateColors();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        try {
            ub9 ub9Var = this.b;
            if (ub9Var != null) {
                ub9Var.D1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            tv3 tv3Var = this.c;
            if (tv3Var != null && tv3Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(etb.G6));
                this.c.getEditText().u(getThemedColor(etb.k6), getThemedColor(etb.l6), getThemedColor(etb.p7));
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            tv3 tv3Var = this.c;
            mv3 mv3Var = tv3Var.a;
            mv3Var.requestFocus();
            sv3 sv3Var = tv3Var.Q;
            if (sv3Var != null) {
                ((j22) ((sed) sv3Var).a).w(mv3Var);
            } else {
                gl.F3(mv3Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        yq5 yq5Var = this.O;
        if (yq5Var != null) {
            yq5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            tv3 tv3Var = this.c;
            if (tv3Var != null) {
                tv3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        yq5 yq5Var = this.O;
        if (yq5Var != null && (str = yq5Var.f) != null) {
            bundle.putString("path", str);
        }
        tv3 tv3Var = this.c;
        if (tv3Var != null) {
            String obj = tv3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void U() {
    }
}
