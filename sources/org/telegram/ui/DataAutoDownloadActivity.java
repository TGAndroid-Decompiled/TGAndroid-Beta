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
    public final ts3 E;
    public final ts3 F;
    public final ts3 G;
    public final ts3 H;
    public final ts3 I;
    public boolean J;
    public final String K;
    public final String L;
    public t82 a;
    private int autoDownloadRow;
    public ye9 b;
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
        ts3 ts3Var = us3.q(this.currentAccount).K;
        this.E = ts3Var;
        ts3 ts3Var2 = us3.q(this.currentAccount).L;
        this.F = ts3Var2;
        ts3 ts3Var3 = us3.q(this.currentAccount).M;
        this.G = ts3Var3;
        if (i == 0) {
            this.e = us3.q(this.currentAccount).Q;
            this.H = us3.q(this.currentAccount).N;
            this.I = ts3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = us3.q(i2).R;
            this.H = us3.q(this.currentAccount).O;
            this.I = ts3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = us3.q(i2).S;
        this.H = us3.q(this.currentAccount).P;
        this.I = ts3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.N6));
        hashSet.add(Integer.valueOf(jwb.M6));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.g6));
        hashSet.add(Integer.valueOf(jwb.e6));
        hashSet.add(Integer.valueOf(jwb.f6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(jh6.M0(2131753810, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(jh6.M0(2131753805, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(jh6.M0(2131753808, null));
        }
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 9));
        this.a = new t82(this, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ye9 ye9Var = new ye9(context, null);
        this.b = ye9Var;
        ye9Var.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((he3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new pa6(1, false));
        frameLayout.addView(this.b, b1f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new lv2(this, (byte) 13));
        return this.fragmentView;
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.b, 16, new Class[]{yk5.class, cw7.class, eva.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.O6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.P6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.Q6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.R6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.S6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.T6));
        arrayList.add(new jxb(this.b, 0, new Class[]{cw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.M6));
        arrayList.add(new jxb(this.b, 0, new Class[]{cw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.N6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void o0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ts3 ts3Var = this.E;
        arrayList.add(ts3Var);
        ts3 ts3Var2 = this.F;
        arrayList.add(ts3Var2);
        ts3 ts3Var3 = this.G;
        arrayList.add(ts3Var3);
        ts3 ts3Var4 = this.H;
        if (!ts3Var4.a(ts3Var) && !ts3Var4.a(ts3Var2) && !ts3Var4.a(ts3Var3)) {
            arrayList.add(ts3Var4);
        }
        Collections.sort(arrayList, new j23((byte) 2));
        int i = this.e;
        if (i != 0 && (i != 3 || !ts3Var4.a(ts3Var))) {
            int i2 = this.e;
            if (i2 != 1 && (i2 != 3 || !ts3Var4.a(ts3Var2))) {
                int i3 = this.e;
                if (i3 != 2 && (i3 != 3 || !ts3Var4.a(ts3Var3))) {
                    this.d = arrayList.indexOf(ts3Var4);
                } else {
                    this.d = arrayList.indexOf(ts3Var3);
                }
            } else {
                this.d = arrayList.indexOf(ts3Var2);
            }
        } else {
            this.d = arrayList.indexOf(ts3Var);
        }
        ye9 ye9Var = this.b;
        if (ye9Var != null) {
            zf9 L = ye9Var.L(this.usageProgressRow);
            if (L != null) {
                View view = L.a;
                if (view instanceof eva) {
                    s0((eva) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        o0();
        t0();
        return true;
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.J) {
            us3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.a;
        if (t82Var != null) {
            t82Var.f();
        }
    }

    public final void p0(ctb ctbVar, ctb[] ctbVarArr, int i, sr6[] sr6VarArr, ftb[] ftbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            ctbVar.setChecked(!ctbVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 < ctbVarArr.length) {
                    if (ctbVarArr[i2].b.h) {
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
            if (i == this.videosRow && sr6VarArr[0].isEnabled() != z) {
                ArrayList arrayList = new ArrayList();
                sr6VarArr[0].a(arrayList, z);
                if (sr6VarArr[0].getSize() > 2097152) {
                    ftbVarArr[0].e(arrayList, z);
                }
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[0] = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSetArr[0] = animatorSet2;
                animatorSet2.playTogether(arrayList);
                animatorSetArr[0].addListener(new ni2(animatorSetArr, (byte) 5));
                animatorSetArr[0].setDuration(150L);
                animatorSetArr[0].start();
            }
        }
    }

    public final void q0(ctb[] ctbVarArr, int i, sr6[] sr6VarArr, int i2, ftb[] ftbVarArr, int i3, String str, String str2, xhd xhdVar, View view) {
        int i4 = this.e;
        ts3 ts3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                ts3Var.c(this.E);
            } else if (i4 == 1) {
                ts3Var.c(this.F);
            } else if (i4 == 2) {
                ts3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (ctbVarArr[i5].b.h) {
                int[] iArr = ts3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = ts3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        sr6 sr6Var = sr6VarArr[0];
        if (sr6Var != null) {
            sr6Var.getSize();
            ts3Var.b[i2] = (int) sr6VarArr[0].getSize();
        }
        ftb ftbVar = ftbVarArr[0];
        if (ftbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = ftbVar.e;
            if (i3 == i6) {
                ts3Var.c = r9.h;
            } else {
                ts3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = li7.s1(this.currentAccount).a4.edit();
        edit.putString(str, ts3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            us3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            us3.q(i7).R = this.e;
        } else {
            us3.q(i7).S = this.e;
        }
        edit.commit();
        ((vy0) xhdVar.a).w0.run();
        zf9 H = this.b.H(view);
        if (H != null) {
            this.h = true;
            this.a.t(H, i3);
            this.h = false;
        }
        us3.q(this.currentAccount).g();
        this.J = true;
        o0();
    }

    public final void r0(float f, int i, final View view) {
        int i2;
        ts3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        zf9 U;
        xhd xhdVar;
        final ftb[] ftbVarArr;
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
        ts3 ts3Var = this.G;
        ts3 ts3Var2 = this.F;
        ts3 ts3Var3 = this.E;
        int i10 = this.f;
        ts3 ts3Var4 = this.H;
        ewb ewbVar = null;
        if (i8 == i9) {
            int i11 = this.e;
            if (i11 != 3) {
                if (i11 == 0) {
                    ts3Var4.c(ts3Var3);
                } else if (i11 == 1) {
                    ts3Var4.c(ts3Var2);
                } else if (i11 == 2) {
                    ts3Var4.c(ts3Var);
                }
            }
            ftb ftbVar = (ftb) view;
            boolean z8 = ftbVar.e.h;
            if (!z8 && ts3Var4.g) {
                System.arraycopy(this.I.a, 0, ts3Var4.a, 0, 4);
            } else {
                ts3Var4.g = !ts3Var4.g;
            }
            if (ts3Var4.g) {
                i6 = jwb.f6;
            } else {
                i6 = jwb.e6;
            }
            view.setTag(Integer.valueOf(i6));
            boolean z9 = !z8;
            if (ts3Var4.g) {
                i7 = jwb.f6;
            } else {
                i7 = jwb.e6;
            }
            ftbVar.b(jwb.x0(null, i7, false), z9);
            t0();
            boolean z10 = ts3Var4.g;
            t82 t82Var = this.a;
            int i12 = (this.n ? 1 : 0) + 1;
            if (z10) {
                t82Var.p(i12, 9);
            } else {
                t82Var.q(i12, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = li7.s1(this.currentAccount).a4.edit();
            edit.putString(this.K, ts3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i13 = this.currentAccount;
            if (i10 == 0) {
                us3.q(i13).Q = this.e;
            } else if (i10 == 1) {
                us3.q(i13).R = this.e;
            } else {
                us3.q(i13).S = this.e;
            }
            edit.commit();
            ftbVar.setChecked(z9);
            us3.q(this.currentAccount).g();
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
            final int x = us3.x(i2);
            int i14 = this.currentAccount;
            if (i10 == 0) {
                o = us3.q(i14).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i10 == 1) {
                o = us3.q(i14).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = us3.q(i14).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            cw7 cw7Var = (cw7) view;
            boolean z11 = cw7Var.e.h;
            if (i8 != this.storiesRow && ((!jh6.a0 || f > am.M(76.0f)) && (jh6.a0 || f < view.getMeasuredWidth() - am.M(76.0f)))) {
                if (getParentActivity() == null) {
                    return;
                }
                xhd xhdVar2 = new xhd(getParentActivity(), null);
                vy0 vy0Var = (vy0) xhdVar2.a;
                vy0Var.t0 = false;
                vy0Var.u0 = false;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ((vy0) xhdVar2.a).N = linearLayout;
                yk5 yk5Var = new yk5(getParentActivity(), jwb.n5, 21, 15, false, null);
                if (i8 == this.photosRow) {
                    yk5Var.setText(jh6.M0(2131753801, null));
                } else if (i8 == this.videosRow) {
                    yk5Var.setText(jh6.M0(2131753790, null));
                } else {
                    yk5Var.setText(jh6.M0(2131753822, null));
                }
                linearLayout.addView(yk5Var, b1f.c(-2.0f, -1));
                sr6[] sr6VarArr = new sr6[1];
                ftb[] ftbVarArr2 = new ftb[1];
                AnimatorSet[] animatorSetArr = new AnimatorSet[1];
                int i15 = 4;
                ctb[] ctbVarArr = new ctb[4];
                int i16 = 0;
                while (i16 < i15) {
                    Activity parentActivity = getParentActivity();
                    ?? frameLayout = new FrameLayout(parentActivity);
                    boolean z12 = jh6.a0;
                    TextView textView = new TextView(parentActivity);
                    frameLayout.a = textView;
                    hxb.X(textView, jwb.j5, ewbVar);
                    zr8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    if (jh6.a0) {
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
                    frameLayout.addView(textView, b1f.d(-1, -1.0f, i17, f2, 0.0f, f3, 0.0f));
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
                    frameLayout.addView(checkBoxSquare, b1f.d(18, 18.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                    ctbVarArr[i16] = frameLayout;
                    if (i16 == 0) {
                        String M0 = jh6.M0(2131753762, null);
                        if ((o.a[0] & i2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        frameLayout.a(M0, z7, true);
                    } else if (i16 == 1) {
                        String M02 = jh6.M0(2131753760, null);
                        if ((o.a[1] & i2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        frameLayout.a(M02, z6, true);
                    } else if (i16 == 2) {
                        String M03 = jh6.M0(2131753761, null);
                        if ((o.a[2] & i2) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        frameLayout.a(M03, z5, true);
                    } else {
                        String M04 = jh6.M0(2131753763, null);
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
                    ctbVarArr[i16].setBackgroundDrawable(jwb.M0(false));
                    a6d a6dVar = ctbVarArr[i16];
                    ts3 ts3Var5 = o;
                    sr6[] sr6VarArr2 = sr6VarArr;
                    int i18 = i8;
                    ctb[] ctbVarArr2 = ctbVarArr;
                    s83 s83Var = new s83(this, (ctb) frameLayout, ctbVarArr2, i18, sr6VarArr2, ftbVarArr2, animatorSetArr);
                    i8 = i18;
                    a6dVar.setOnClickListener(s83Var);
                    linearLayout.addView(ctbVarArr2[i16], b1f.c(50.0f, -1));
                    i16++;
                    sr6VarArr = sr6VarArr2;
                    ctbVarArr = ctbVarArr2;
                    i15 = 4;
                    ewbVar = null;
                    animatorSetArr = animatorSetArr;
                    o = ts3Var5;
                }
                ts3 ts3Var6 = o;
                final ctb[] ctbVarArr3 = ctbVarArr;
                AnimatorSet[] animatorSetArr2 = animatorSetArr;
                final sr6[] sr6VarArr3 = sr6VarArr;
                if (i8 != this.photosRow) {
                    rtb rtbVar = new rtb(getParentActivity());
                    u83 u83Var = new u83(this, getParentActivity(), i8, rtbVar, ftbVarArr2, animatorSetArr2);
                    ftb[] ftbVarArr3 = ftbVarArr2;
                    sr6VarArr3[0] = u83Var;
                    u83Var.setSize(ts3Var6.b[x]);
                    linearLayout.addView(sr6VarArr3[0], b1f.o(-1, 50));
                    View ftbVar2 = new ftb(21, null, getParentActivity(), true);
                    ftbVarArr3[0] = ftbVar2;
                    linearLayout.addView(ftbVar2, b1f.o(-1, 48));
                    ftbVarArr3[0].setOnClickListener(new u81(ftbVarArr3, (byte) 26));
                    hxb.h(jwb.a7, null, rtbVar);
                    linearLayout.addView(rtbVar, b1f.o(-1, -2));
                    i8 = i;
                    if (i8 == this.videosRow) {
                        sr6VarArr3[0].setText(jh6.M0(2131753817, null));
                        ftbVarArr3[0].f(jh6.M0(2131753797, null), ts3Var6.c, false);
                        xhdVar = xhdVar2;
                        rtbVar.setText(jh6.a0("AutoDownloadPreloadVideoInfo", null, 2131753796, am.j0(ts3Var6.b[x], false, false)));
                        ftbVarArr = ftbVarArr3;
                    } else {
                        xhdVar = xhdVar2;
                        sr6VarArr3[0].setText(jh6.M0(2131753818, null));
                        ftbVarArr3[0].f(jh6.M0(2131753799, null), ts3Var6.d, false);
                        rtbVar.setText(jh6.M0(2131753798, null));
                        ftbVarArr = ftbVarArr3;
                    }
                } else {
                    xhdVar = xhdVar2;
                    sr6VarArr3[0] = null;
                    ftbVarArr2[0] = null;
                    View view2 = new View(getParentActivity());
                    hxb.h(jwb.d7, null, view2);
                    linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                    ftbVarArr = ftbVarArr2;
                }
                if (i8 == this.videosRow) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < 4) {
                            if (ctbVarArr3[i19].b.h) {
                                arrayList = null;
                                r15 = 0;
                                break;
                            }
                            i19++;
                        } else {
                            r15 = 0;
                            arrayList = null;
                            sr6VarArr3[0].a(null, false);
                            ftbVarArr[0].e(null, false);
                            break;
                        }
                    }
                    if (ts3Var6.b[x] <= 2097152) {
                        ftbVarArr[r15].e(arrayList, r15);
                    }
                }
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                frameLayout2.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
                linearLayout.addView(frameLayout2, b1f.o(-1, 52));
                TextView textView2 = new TextView(getParentActivity());
                textView2.setTextSize(1, 14.0f);
                int i20 = jwb.n5;
                hxb.X(textView2, i20, null);
                textView2.setGravity(17);
                textView2.setTypeface(am.o());
                textView2.setText(jh6.M0(2131752564, null).toUpperCase());
                textView2.setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
                frameLayout2.addView(textView2, b1f.e(-2, 36, 51));
                final xhd xhdVar3 = xhdVar;
                textView2.setOnClickListener(new u81(xhdVar3, (byte) 27));
                TextView textView3 = new TextView(getParentActivity());
                textView3.setTextSize(1, 14.0f);
                hxb.X(textView3, i20, null);
                textView3.setGravity(17);
                textView3.setTypeface(am.o());
                textView3.setText(jh6.M0(2131745602, null).toUpperCase());
                textView3.setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
                frameLayout2.addView(textView3, b1f.e(-2, 36, 53));
                final String str3 = str;
                final String str4 = str2;
                final int i21 = i8;
                final int i22 = i2;
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view3) {
                        DataAutoDownloadActivity.this.q0(ctbVarArr3, i22, sr6VarArr3, x, ftbVarArr, i21, str3, str4, xhdVar3, view);
                    }
                });
                showDialog((vy0) xhdVar3.a);
                return;
            }
            ts3 ts3Var7 = o;
            int i23 = i2;
            String str5 = str;
            String str6 = str2;
            int i24 = this.e;
            if (i24 != 3) {
                if (i24 == 0) {
                    ts3Var4.c(ts3Var3);
                } else if (i24 == 1) {
                    ts3Var4.c(ts3Var2);
                } else if (i24 == 2) {
                    ts3Var4.c(ts3Var);
                }
            }
            if (i8 == this.storiesRow) {
                ts3Var4.e = !z11;
            } else {
                int i25 = 0;
                while (true) {
                    if (i25 < ts3Var4.a.length) {
                        if ((ts3Var7.a[i25] & i23) != 0) {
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
                    int[] iArr = ts3Var4.a;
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
            SharedPreferences.Editor edit2 = li7.s1(this.currentAccount).a4.edit();
            edit2.putString(str5, ts3Var4.toString());
            this.e = 3;
            edit2.putInt(str6, 3);
            int i27 = this.currentAccount;
            if (i10 == 0) {
                us3.q(i27).Q = this.e;
                z2 = true;
            } else {
                z2 = true;
                if (i10 == 1) {
                    us3.q(i27).R = this.e;
                } else {
                    us3.q(i27).S = this.e;
                }
            }
            edit2.commit();
            cw7Var.setChecked(z11 ^ z2);
            ye9 ye9Var = this.b;
            View G = ye9Var.G(view);
            if (G == null) {
                U = null;
            } else {
                U = ye9Var.U(G);
            }
            if (U != null) {
                this.a.t(U, i8);
            }
            us3.q(this.currentAccount).g();
            this.J = true;
            o0();
        }
    }

    public final void s0(eva evaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            ts3 ts3Var = (ts3) arrayList.get(i);
            if (ts3Var == this.E) {
                strArr[i] = jh6.M0(2131753819, null);
            } else if (ts3Var == this.F) {
                strArr[i] = jh6.M0(2131753815, null);
            } else if (ts3Var == this.G) {
                strArr[i] = jh6.M0(2131753820, null);
            } else {
                strArr[i] = jh6.M0(2131753826, null);
            }
        }
        evaVar.b(this.d, null, strArr);
    }

    public final void t0() {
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
