package org.telegram.ui;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.DataAutoDownloadActivity;
public class DataAutoDownloadActivity extends org.telegram.ui.ActionBar.e {
    public final xq3 E;
    public final xq3 F;
    public final xq3 G;
    public final xq3 H;
    public final xq3 I;
    public boolean J;
    public final String K;
    public final String L;
    public s20 a;
    private int autoDownloadRow;
    public ra9 b;
    public final ArrayList c;
    public int d;
    public int e;
    public final int f;
    private int filesRow;
    public boolean h;
    public boolean n;
    private int photosRow;
    public int r;
    public int s;
    private int storiesRow;
    private int usageProgressRow;
    private int videosRow;
    public int w;
    public int x;
    public int y;

    public DataAutoDownloadActivity(int i) {
        super(null);
        this.c = new ArrayList();
        this.d = 1;
        this.f = i;
        xq3 xq3Var = yq3.q(this.currentAccount).K;
        this.E = xq3Var;
        xq3 xq3Var2 = yq3.q(this.currentAccount).L;
        this.F = xq3Var2;
        xq3 xq3Var3 = yq3.q(this.currentAccount).M;
        this.G = xq3Var3;
        if (i == 0) {
            this.e = yq3.q(this.currentAccount).Q;
            this.H = yq3.q(this.currentAccount).N;
            this.I = xq3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = yq3.q(i2).R;
            this.H = yq3.q(this.currentAccount).O;
            this.I = xq3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = yq3.q(i2).S;
        this.H = yq3.q(this.currentAccount).P;
        this.I = xq3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.N6));
        hashSet.add(Integer.valueOf(xrb.M6));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.g6));
        hashSet.add(Integer.valueOf(xrb.e6));
        hashSet.add(Integer.valueOf(xrb.f6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(xd6.M0(2131753809, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(xd6.M0(2131753804, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(xd6.M0(2131753807, null));
        }
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ug2(this, (byte) 9));
        this.a = new s20(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ra9 ra9Var = new ra9(context, null);
        this.b = ra9Var;
        ra9Var.u1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((lc3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new e76(1, false));
        frameLayout.addView(this.b, rwe.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new hu2(this, (byte) 12));
        return this.fragmentView;
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.b, 16, new Class[]{oh5.class, wr7.class, uqa.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.O6));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.P6));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.Q6));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.R6));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.S6));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.T6));
        arrayList.add(new xsb(this.b, 0, new Class[]{wr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.M6));
        arrayList.add(new xsb(this.b, 0, new Class[]{wr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.N6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        xq3 xq3Var = this.E;
        arrayList.add(xq3Var);
        xq3 xq3Var2 = this.F;
        arrayList.add(xq3Var2);
        xq3 xq3Var3 = this.G;
        arrayList.add(xq3Var3);
        xq3 xq3Var4 = this.H;
        if (!xq3Var4.a(xq3Var) && !xq3Var4.a(xq3Var2) && !xq3Var4.a(xq3Var3)) {
            arrayList.add(xq3Var4);
        }
        Collections.sort(arrayList, new p03((byte) 2));
        int i = this.e;
        if (i != 0 && (i != 3 || !xq3Var4.a(xq3Var))) {
            int i2 = this.e;
            if (i2 != 1 && (i2 != 3 || !xq3Var4.a(xq3Var2))) {
                int i3 = this.e;
                if (i3 != 2 && (i3 != 3 || !xq3Var4.a(xq3Var3))) {
                    this.d = arrayList.indexOf(xq3Var4);
                } else {
                    this.d = arrayList.indexOf(xq3Var3);
                }
            } else {
                this.d = arrayList.indexOf(xq3Var2);
            }
        } else {
            this.d = arrayList.indexOf(xq3Var);
        }
        ra9 ra9Var = this.b;
        if (ra9Var != null) {
            ub9 L = ra9Var.L(this.usageProgressRow);
            if (L != null) {
                View view = L.a;
                if (view instanceof uqa) {
                    q0((uqa) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void n0(qob qobVar, qob[] qobVarArr, int i, eo6[] eo6VarArr, tob[] tobVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            qobVar.setChecked(!qobVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 < qobVarArr.length) {
                    if (qobVarArr[i2].b.h) {
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
            if (i == this.videosRow && eo6VarArr[0].isEnabled() != z) {
                ArrayList arrayList = new ArrayList();
                eo6VarArr[0].a(arrayList, z);
                if (eo6VarArr[0].getSize() > 2097152) {
                    tobVarArr[0].e(arrayList, z);
                }
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[0] = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSetArr[0] = animatorSet2;
                animatorSet2.playTogether(arrayList);
                animatorSetArr[0].addListener(new mn2(animatorSetArr, (byte) 3));
                animatorSetArr[0].setDuration(150L);
                animatorSetArr[0].start();
            }
        }
    }

    public final void o0(qob[] qobVarArr, int i, eo6[] eo6VarArr, int i2, tob[] tobVarArr, int i3, String str, String str2, pdd pddVar, View view) {
        int i4 = this.e;
        xq3 xq3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                xq3Var.c(this.E);
            } else if (i4 == 1) {
                xq3Var.c(this.F);
            } else if (i4 == 2) {
                xq3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (qobVarArr[i5].b.h) {
                int[] iArr = xq3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = xq3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        eo6 eo6Var = eo6VarArr[0];
        if (eo6Var != null) {
            eo6Var.getSize();
            xq3Var.b[i2] = (int) eo6VarArr[0].getSize();
        }
        tob tobVar = tobVarArr[0];
        if (tobVar != null) {
            int i6 = this.videosRow;
            Switch r9 = tobVar.e;
            if (i3 == i6) {
                xq3Var.c = r9.h;
            } else {
                xq3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = ef7.s1(this.currentAccount).Y3.edit();
        edit.putString(str, xq3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            yq3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            yq3.q(i7).R = this.e;
        } else {
            yq3.q(i7).S = this.e;
        }
        edit.commit();
        ((nx0) pddVar.b).y0.run();
        ub9 H = this.b.H(view);
        if (H != null) {
            this.h = true;
            this.a.t(H, i3);
            this.h = false;
        }
        yq3.q(this.currentAccount).g();
        this.J = true;
        m0();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        m0();
        r0();
        return true;
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.J) {
            yq3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        s20 s20Var = this.a;
        if (s20Var != null) {
            s20Var.f();
        }
    }

    public final void p0(float f, int i, final View view) {
        int i2;
        xq3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        ub9 U;
        final tob[] tobVarArr;
        ?? r12;
        ArrayList arrayList;
        int i3;
        int i4;
        float f2;
        float f3;
        int i5;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i6;
        int i7;
        int i8 = i;
        int i9 = this.autoDownloadRow;
        xq3 xq3Var = this.G;
        xq3 xq3Var2 = this.F;
        xq3 xq3Var3 = this.E;
        int i10 = this.f;
        xq3 xq3Var4 = this.H;
        trb trbVar = null;
        if (i8 == i9) {
            int i11 = this.e;
            if (i11 != 3) {
                if (i11 == 0) {
                    xq3Var4.c(xq3Var3);
                } else if (i11 == 1) {
                    xq3Var4.c(xq3Var2);
                } else if (i11 == 2) {
                    xq3Var4.c(xq3Var);
                }
            }
            tob tobVar = (tob) view;
            boolean z8 = tobVar.e.h;
            if (!z8 && xq3Var4.g) {
                System.arraycopy(this.I.a, 0, xq3Var4.a, 0, 4);
            } else {
                xq3Var4.g = !xq3Var4.g;
            }
            if (xq3Var4.g) {
                i6 = xrb.f6;
            } else {
                i6 = xrb.e6;
            }
            view.setTag(Integer.valueOf(i6));
            boolean z9 = !z8;
            if (xq3Var4.g) {
                i7 = xrb.f6;
            } else {
                i7 = xrb.e6;
            }
            tobVar.b(xrb.w0(null, i7, false), z9);
            r0();
            boolean z10 = xq3Var4.g;
            s20 s20Var = this.a;
            int i12 = (this.n ? 1 : 0) + 1;
            if (z10) {
                s20Var.p(i12, 9);
            } else {
                s20Var.q(i12, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = ef7.s1(this.currentAccount).Y3.edit();
            edit.putString(this.K, xq3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i13 = this.currentAccount;
            if (i10 == 0) {
                yq3.q(i13).Q = this.e;
            } else if (i10 == 1) {
                yq3.q(i13).R = this.e;
            } else {
                yq3.q(i13).S = this.e;
            }
            edit.commit();
            tobVar.setChecked(z9);
            yq3.q(this.currentAccount).g();
            this.J = true;
        } else if ((i8 == this.photosRow || i8 == this.videosRow || i8 == this.filesRow || i8 == this.storiesRow) && view.isEnabled()) {
            if (i8 == this.photosRow) {
                i2 = 1;
            } else if (i8 == this.videosRow) {
                i2 = 4;
            } else if (i8 == this.storiesRow) {
                i2 = -1;
            } else {
                i2 = 8;
            }
            final int x = yq3.x(i2);
            int i14 = this.currentAccount;
            if (i10 == 0) {
                o = yq3.q(i14).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i10 == 1) {
                o = yq3.q(i14).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = yq3.q(i14).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            wr7 wr7Var = (wr7) view;
            boolean z11 = wr7Var.e.h;
            if (i8 != this.storiesRow && ((!xd6.a0 || f > hl.M(76.0f)) && (xd6.a0 || f < view.getMeasuredWidth() - hl.M(76.0f)))) {
                if (getParentActivity() == null) {
                    return;
                }
                final pdd pddVar = new pdd(getParentActivity(), (trb) null);
                Object obj = pddVar.b;
                nx0 nx0Var = (nx0) obj;
                nx0Var.v0 = false;
                nx0Var.w0 = false;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ((nx0) obj).O = linearLayout;
                oh5 oh5Var = new oh5(getParentActivity(), xrb.n5, 21, 15, false, null);
                if (i8 == this.photosRow) {
                    oh5Var.setText(xd6.M0(2131753800, null));
                } else if (i8 == this.videosRow) {
                    oh5Var.setText(xd6.M0(2131753789, null));
                } else {
                    oh5Var.setText(xd6.M0(2131753821, null));
                }
                linearLayout.addView(oh5Var, rwe.c(-2.0f, -1));
                eo6[] eo6VarArr = new eo6[1];
                tob[] tobVarArr2 = new tob[1];
                AnimatorSet[] animatorSetArr = new AnimatorSet[1];
                int i15 = 4;
                qob[] qobVarArr = new qob[4];
                int i16 = 0;
                while (i16 < i15) {
                    Activity parentActivity = getParentActivity();
                    ?? frameLayout = new FrameLayout(parentActivity);
                    boolean z12 = xd6.a0;
                    TextView textView = new TextView(parentActivity);
                    frameLayout.a = textView;
                    eo6[] eo6VarArr2 = eo6VarArr;
                    vsb.X(textView, xrb.j5, trbVar);
                    tn8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    if (xd6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    if (z12) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    int i17 = i4 | 48;
                    if (z12) {
                        f2 = 66.0f;
                    } else {
                        f2 = 21.0f;
                    }
                    if (z12) {
                        f3 = 21.0f;
                    } else {
                        f3 = 66.0f;
                    }
                    frameLayout.addView(textView, rwe.d(-1, -1.0f, i17, f2, 0.0f, f3, 0.0f));
                    CheckBoxSquare checkBoxSquare = new CheckBoxSquare(null, parentActivity, true);
                    frameLayout.b = checkBoxSquare;
                    checkBoxSquare.setDuplicateParentStateEnabled(false);
                    checkBoxSquare.setFocusable(false);
                    checkBoxSquare.setFocusableInTouchMode(false);
                    checkBoxSquare.setClickable(false);
                    if (z12) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    frameLayout.addView(checkBoxSquare, rwe.d(18, 18.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                    qobVarArr[i16] = frameLayout;
                    if (i16 == 0) {
                        String M0 = xd6.M0(2131753761, null);
                        if ((o.a[0] & i2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        frameLayout.a(M0, z7, true);
                    } else if (i16 == 1) {
                        String M02 = xd6.M0(2131753759, null);
                        if ((o.a[1] & i2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        frameLayout.a(M02, z6, true);
                    } else if (i16 == 2) {
                        String M03 = xd6.M0(2131753760, null);
                        if ((o.a[2] & i2) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        frameLayout.a(M03, z5, true);
                    } else {
                        String M04 = xd6.M0(2131753762, null);
                        if ((o.a[3] & i2) != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i8 != this.photosRow) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        frameLayout.a(M04, z3, z4);
                    }
                    qobVarArr[i16].setBackgroundDrawable(xrb.L0(false));
                    a3b a3bVar = qobVarArr[i16];
                    xq3 xq3Var5 = o;
                    int i18 = i8;
                    qob[] qobVarArr2 = qobVarArr;
                    x63 x63Var = new x63(this, (qob) frameLayout, qobVarArr2, i18, eo6VarArr2, tobVarArr2, animatorSetArr);
                    i8 = i18;
                    a3bVar.setOnClickListener(x63Var);
                    linearLayout.addView(qobVarArr2[i16], rwe.c(50.0f, -1));
                    i16++;
                    o = xq3Var5;
                    qobVarArr = qobVarArr2;
                    eo6VarArr = eo6VarArr2;
                    i15 = 4;
                    trbVar = null;
                }
                xq3 xq3Var6 = o;
                final eo6[] eo6VarArr3 = eo6VarArr;
                final qob[] qobVarArr3 = qobVarArr;
                if (i8 != this.photosRow) {
                    fpb fpbVar = new fpb(getParentActivity());
                    z63 z63Var = new z63(this, getParentActivity(), i8, fpbVar, tobVarArr2, animatorSetArr);
                    tob[] tobVarArr3 = tobVarArr2;
                    eo6VarArr3[0] = z63Var;
                    z63Var.setSize(xq3Var6.b[x]);
                    linearLayout.addView(eo6VarArr3[0], rwe.o(-1, 50));
                    View tobVar2 = new tob(21, null, getParentActivity(), true);
                    tobVarArr3[0] = tobVar2;
                    linearLayout.addView(tobVar2, rwe.o(-1, 48));
                    tobVarArr3[0].setOnClickListener(new t81(tobVarArr3, (byte) 25));
                    vsb.h(xrb.a7, null, fpbVar);
                    linearLayout.addView(fpbVar, rwe.o(-1, -2));
                    i8 = i;
                    if (i8 == this.videosRow) {
                        eo6VarArr3[0].setText(xd6.M0(2131753816, null));
                        tobVarArr3[0].f(xd6.M0(2131753796, null), xq3Var6.c, false);
                        fpbVar.setText(xd6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, hl.j0(xq3Var6.b[x], false, false)));
                        xq3Var6 = xq3Var6;
                        tobVarArr = tobVarArr3;
                    } else {
                        eo6VarArr3[0].setText(xd6.M0(2131753817, null));
                        tobVarArr3[0].f(xd6.M0(2131753798, null), xq3Var6.d, false);
                        fpbVar.setText(xd6.M0(2131753797, null));
                        tobVarArr = tobVarArr3;
                    }
                } else {
                    eo6VarArr3[0] = null;
                    tobVarArr2[0] = null;
                    View view2 = new View(getParentActivity());
                    vsb.h(xrb.d7, null, view2);
                    linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                    tobVarArr = tobVarArr2;
                }
                if (i8 == this.videosRow) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < 4) {
                            if (qobVarArr3[i19].b.h) {
                                arrayList = null;
                                r12 = 0;
                                break;
                            }
                            i19++;
                        } else {
                            r12 = 0;
                            arrayList = null;
                            eo6VarArr3[0].a(null, false);
                            tobVarArr[0].e(null, false);
                            break;
                        }
                    }
                    if (xq3Var6.b[x] <= 2097152) {
                        tobVarArr[r12].e(arrayList, r12);
                    }
                }
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                frameLayout2.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
                linearLayout.addView(frameLayout2, rwe.o(-1, 52));
                TextView textView2 = new TextView(getParentActivity());
                textView2.setTextSize(1, 14.0f);
                int i20 = xrb.n5;
                vsb.X(textView2, i20, null);
                textView2.setGravity(17);
                textView2.setTypeface(hl.o());
                textView2.setText(xd6.M0(2131752562, null).toUpperCase());
                textView2.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
                frameLayout2.addView(textView2, rwe.e(-2, 36, 51));
                textView2.setOnClickListener(new t81(pddVar, (byte) 26));
                TextView textView3 = new TextView(getParentActivity());
                textView3.setTextSize(1, 14.0f);
                vsb.X(textView3, i20, null);
                textView3.setGravity(17);
                textView3.setTypeface(hl.o());
                textView3.setText(xd6.M0(2131745666, null).toUpperCase());
                textView3.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
                frameLayout2.addView(textView3, rwe.e(-2, 36, 53));
                final int i21 = i8;
                final int i22 = i2;
                final String str3 = str;
                final String str4 = str2;
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view3) {
                        DataAutoDownloadActivity.this.o0(qobVarArr3, i22, eo6VarArr3, x, tobVarArr, i21, str3, str4, pddVar, view);
                    }
                });
                showDialog((nx0) obj);
                return;
            }
            xq3 xq3Var7 = o;
            int i23 = i2;
            String str5 = str;
            String str6 = str2;
            int i24 = this.e;
            if (i24 != 3) {
                if (i24 == 0) {
                    xq3Var4.c(xq3Var3);
                } else if (i24 == 1) {
                    xq3Var4.c(xq3Var2);
                } else if (i24 == 2) {
                    xq3Var4.c(xq3Var);
                }
            }
            if (i8 == this.storiesRow) {
                xq3Var4.e = !z11;
            } else {
                int i25 = 0;
                while (true) {
                    if (i25 < xq3Var4.a.length) {
                        if ((xq3Var7.a[i25] & i23) != 0) {
                            z = true;
                            break;
                        }
                        i25++;
                    } else {
                        z = false;
                        break;
                    }
                }
                int i26 = 0;
                while (true) {
                    int[] iArr = xq3Var4.a;
                    if (i26 >= iArr.length) {
                        break;
                    }
                    if (z11) {
                        iArr[i26] = iArr[i26] & (~i23);
                    } else if (!z) {
                        iArr[i26] = iArr[i26] | i23;
                    }
                    i26++;
                }
            }
            SharedPreferences.Editor edit2 = ef7.s1(this.currentAccount).Y3.edit();
            edit2.putString(str5, xq3Var4.toString());
            this.e = 3;
            edit2.putInt(str6, 3);
            int i27 = this.currentAccount;
            if (i10 == 0) {
                yq3.q(i27).Q = this.e;
                z2 = true;
            } else {
                z2 = true;
                if (i10 == 1) {
                    yq3.q(i27).R = this.e;
                } else {
                    yq3.q(i27).S = this.e;
                }
            }
            edit2.commit();
            wr7Var.setChecked(z11 ^ z2);
            ra9 ra9Var = this.b;
            View G = ra9Var.G(view);
            if (G == null) {
                U = null;
            } else {
                U = ra9Var.U(G);
            }
            if (U != null) {
                this.a.t(U, i8);
            }
            yq3.q(this.currentAccount).g();
            this.J = true;
            m0();
        }
    }

    public final void q0(uqa uqaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            xq3 xq3Var = (xq3) arrayList.get(i);
            if (xq3Var == this.E) {
                strArr[i] = xd6.M0(2131753818, null);
            } else if (xq3Var == this.F) {
                strArr[i] = xd6.M0(2131753814, null);
            } else if (xq3Var == this.G) {
                strArr[i] = xd6.M0(2131753819, null);
            } else {
                strArr[i] = xd6.M0(2131753825, null);
            }
        }
        uqaVar.b(this.d, null, strArr);
    }

    public final void r0() {
        this.autoDownloadRow = 0;
        this.y = 2;
        this.n = true;
        if (this.H.g) {
            this.r = 2;
            this.usageProgressRow = 3;
            this.s = 4;
            this.w = 5;
            this.photosRow = 6;
            this.videosRow = 7;
            this.filesRow = 8;
            this.storiesRow = 9;
            this.y = 11;
            this.x = 10;
            return;
        }
        this.r = -1;
        this.usageProgressRow = -1;
        this.s = -1;
        this.w = -1;
        this.photosRow = -1;
        this.videosRow = -1;
        this.filesRow = -1;
        this.storiesRow = -1;
        this.x = -1;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
