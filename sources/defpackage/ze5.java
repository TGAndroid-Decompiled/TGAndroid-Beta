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
public final class ze5 extends e implements hq7, bq5 {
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
    public cq5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public p59 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public ve4 Y;
    public ye5 Z;
    public xe5 a;
    public ra9 b;
    public vu3 c;
    public mb0 d;
    public b81 e;
    public fi1 f;
    public AnimatorSet h;
    public gi1 n;
    public final rb0 r;
    public FrameLayout s;
    public br4 w;
    public m8 x;
    public Drawable y;

    public ze5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new rb0((trb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override
    public final void G(float f) {
        gi1 gi1Var = this.n;
        if (gi1Var == null) {
            return;
        }
        gi1Var.setProgress(f);
    }

    @Override
    public final void N(boolean z, boolean z2) {
        gi1 gi1Var = this.n;
        if (gi1Var == null) {
            return;
        }
        gi1Var.setProgress(0.0f);
    }

    @Override
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hl.d3(new ai1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.H6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.n6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    public final String b0(int i) {
        return getMessagesController().X1((Long) this.L.get(i)).first_name;
    }

    public final void c0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(uh7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    @Override
    public final android.view.View createView(android.content.Context r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ze5.createView(android.content.Context):android.view.View");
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
                fi1 fi1Var = this.f;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(fi1Var, property, 0.0f), ObjectAnimator.ofFloat(this.n, property, 1.0f));
            } else {
                this.f.setVisibility(0);
                AnimatorSet animatorSet3 = this.h;
                fi1 fi1Var2 = this.f;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(fi1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.n, property2, 0.0f));
            }
            this.h.setDuration(180L);
            this.h.addListener(new jg4((byte) 6, this, z));
            this.h.start();
            return;
        }
        fi1 fi1Var3 = this.f;
        if (z) {
            fi1Var3.setAlpha(1.0f);
            this.f.setVisibility(4);
            this.n.setAlpha(1.0f);
            this.n.setVisibility(0);
            return;
        }
        fi1Var3.setAlpha(1.0f);
        this.f.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.n.setVisibility(4);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = ef7.s5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    int childCount = this.b.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.b.getChildAt(i4);
                        if (childAt instanceof df5) {
                            ((df5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == lq7.S) {
            this.W = 0;
            this.N = false;
            br4 br4Var = this.w;
            if (br4Var != null) {
                br4Var.f(false, true);
            }
            vu3 vu3Var = this.c;
            if (vu3Var != null) {
                vu3Var.setEnabled(true);
            }
        } else if (i == lq7.R) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            ye5 ye5Var = this.Z;
            if (ye5Var != null) {
                ye5Var.a(this, longValue);
            } else {
                lq7.f(this.currentAccount).k(lq7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new cv1(bundle), true);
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
    public final boolean f() {
        return true;
    }

    @Override
    public final ng8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l7));
        arrayList.add(new xsb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.m7));
        arrayList.add(new xsb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.n7));
        arrayList.add(new xsb(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Oi));
        arrayList.add(new xsb(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Pi));
        arrayList.add(new xsb(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.k6));
        arrayList.add(new xsb(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l6));
        arrayList.add(new xsb(this.b, 4, new Class[]{df5.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.Ri));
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
        vu3 vu3Var = this.c;
        if (vu3Var != null && vu3Var.e) {
            if (z) {
                vu3Var.k(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        ze5 ze5Var;
        lq7.f(this.currentAccount).b(this, 2);
        lq7.f(this.currentAccount).b(this, lq7.R);
        lq7.f(this.currentAccount).b(this, lq7.S);
        cq5 cq5Var = new cq5(2, true, true);
        this.O = cq5Var;
        cq5Var.a = this;
        cq5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = rse.c(i, 1, longArray[i], this.L);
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
            ze5Var = this;
            uh7.a0(this.currentAccount).a.c(new h85(ze5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                ed4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ze5Var.getMessagesController().i4((TLRPC.User) obj, true, false);
            }
        } else {
            ze5Var = this;
        }
        ze5Var.X = ze5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.f(this.currentAccount).n(this, 2);
        lq7.f(this.currentAccount).n(this, lq7.R);
        lq7.f(this.currentAccount).n(this, lq7.S);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        vu3 vu3Var = this.c;
        if (vu3Var != null) {
            vu3Var.o();
        }
        hl.z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onPause() {
        super.onPause();
        vu3 vu3Var = this.c;
        if (vu3Var != null) {
            vu3Var.r();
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
        vu3 vu3Var = this.c;
        if (vu3Var != null) {
            vu3Var.s();
        }
        xe5 xe5Var = this.a;
        if (xe5Var != null) {
            xe5Var.f();
        }
        this.O.k();
        hl.W2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            br4 br4Var = this.w;
            if (br4Var != null) {
                br4Var.updateColors();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        try {
            ra9 ra9Var = this.b;
            if (ra9Var != null) {
                ra9Var.A1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            vu3 vu3Var = this.c;
            if (vu3Var != null && vu3Var.getEditText() != null) {
                this.c.getEditText().setCursorColor(getThemedColor(xrb.G6));
                this.c.getEditText().u(getThemedColor(xrb.k6), getThemedColor(xrb.l6), getThemedColor(xrb.p7));
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            qu3 qu3Var = this.c.a;
            qu3Var.requestFocus();
            hl.F3(qu3Var);
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        cq5 cq5Var = this.O;
        if (cq5Var != null) {
            cq5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            vu3 vu3Var = this.c;
            if (vu3Var != null) {
                vu3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        cq5 cq5Var = this.O;
        if (cq5Var != null && (str = cq5Var.f) != null) {
            bundle.putString("path", str);
        }
        vu3 vu3Var = this.c;
        if (vu3Var != null) {
            String obj = vu3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void S() {
    }
}
