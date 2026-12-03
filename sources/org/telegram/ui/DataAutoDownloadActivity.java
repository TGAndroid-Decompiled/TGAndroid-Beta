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
    public final ls3 E;
    public final ls3 F;
    public final ls3 G;
    public final ls3 H;
    public final ls3 I;
    public boolean J;
    public final String K;
    public final String L;
    public p30 a;
    private int autoDownloadRow;
    public lc9 b;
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
        ls3 ls3Var = ms3.q(this.currentAccount).K;
        this.E = ls3Var;
        ls3 ls3Var2 = ms3.q(this.currentAccount).L;
        this.F = ls3Var2;
        ls3 ls3Var3 = ms3.q(this.currentAccount).M;
        this.G = ls3Var3;
        if (i == 0) {
            this.e = ms3.q(this.currentAccount).Q;
            this.H = ms3.q(this.currentAccount).N;
            this.I = ls3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = ms3.q(i2).R;
            this.H = ms3.q(this.currentAccount).O;
            this.I = ls3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = ms3.q(i2).S;
        this.H = ms3.q(this.currentAccount).P;
        this.I = ls3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.N6));
        hashSet.add(Integer.valueOf(wtb.M6));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.g6));
        hashSet.add(Integer.valueOf(wtb.e6));
        hashSet.add(Integer.valueOf(wtb.f6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(of6.M0(2131753809, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(of6.M0(2131753804, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(of6.M0(2131753807, null));
        }
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && ((ActionBarLayout) qo5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 8));
        this.a = new p30(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        lc9 lc9Var = new lc9(context, null);
        this.b = lc9Var;
        lc9Var.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((yd3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new u86(1, false));
        frameLayout.addView(this.b, sye.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new dv2(this, (byte) 13));
        return this.fragmentView;
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.b, 16, new Class[]{fj5.class, pt7.class, rsa.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.O6));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.P6));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.Q6));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.R6));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.S6));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.T6));
        arrayList.add(new wub(this.b, 0, new Class[]{pt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.M6));
        arrayList.add(new wub(this.b, 0, new Class[]{pt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.N6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ls3 ls3Var = this.E;
        arrayList.add(ls3Var);
        ls3 ls3Var2 = this.F;
        arrayList.add(ls3Var2);
        ls3 ls3Var3 = this.G;
        arrayList.add(ls3Var3);
        ls3 ls3Var4 = this.H;
        if (!ls3Var4.a(ls3Var) && !ls3Var4.a(ls3Var2) && !ls3Var4.a(ls3Var3)) {
            arrayList.add(ls3Var4);
        }
        Collections.sort(arrayList, new b23((byte) 2));
        int i = this.e;
        if (i != 0 && (i != 3 || !ls3Var4.a(ls3Var))) {
            int i2 = this.e;
            if (i2 != 1 && (i2 != 3 || !ls3Var4.a(ls3Var2))) {
                int i3 = this.e;
                if (i3 != 2 && (i3 != 3 || !ls3Var4.a(ls3Var3))) {
                    this.d = arrayList.indexOf(ls3Var4);
                } else {
                    this.d = arrayList.indexOf(ls3Var3);
                }
            } else {
                this.d = arrayList.indexOf(ls3Var2);
            }
        } else {
            this.d = arrayList.indexOf(ls3Var);
        }
        lc9 lc9Var = this.b;
        if (lc9Var != null) {
            od9 L = lc9Var.L(this.usageProgressRow);
            if (L != null) {
                View view = L.a;
                if (view instanceof rsa) {
                    r0((rsa) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void o0(qqb qqbVar, qqb[] qqbVarArr, int i, up6[] up6VarArr, tqb[] tqbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            qqbVar.setChecked(!qqbVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 < qqbVarArr.length) {
                    if (qqbVarArr[i2].b.h) {
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
            if (i == this.videosRow && up6VarArr[0].isEnabled() != z) {
                ArrayList arrayList = new ArrayList();
                up6VarArr[0].a(arrayList, z);
                if (up6VarArr[0].getSize() > 2097152) {
                    tqbVarArr[0].e(arrayList, z);
                }
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[0] = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSetArr[0] = animatorSet2;
                animatorSet2.playTogether(arrayList);
                animatorSetArr[0].addListener(new ei2(animatorSetArr, (byte) 5));
                animatorSetArr[0].setDuration(150L);
                animatorSetArr[0].start();
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        n0();
        s0();
        return true;
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.J) {
            ms3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        p30 p30Var = this.a;
        if (p30Var != null) {
            p30Var.f();
        }
    }

    public final void p0(qqb[] qqbVarArr, int i, up6[] up6VarArr, int i2, tqb[] tqbVarArr, int i3, String str, String str2, rfd rfdVar, View view) {
        int i4 = this.e;
        ls3 ls3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                ls3Var.c(this.E);
            } else if (i4 == 1) {
                ls3Var.c(this.F);
            } else if (i4 == 2) {
                ls3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (qqbVarArr[i5].b.h) {
                int[] iArr = ls3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = ls3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        up6 up6Var = up6VarArr[0];
        if (up6Var != null) {
            up6Var.getSize();
            ls3Var.b[i2] = (int) up6VarArr[0].getSize();
        }
        tqb tqbVar = tqbVarArr[0];
        if (tqbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = tqbVar.e;
            if (i3 == i6) {
                ls3Var.c = r9.h;
            } else {
                ls3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = yg7.s1(this.currentAccount).Y3.edit();
        edit.putString(str, ls3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            ms3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            ms3.q(i7).R = this.e;
        } else {
            ms3.q(i7).S = this.e;
        }
        edit.commit();
        ((ky0) rfdVar.a).w0.run();
        od9 H = this.b.H(view);
        if (H != null) {
            this.h = true;
            this.a.t(H, i3);
            this.h = false;
        }
        ms3.q(this.currentAccount).g();
        this.J = true;
        n0();
    }

    public final void q0(float f, int i, final View view) {
        int i2;
        ls3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        od9 U;
        rfd rfdVar;
        final tqb[] tqbVarArr;
        ?? r15;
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
        ls3 ls3Var = this.G;
        ls3 ls3Var2 = this.F;
        ls3 ls3Var3 = this.E;
        int i10 = this.f;
        ls3 ls3Var4 = this.H;
        rtb rtbVar = null;
        if (i8 == i9) {
            int i11 = this.e;
            if (i11 != 3) {
                if (i11 == 0) {
                    ls3Var4.c(ls3Var3);
                } else if (i11 == 1) {
                    ls3Var4.c(ls3Var2);
                } else if (i11 == 2) {
                    ls3Var4.c(ls3Var);
                }
            }
            tqb tqbVar = (tqb) view;
            boolean z8 = tqbVar.e.h;
            if (!z8 && ls3Var4.g) {
                System.arraycopy(this.I.a, 0, ls3Var4.a, 0, 4);
            } else {
                ls3Var4.g = !ls3Var4.g;
            }
            if (ls3Var4.g) {
                i6 = wtb.f6;
            } else {
                i6 = wtb.e6;
            }
            view.setTag(Integer.valueOf(i6));
            boolean z9 = !z8;
            if (ls3Var4.g) {
                i7 = wtb.f6;
            } else {
                i7 = wtb.e6;
            }
            tqbVar.b(wtb.w0(null, i7, false), z9);
            s0();
            boolean z10 = ls3Var4.g;
            p30 p30Var = this.a;
            int i12 = (this.n ? 1 : 0) + 1;
            if (z10) {
                p30Var.p(i12, 9);
            } else {
                p30Var.q(i12, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = yg7.s1(this.currentAccount).Y3.edit();
            edit.putString(this.K, ls3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i13 = this.currentAccount;
            if (i10 == 0) {
                ms3.q(i13).Q = this.e;
            } else if (i10 == 1) {
                ms3.q(i13).R = this.e;
            } else {
                ms3.q(i13).S = this.e;
            }
            edit.commit();
            tqbVar.setChecked(z9);
            ms3.q(this.currentAccount).g();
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
            final int x = ms3.x(i2);
            int i14 = this.currentAccount;
            if (i10 == 0) {
                o = ms3.q(i14).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i10 == 1) {
                o = ms3.q(i14).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = ms3.q(i14).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            pt7 pt7Var = (pt7) view;
            boolean z11 = pt7Var.e.h;
            if (i8 != this.storiesRow && ((!of6.a0 || f > ol.M(76.0f)) && (of6.a0 || f < view.getMeasuredWidth() - ol.M(76.0f)))) {
                if (getParentActivity() == null) {
                    return;
                }
                rfd rfdVar2 = new rfd(getParentActivity(), null);
                ky0 ky0Var = (ky0) rfdVar2.a;
                ky0Var.t0 = false;
                ky0Var.u0 = false;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ((ky0) rfdVar2.a).N = linearLayout;
                fj5 fj5Var = new fj5(getParentActivity(), wtb.n5, 21, 15, false, null);
                if (i8 == this.photosRow) {
                    fj5Var.setText(of6.M0(2131753800, null));
                } else if (i8 == this.videosRow) {
                    fj5Var.setText(of6.M0(2131753789, null));
                } else {
                    fj5Var.setText(of6.M0(2131753821, null));
                }
                linearLayout.addView(fj5Var, sye.c(-2.0f, -1));
                up6[] up6VarArr = new up6[1];
                tqb[] tqbVarArr2 = new tqb[1];
                AnimatorSet[] animatorSetArr = new AnimatorSet[1];
                int i15 = 4;
                qqb[] qqbVarArr = new qqb[4];
                int i16 = 0;
                while (i16 < i15) {
                    Activity parentActivity = getParentActivity();
                    ?? frameLayout = new FrameLayout(parentActivity);
                    boolean z12 = of6.a0;
                    TextView textView = new TextView(parentActivity);
                    frameLayout.a = textView;
                    uub.X(textView, wtb.j5, rtbVar);
                    np8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    if (of6.a0) {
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
                    frameLayout.addView(textView, sye.d(-1, -1.0f, i17, f2, 0.0f, f3, 0.0f));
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
                    frameLayout.addView(checkBoxSquare, sye.d(18, 18.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                    qqbVarArr[i16] = frameLayout;
                    if (i16 == 0) {
                        String M0 = of6.M0(2131753761, null);
                        if ((o.a[0] & i2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        frameLayout.a(M0, z7, true);
                    } else if (i16 == 1) {
                        String M02 = of6.M0(2131753759, null);
                        if ((o.a[1] & i2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        frameLayout.a(M02, z6, true);
                    } else if (i16 == 2) {
                        String M03 = of6.M0(2131753760, null);
                        if ((o.a[2] & i2) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        frameLayout.a(M03, z5, true);
                    } else {
                        String M04 = of6.M0(2131753762, null);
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
                    qqbVarArr[i16].setBackgroundDrawable(wtb.L0(false));
                    a3c a3cVar = qqbVarArr[i16];
                    ls3 ls3Var5 = o;
                    up6[] up6VarArr2 = up6VarArr;
                    int i18 = i8;
                    qqb[] qqbVarArr2 = qqbVarArr;
                    k83 k83Var = new k83(this, (qqb) frameLayout, qqbVarArr2, i18, up6VarArr2, tqbVarArr2, animatorSetArr);
                    i8 = i18;
                    a3cVar.setOnClickListener(k83Var);
                    linearLayout.addView(qqbVarArr2[i16], sye.c(50.0f, -1));
                    i16++;
                    up6VarArr = up6VarArr2;
                    qqbVarArr = qqbVarArr2;
                    i15 = 4;
                    rtbVar = null;
                    animatorSetArr = animatorSetArr;
                    o = ls3Var5;
                }
                ls3 ls3Var6 = o;
                final qqb[] qqbVarArr3 = qqbVarArr;
                AnimatorSet[] animatorSetArr2 = animatorSetArr;
                final up6[] up6VarArr3 = up6VarArr;
                if (i8 != this.photosRow) {
                    frb frbVar = new frb(getParentActivity());
                    m83 m83Var = new m83(this, getParentActivity(), i8, frbVar, tqbVarArr2, animatorSetArr2);
                    tqb[] tqbVarArr3 = tqbVarArr2;
                    up6VarArr3[0] = m83Var;
                    m83Var.setSize(ls3Var6.b[x]);
                    linearLayout.addView(up6VarArr3[0], sye.o(-1, 50));
                    View tqbVar2 = new tqb(21, null, getParentActivity(), true);
                    tqbVarArr3[0] = tqbVar2;
                    linearLayout.addView(tqbVar2, sye.o(-1, 48));
                    tqbVarArr3[0].setOnClickListener(new r91(tqbVarArr3, (byte) 25));
                    uub.h(wtb.a7, null, frbVar);
                    linearLayout.addView(frbVar, sye.o(-1, -2));
                    i8 = i;
                    if (i8 == this.videosRow) {
                        up6VarArr3[0].setText(of6.M0(2131753816, null));
                        tqbVarArr3[0].f(of6.M0(2131753796, null), ls3Var6.c, false);
                        rfdVar = rfdVar2;
                        frbVar.setText(of6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, ol.j0(ls3Var6.b[x], false, false)));
                        tqbVarArr = tqbVarArr3;
                    } else {
                        rfdVar = rfdVar2;
                        up6VarArr3[0].setText(of6.M0(2131753817, null));
                        tqbVarArr3[0].f(of6.M0(2131753798, null), ls3Var6.d, false);
                        frbVar.setText(of6.M0(2131753797, null));
                        tqbVarArr = tqbVarArr3;
                    }
                } else {
                    rfdVar = rfdVar2;
                    up6VarArr3[0] = null;
                    tqbVarArr2[0] = null;
                    View view2 = new View(getParentActivity());
                    uub.h(wtb.d7, null, view2);
                    linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                    tqbVarArr = tqbVarArr2;
                }
                if (i8 == this.videosRow) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < 4) {
                            if (qqbVarArr3[i19].b.h) {
                                arrayList = null;
                                r15 = 0;
                                break;
                            }
                            i19++;
                        } else {
                            r15 = 0;
                            arrayList = null;
                            up6VarArr3[0].a(null, false);
                            tqbVarArr[0].e(null, false);
                            break;
                        }
                    }
                    if (ls3Var6.b[x] <= 2097152) {
                        tqbVarArr[r15].e(arrayList, r15);
                    }
                }
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                frameLayout2.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
                linearLayout.addView(frameLayout2, sye.o(-1, 52));
                TextView textView2 = new TextView(getParentActivity());
                textView2.setTextSize(1, 14.0f);
                int i20 = wtb.n5;
                uub.X(textView2, i20, null);
                textView2.setGravity(17);
                textView2.setTypeface(ol.o());
                textView2.setText(of6.M0(2131752562, null).toUpperCase());
                textView2.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
                frameLayout2.addView(textView2, sye.e(-2, 36, 51));
                final rfd rfdVar3 = rfdVar;
                textView2.setOnClickListener(new r91(rfdVar3, (byte) 26));
                TextView textView3 = new TextView(getParentActivity());
                textView3.setTextSize(1, 14.0f);
                uub.X(textView3, i20, null);
                textView3.setGravity(17);
                textView3.setTypeface(ol.o());
                textView3.setText(of6.M0(2131745661, null).toUpperCase());
                textView3.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
                frameLayout2.addView(textView3, sye.e(-2, 36, 53));
                final String str3 = str;
                final String str4 = str2;
                final int i21 = i8;
                final int i22 = i2;
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view3) {
                        DataAutoDownloadActivity.this.p0(qqbVarArr3, i22, up6VarArr3, x, tqbVarArr, i21, str3, str4, rfdVar3, view);
                    }
                });
                showDialog((ky0) rfdVar3.a);
                return;
            }
            ls3 ls3Var7 = o;
            int i23 = i2;
            String str5 = str;
            String str6 = str2;
            int i24 = this.e;
            if (i24 != 3) {
                if (i24 == 0) {
                    ls3Var4.c(ls3Var3);
                } else if (i24 == 1) {
                    ls3Var4.c(ls3Var2);
                } else if (i24 == 2) {
                    ls3Var4.c(ls3Var);
                }
            }
            if (i8 == this.storiesRow) {
                ls3Var4.e = !z11;
            } else {
                int i25 = 0;
                while (true) {
                    if (i25 < ls3Var4.a.length) {
                        if ((ls3Var7.a[i25] & i23) != 0) {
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
                    int[] iArr = ls3Var4.a;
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
            SharedPreferences.Editor edit2 = yg7.s1(this.currentAccount).Y3.edit();
            edit2.putString(str5, ls3Var4.toString());
            this.e = 3;
            edit2.putInt(str6, 3);
            int i27 = this.currentAccount;
            if (i10 == 0) {
                ms3.q(i27).Q = this.e;
                z2 = true;
            } else {
                z2 = true;
                if (i10 == 1) {
                    ms3.q(i27).R = this.e;
                } else {
                    ms3.q(i27).S = this.e;
                }
            }
            edit2.commit();
            pt7Var.setChecked(z11 ^ z2);
            lc9 lc9Var = this.b;
            View G = lc9Var.G(view);
            if (G == null) {
                U = null;
            } else {
                U = lc9Var.U(G);
            }
            if (U != null) {
                this.a.t(U, i8);
            }
            ms3.q(this.currentAccount).g();
            this.J = true;
            n0();
        }
    }

    public final void r0(rsa rsaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            ls3 ls3Var = (ls3) arrayList.get(i);
            if (ls3Var == this.E) {
                strArr[i] = of6.M0(2131753818, null);
            } else if (ls3Var == this.F) {
                strArr[i] = of6.M0(2131753814, null);
            } else if (ls3Var == this.G) {
                strArr[i] = of6.M0(2131753819, null);
            } else {
                strArr[i] = of6.M0(2131753825, null);
            }
        }
        rsaVar.b(this.d, null, strArr);
    }

    public final void s0() {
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
