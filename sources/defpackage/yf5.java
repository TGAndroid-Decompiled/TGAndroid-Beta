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
public final class yf5 extends e implements jr7, yq5 {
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
    public zq5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public r69 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public rf4 Y;
    public xf5 Z;
    public wf5 a;
    public tb9 b;
    public uv3 c;
    public wb0 d;
    public m81 e;
    public ri1 f;
    public AnimatorSet h;
    public si1 n;
    public final bc0 r;
    public FrameLayout s;
    public yr4 w;
    public m8 x;
    public Drawable y;

    public yf5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new bc0((ysb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override
    public final void H(float f) {
        si1 si1Var = this.n;
        if (si1Var == null) {
            return;
        }
        si1Var.setProgress(f);
    }

    @Override
    public final void O(boolean z, boolean z2) {
        si1 si1Var = this.n;
        if (si1Var == null) {
            return;
        }
        si1Var.setProgress(0.0f);
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new mi1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.H6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.y6));
        hashSet.add(Integer.valueOf(ctb.n6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    public final String b0(int i) {
        return getMessagesController().X1((Long) this.L.get(i)).first_name;
    }

    public final void c0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(vi7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    @Override
    public final android.view.View createView(android.content.Context r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf5.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final void d0(boolean z, boolean z2) {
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
            this.h.addListener(new fh4((byte) 6, this, z));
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
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = fg7.s5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof bg5) {
                            ((bg5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == nr7.S) {
            this.W = 0;
            this.N = false;
            yr4 yr4Var = this.w;
            if (yr4Var != null) {
                yr4Var.f(false, true);
            }
            uv3 uv3Var = this.c;
            if (uv3Var != null) {
                uv3Var.setEnabled(true);
            }
        } else if (i == nr7.R) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            xf5 xf5Var = this.Z;
            if (xf5Var != null) {
                xf5Var.a(this, longValue);
            } else {
                nr7.f(this.currentAccount).k(nr7.s, new Object[0]);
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

    @Override
    public final rh8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.l7));
        arrayList.add(new cub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.m7));
        arrayList.add(new cub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.n7));
        arrayList.add(new cub(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Oi));
        arrayList.add(new cub(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Pi));
        arrayList.add(new cub(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.k6));
        arrayList.add(new cub(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.l6));
        arrayList.add(new cub(this.b, 4, new Class[]{bg5.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.Ri));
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
        uv3 uv3Var = this.c;
        if (uv3Var != null && uv3Var.e) {
            if (z) {
                uv3Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        yf5 yf5Var;
        nr7.f(this.currentAccount).b(this, 2);
        nr7.f(this.currentAccount).b(this, nr7.R);
        nr7.f(this.currentAccount).b(this, nr7.S);
        zq5 zq5Var = new zq5(2, true, true);
        this.O = zq5Var;
        zq5Var.a = this;
        zq5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = tte.c(i, 1, longArray[i], this.L);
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
            yf5Var = this;
            vi7.a0(this.currentAccount).a.c(new f95(yf5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                ae4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                yf5Var.getMessagesController().i4((TLRPC.User) obj, true, false);
            }
        } else {
            yf5Var = this;
        }
        yf5Var.X = yf5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nr7.f(this.currentAccount).n(this, 2);
        nr7.f(this.currentAccount).n(this, nr7.R);
        nr7.f(this.currentAccount).n(this, nr7.S);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        uv3 uv3Var = this.c;
        if (uv3Var != null) {
            uv3Var.q();
        }
        gl.z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        uv3 uv3Var = this.c;
        if (uv3Var != null) {
            uv3Var.u();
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
        uv3 uv3Var = this.c;
        if (uv3Var != null) {
            uv3Var.v();
        }
        wf5 wf5Var = this.a;
        if (wf5Var != null) {
            wf5Var.f();
        }
        this.O.k();
        gl.W2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            yr4 yr4Var = this.w;
            if (yr4Var != null) {
                yr4Var.updateColors();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
        try {
            tb9 tb9Var = this.b;
            if (tb9Var != null) {
                tb9Var.D1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            uv3 uv3Var = this.c;
            if (uv3Var != null && uv3Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(ctb.G6));
                this.c.getEditText().u(getThemedColor(ctb.k6), getThemedColor(ctb.l6), getThemedColor(ctb.p7));
            }
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            uv3 uv3Var = this.c;
            nv3 nv3Var = uv3Var.a;
            nv3Var.requestFocus();
            tv3 tv3Var = uv3Var.Q;
            if (tv3Var != null) {
                ((j22) ((red) tv3Var).a).w(nv3Var);
            } else {
                gl.F3(nv3Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        zq5 zq5Var = this.O;
        if (zq5Var != null) {
            zq5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            uv3 uv3Var = this.c;
            if (uv3Var != null) {
                uv3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        zq5 zq5Var = this.O;
        if (zq5Var != null && (str = zq5Var.f) != null) {
            bundle.putString("path", str);
        }
        uv3 uv3Var = this.c;
        if (uv3Var != null) {
            String obj = uv3Var.getText().toString();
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
    public final void T() {
    }
}
