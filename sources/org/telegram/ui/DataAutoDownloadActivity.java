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
    public final rr3 E;
    public final rr3 F;
    public final rr3 G;
    public final rr3 H;
    public final rr3 I;
    public boolean J;
    public final String K;
    public final String L;
    public c30 a;
    private int autoDownloadRow;
    public qb9 b;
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
        rr3 rr3Var = sr3.q(this.currentAccount).K;
        this.E = rr3Var;
        rr3 rr3Var2 = sr3.q(this.currentAccount).L;
        this.F = rr3Var2;
        rr3 rr3Var3 = sr3.q(this.currentAccount).M;
        this.G = rr3Var3;
        if (i == 0) {
            this.e = sr3.q(this.currentAccount).Q;
            this.H = sr3.q(this.currentAccount).N;
            this.I = rr3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = sr3.q(i2).R;
            this.H = sr3.q(this.currentAccount).O;
            this.I = rr3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = sr3.q(i2).S;
        this.H = sr3.q(this.currentAccount).P;
        this.I = rr3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(zsb.y6));
        hashSet.add(Integer.valueOf(zsb.N6));
        hashSet.add(Integer.valueOf(zsb.M6));
        hashSet.add(Integer.valueOf(zsb.B6));
        hashSet.add(Integer.valueOf(zsb.z6));
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.g6));
        hashSet.add(Integer.valueOf(zsb.e6));
        hashSet.add(Integer.valueOf(zsb.f6));
        hashSet.add(Integer.valueOf(zsb.L6));
        hashSet.add(Integer.valueOf(zsb.i6));
        hashSet.add(Integer.valueOf(zsb.t8));
        hashSet.add(Integer.valueOf(zsb.A8));
        hashSet.add(Integer.valueOf(zsb.v8));
        hashSet.add(Integer.valueOf(zsb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(ue6.M0(2131753809, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(ue6.M0(2131753804, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(ue6.M0(2131753807, null));
        }
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 8));
        this.a = new c30(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        qb9 qb9Var = new qb9(context, null);
        this.b = qb9Var;
        qb9Var.x1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((fd3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new a86(1, false));
        frameLayout.addView(this.b, rxe.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new ku2(this, (byte) 13));
        return this.fragmentView;
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ztb(this.b, 16, new Class[]{li5.class, ws7.class, vra.class}, (Paint) null, (Drawable[]) null, (ytb) null, zsb.d6));
        arrayList.add(new ztb(this.b, 0, new Class[]{wpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, zsb.O6));
        arrayList.add(new ztb(this.b, 0, new Class[]{wpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, zsb.P6));
        arrayList.add(new ztb(this.b, 0, new Class[]{wpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, zsb.Q6));
        arrayList.add(new ztb(this.b, 0, new Class[]{wpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, zsb.R6));
        arrayList.add(new ztb(this.b, 0, new Class[]{wpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, zsb.S6));
        arrayList.add(new ztb(this.b, 0, new Class[]{wpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, zsb.T6));
        arrayList.add(new ztb(this.b, 0, new Class[]{ws7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, zsb.M6));
        arrayList.add(new ztb(this.b, 0, new Class[]{ws7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, zsb.N6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        rr3 rr3Var = this.E;
        arrayList.add(rr3Var);
        rr3 rr3Var2 = this.F;
        arrayList.add(rr3Var2);
        rr3 rr3Var3 = this.G;
        arrayList.add(rr3Var3);
        rr3 rr3Var4 = this.H;
        if (!rr3Var4.a(rr3Var) && !rr3Var4.a(rr3Var2) && !rr3Var4.a(rr3Var3)) {
            arrayList.add(rr3Var4);
        }
        Collections.sort(arrayList, new i13((byte) 2));
        int i = this.e;
        if (i != 0 && (i != 3 || !rr3Var4.a(rr3Var))) {
            int i2 = this.e;
            if (i2 != 1 && (i2 != 3 || !rr3Var4.a(rr3Var2))) {
                int i3 = this.e;
                if (i3 != 2 && (i3 != 3 || !rr3Var4.a(rr3Var3))) {
                    this.d = arrayList.indexOf(rr3Var4);
                } else {
                    this.d = arrayList.indexOf(rr3Var3);
                }
            } else {
                this.d = arrayList.indexOf(rr3Var2);
            }
        } else {
            this.d = arrayList.indexOf(rr3Var);
        }
        qb9 qb9Var = this.b;
        if (qb9Var != null) {
            vc9 L = qb9Var.L(this.usageProgressRow);
            if (L != null) {
                View view = L.a;
                if (view instanceof vra) {
                    q0((vra) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void n0(tpb tpbVar, tpb[] tpbVarArr, int i, bp6[] bp6VarArr, wpb[] wpbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            tpbVar.setChecked(!tpbVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 < tpbVarArr.length) {
                    if (tpbVarArr[i2].b.h) {
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
            if (i == this.videosRow && bp6VarArr[0].isEnabled() != z) {
                ArrayList arrayList = new ArrayList();
                bp6VarArr[0].a(arrayList, z);
                if (bp6VarArr[0].getSize() > 2097152) {
                    wpbVarArr[0].e(arrayList, z);
                }
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[0] = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSetArr[0] = animatorSet2;
                animatorSet2.playTogether(arrayList);
                animatorSetArr[0].addListener(new rh2(animatorSetArr, (byte) 5));
                animatorSetArr[0].setDuration(150L);
                animatorSetArr[0].start();
            }
        }
    }

    public final void o0(tpb[] tpbVarArr, int i, bp6[] bp6VarArr, int i2, wpb[] wpbVarArr, int i3, String str, String str2, oed oedVar, View view) {
        int i4 = this.e;
        rr3 rr3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                rr3Var.c(this.E);
            } else if (i4 == 1) {
                rr3Var.c(this.F);
            } else if (i4 == 2) {
                rr3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (tpbVarArr[i5].b.h) {
                int[] iArr = rr3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = rr3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        bp6 bp6Var = bp6VarArr[0];
        if (bp6Var != null) {
            bp6Var.getSize();
            rr3Var.b[i2] = (int) bp6VarArr[0].getSize();
        }
        wpb wpbVar = wpbVarArr[0];
        if (wpbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = wpbVar.e;
            if (i3 == i6) {
                rr3Var.c = r9.h;
            } else {
                rr3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = fg7.s1(this.currentAccount).Y3.edit();
        edit.putString(str, rr3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            sr3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            sr3.q(i7).R = this.e;
        } else {
            sr3.q(i7).S = this.e;
        }
        edit.commit();
        ((yx0) oedVar.a).w0.run();
        vc9 H = this.b.H(view);
        if (H != null) {
            this.h = true;
            this.a.t(H, i3);
            this.h = false;
        }
        sr3.q(this.currentAccount).g();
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
            sr3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        c30 c30Var = this.a;
        if (c30Var != null) {
            c30Var.f();
        }
    }

    public final void p0(float f, int i, final View view) {
        int i2;
        rr3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        vc9 U;
        oed oedVar;
        final wpb[] wpbVarArr;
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
        rr3 rr3Var = this.G;
        rr3 rr3Var2 = this.F;
        rr3 rr3Var3 = this.E;
        int i10 = this.f;
        rr3 rr3Var4 = this.H;
        vsb vsbVar = null;
        if (i8 == i9) {
            int i11 = this.e;
            if (i11 != 3) {
                if (i11 == 0) {
                    rr3Var4.c(rr3Var3);
                } else if (i11 == 1) {
                    rr3Var4.c(rr3Var2);
                } else if (i11 == 2) {
                    rr3Var4.c(rr3Var);
                }
            }
            wpb wpbVar = (wpb) view;
            boolean z8 = wpbVar.e.h;
            if (!z8 && rr3Var4.g) {
                System.arraycopy(this.I.a, 0, rr3Var4.a, 0, 4);
            } else {
                rr3Var4.g = !rr3Var4.g;
            }
            if (rr3Var4.g) {
                i6 = zsb.f6;
            } else {
                i6 = zsb.e6;
            }
            view.setTag(Integer.valueOf(i6));
            boolean z9 = !z8;
            if (rr3Var4.g) {
                i7 = zsb.f6;
            } else {
                i7 = zsb.e6;
            }
            wpbVar.b(zsb.w0(null, i7, false), z9);
            r0();
            boolean z10 = rr3Var4.g;
            c30 c30Var = this.a;
            int i12 = (this.n ? 1 : 0) + 1;
            if (z10) {
                c30Var.p(i12, 9);
            } else {
                c30Var.q(i12, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = fg7.s1(this.currentAccount).Y3.edit();
            edit.putString(this.K, rr3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i13 = this.currentAccount;
            if (i10 == 0) {
                sr3.q(i13).Q = this.e;
            } else if (i10 == 1) {
                sr3.q(i13).R = this.e;
            } else {
                sr3.q(i13).S = this.e;
            }
            edit.commit();
            wpbVar.setChecked(z9);
            sr3.q(this.currentAccount).g();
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
            final int x = sr3.x(i2);
            int i14 = this.currentAccount;
            if (i10 == 0) {
                o = sr3.q(i14).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i10 == 1) {
                o = sr3.q(i14).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = sr3.q(i14).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            ws7 ws7Var = (ws7) view;
            boolean z11 = ws7Var.e.h;
            if (i8 != this.storiesRow && ((!ue6.a0 || f > gl.M(76.0f)) && (ue6.a0 || f < view.getMeasuredWidth() - gl.M(76.0f)))) {
                if (getParentActivity() == null) {
                    return;
                }
                oed oedVar2 = new oed(getParentActivity(), null);
                yx0 yx0Var = (yx0) oedVar2.a;
                yx0Var.t0 = false;
                yx0Var.u0 = false;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ((yx0) oedVar2.a).N = linearLayout;
                li5 li5Var = new li5(getParentActivity(), zsb.n5, 21, 15, false, null);
                if (i8 == this.photosRow) {
                    li5Var.setText(ue6.M0(2131753800, null));
                } else if (i8 == this.videosRow) {
                    li5Var.setText(ue6.M0(2131753789, null));
                } else {
                    li5Var.setText(ue6.M0(2131753821, null));
                }
                linearLayout.addView(li5Var, rxe.c(-2.0f, -1));
                bp6[] bp6VarArr = new bp6[1];
                wpb[] wpbVarArr2 = new wpb[1];
                AnimatorSet[] animatorSetArr = new AnimatorSet[1];
                int i15 = 4;
                tpb[] tpbVarArr = new tpb[4];
                int i16 = 0;
                while (i16 < i15) {
                    Activity parentActivity = getParentActivity();
                    ?? frameLayout = new FrameLayout(parentActivity);
                    boolean z12 = ue6.a0;
                    TextView textView = new TextView(parentActivity);
                    frameLayout.a = textView;
                    xtb.X(textView, zsb.j5, vsbVar);
                    vo8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    if (ue6.a0) {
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
                    frameLayout.addView(textView, rxe.d(-1, -1.0f, i17, f2, 0.0f, f3, 0.0f));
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
                    frameLayout.addView(checkBoxSquare, rxe.d(18, 18.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                    tpbVarArr[i16] = frameLayout;
                    if (i16 == 0) {
                        String M0 = ue6.M0(2131753761, null);
                        if ((o.a[0] & i2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        frameLayout.a(M0, z7, true);
                    } else if (i16 == 1) {
                        String M02 = ue6.M0(2131753759, null);
                        if ((o.a[1] & i2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        frameLayout.a(M02, z6, true);
                    } else if (i16 == 2) {
                        String M03 = ue6.M0(2131753760, null);
                        if ((o.a[2] & i2) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        frameLayout.a(M03, z5, true);
                    } else {
                        String M04 = ue6.M0(2131753762, null);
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
                    tpbVarArr[i16].setBackgroundDrawable(zsb.L0(false));
                    a3a a3aVar = tpbVarArr[i16];
                    rr3 rr3Var5 = o;
                    bp6[] bp6VarArr2 = bp6VarArr;
                    int i18 = i8;
                    tpb[] tpbVarArr2 = tpbVarArr;
                    r73 r73Var = new r73(this, (tpb) frameLayout, tpbVarArr2, i18, bp6VarArr2, wpbVarArr2, animatorSetArr);
                    i8 = i18;
                    a3aVar.setOnClickListener(r73Var);
                    linearLayout.addView(tpbVarArr2[i16], rxe.c(50.0f, -1));
                    i16++;
                    bp6VarArr = bp6VarArr2;
                    tpbVarArr = tpbVarArr2;
                    i15 = 4;
                    vsbVar = null;
                    animatorSetArr = animatorSetArr;
                    o = rr3Var5;
                }
                rr3 rr3Var6 = o;
                final tpb[] tpbVarArr3 = tpbVarArr;
                AnimatorSet[] animatorSetArr2 = animatorSetArr;
                final bp6[] bp6VarArr3 = bp6VarArr;
                if (i8 != this.photosRow) {
                    iqb iqbVar = new iqb(getParentActivity());
                    t73 t73Var = new t73(this, getParentActivity(), i8, iqbVar, wpbVarArr2, animatorSetArr2);
                    wpb[] wpbVarArr3 = wpbVarArr2;
                    bp6VarArr3[0] = t73Var;
                    t73Var.setSize(rr3Var6.b[x]);
                    linearLayout.addView(bp6VarArr3[0], rxe.o(-1, 50));
                    View wpbVar2 = new wpb(21, null, getParentActivity(), true);
                    wpbVarArr3[0] = wpbVar2;
                    linearLayout.addView(wpbVar2, rxe.o(-1, 48));
                    wpbVarArr3[0].setOnClickListener(new f91(wpbVarArr3, (byte) 25));
                    xtb.h(zsb.a7, null, iqbVar);
                    linearLayout.addView(iqbVar, rxe.o(-1, -2));
                    i8 = i;
                    if (i8 == this.videosRow) {
                        bp6VarArr3[0].setText(ue6.M0(2131753816, null));
                        wpbVarArr3[0].f(ue6.M0(2131753796, null), rr3Var6.c, false);
                        oedVar = oedVar2;
                        iqbVar.setText(ue6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, gl.j0(rr3Var6.b[x], false, false)));
                        wpbVarArr = wpbVarArr3;
                    } else {
                        oedVar = oedVar2;
                        bp6VarArr3[0].setText(ue6.M0(2131753817, null));
                        wpbVarArr3[0].f(ue6.M0(2131753798, null), rr3Var6.d, false);
                        iqbVar.setText(ue6.M0(2131753797, null));
                        wpbVarArr = wpbVarArr3;
                    }
                } else {
                    oedVar = oedVar2;
                    bp6VarArr3[0] = null;
                    wpbVarArr2[0] = null;
                    View view2 = new View(getParentActivity());
                    xtb.h(zsb.d7, null, view2);
                    linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                    wpbVarArr = wpbVarArr2;
                }
                if (i8 == this.videosRow) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < 4) {
                            if (tpbVarArr3[i19].b.h) {
                                arrayList = null;
                                r15 = 0;
                                break;
                            }
                            i19++;
                        } else {
                            r15 = 0;
                            arrayList = null;
                            bp6VarArr3[0].a(null, false);
                            wpbVarArr[0].e(null, false);
                            break;
                        }
                    }
                    if (rr3Var6.b[x] <= 2097152) {
                        wpbVarArr[r15].e(arrayList, r15);
                    }
                }
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                frameLayout2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
                linearLayout.addView(frameLayout2, rxe.o(-1, 52));
                TextView textView2 = new TextView(getParentActivity());
                textView2.setTextSize(1, 14.0f);
                int i20 = zsb.n5;
                xtb.X(textView2, i20, null);
                textView2.setGravity(17);
                textView2.setTypeface(gl.o());
                textView2.setText(ue6.M0(2131752562, null).toUpperCase());
                textView2.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
                frameLayout2.addView(textView2, rxe.e(-2, 36, 51));
                final oed oedVar3 = oedVar;
                textView2.setOnClickListener(new f91(oedVar3, (byte) 26));
                TextView textView3 = new TextView(getParentActivity());
                textView3.setTextSize(1, 14.0f);
                xtb.X(textView3, i20, null);
                textView3.setGravity(17);
                textView3.setTypeface(gl.o());
                textView3.setText(ue6.M0(2131745666, null).toUpperCase());
                textView3.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
                frameLayout2.addView(textView3, rxe.e(-2, 36, 53));
                final String str3 = str;
                final String str4 = str2;
                final int i21 = i8;
                final int i22 = i2;
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view3) {
                        DataAutoDownloadActivity.this.o0(tpbVarArr3, i22, bp6VarArr3, x, wpbVarArr, i21, str3, str4, oedVar3, view);
                    }
                });
                showDialog((yx0) oedVar3.a);
                return;
            }
            rr3 rr3Var7 = o;
            int i23 = i2;
            String str5 = str;
            String str6 = str2;
            int i24 = this.e;
            if (i24 != 3) {
                if (i24 == 0) {
                    rr3Var4.c(rr3Var3);
                } else if (i24 == 1) {
                    rr3Var4.c(rr3Var2);
                } else if (i24 == 2) {
                    rr3Var4.c(rr3Var);
                }
            }
            if (i8 == this.storiesRow) {
                rr3Var4.e = !z11;
            } else {
                int i25 = 0;
                while (true) {
                    if (i25 < rr3Var4.a.length) {
                        if ((rr3Var7.a[i25] & i23) != 0) {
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
                    int[] iArr = rr3Var4.a;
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
            SharedPreferences.Editor edit2 = fg7.s1(this.currentAccount).Y3.edit();
            edit2.putString(str5, rr3Var4.toString());
            this.e = 3;
            edit2.putInt(str6, 3);
            int i27 = this.currentAccount;
            if (i10 == 0) {
                sr3.q(i27).Q = this.e;
                z2 = true;
            } else {
                z2 = true;
                if (i10 == 1) {
                    sr3.q(i27).R = this.e;
                } else {
                    sr3.q(i27).S = this.e;
                }
            }
            edit2.commit();
            ws7Var.setChecked(z11 ^ z2);
            qb9 qb9Var = this.b;
            View G = qb9Var.G(view);
            if (G == null) {
                U = null;
            } else {
                U = qb9Var.U(G);
            }
            if (U != null) {
                this.a.t(U, i8);
            }
            sr3.q(this.currentAccount).g();
            this.J = true;
            m0();
        }
    }

    public final void q0(vra vraVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            rr3 rr3Var = (rr3) arrayList.get(i);
            if (rr3Var == this.E) {
                strArr[i] = ue6.M0(2131753818, null);
            } else if (rr3Var == this.F) {
                strArr[i] = ue6.M0(2131753814, null);
            } else if (rr3Var == this.G) {
                strArr[i] = ue6.M0(2131753819, null);
            } else {
                strArr[i] = ue6.M0(2131753825, null);
            }
        }
        vraVar.b(this.d, null, strArr);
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
