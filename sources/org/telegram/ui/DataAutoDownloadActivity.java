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
    public final hx3 H;
    public final hx3 I;
    public final hx3 J;
    public final hx3 K;
    public final hx3 L;
    public boolean M;
    public final String N;
    public final String O;
    public ta2 a;
    private int autoDownloadRow;
    public uo9 b;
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
        hx3 hx3Var = ix3.q(this.currentAccount).N;
        this.H = hx3Var;
        hx3 hx3Var2 = ix3.q(this.currentAccount).O;
        this.I = hx3Var2;
        hx3 hx3Var3 = ix3.q(this.currentAccount).P;
        this.J = hx3Var3;
        if (i == 0) {
            this.e = ix3.q(this.currentAccount).T;
            this.K = ix3.q(this.currentAccount).Q;
            this.L = hx3Var2;
            this.N = "mobilePreset";
            this.O = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = ix3.q(i2).U;
            this.K = ix3.q(this.currentAccount).R;
            this.L = hx3Var3;
            this.N = "wifiPreset";
            this.O = "currentWifiPreset";
            return;
        }
        this.e = ix3.q(i2).V;
        this.K = ix3.q(this.currentAccount).S;
        this.L = hx3Var;
        this.N = "roamingPreset";
        this.O = "currentRoamingPreset";
    }

    public final void A0() {
        this.autoDownloadRow = 0;
        this.y = 2;
        this.n = true;
        if (this.K.g) {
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
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.H6));
        hashSet.add(Integer.valueOf(l8c.G6));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.a6));
        hashSet.add(Integer.valueOf(l8c.Y5));
        hashSet.add(Integer.valueOf(l8c.Z5));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(xo6.M0(2131753778, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(xo6.M0(2131753773, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(xo6.M0(2131753776, null));
        }
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 9));
        this.a = new ta2(this, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        uo9 uo9Var = new uo9(context, null);
        this.b = uo9Var;
        uo9Var.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((th3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new di6(1, false));
        frameLayout.addView(this.b, mgf.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new wq2(this, (byte) 14));
        return this.fragmentView;
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.b, 16, new Class[]{xr5.class, u48.class, l6b.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.I6));
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.J6));
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.K6));
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.L6));
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.M6));
        arrayList.add(new p9c(this.b, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.N6));
        arrayList.add(new p9c(this.b, 0, new Class[]{u48.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.G6));
        arrayList.add(new p9c(this.b, 0, new Class[]{u48.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.H6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        u0();
        A0();
        return true;
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.M) {
            ix3.q(this.currentAccount).w(this.f);
            this.M = false;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ta2 ta2Var = this.a;
        if (ta2Var != null) {
            ta2Var.f();
        }
    }

    public final void u0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        hx3 hx3Var = this.H;
        arrayList.add(hx3Var);
        hx3 hx3Var2 = this.I;
        arrayList.add(hx3Var2);
        hx3 hx3Var3 = this.J;
        arrayList.add(hx3Var3);
        hx3 hx3Var4 = this.K;
        if (!hx3Var4.a(hx3Var) && !hx3Var4.a(hx3Var2) && !hx3Var4.a(hx3Var3)) {
            arrayList.add(hx3Var4);
        }
        Collections.sort(arrayList, new d53((byte) 2));
        int i = this.e;
        if (i != 0 && (i != 3 || !hx3Var4.a(hx3Var))) {
            int i2 = this.e;
            if (i2 != 1 && (i2 != 3 || !hx3Var4.a(hx3Var2))) {
                int i3 = this.e;
                if (i3 != 2 && (i3 != 3 || !hx3Var4.a(hx3Var3))) {
                    this.d = arrayList.indexOf(hx3Var4);
                } else {
                    this.d = arrayList.indexOf(hx3Var3);
                }
            } else {
                this.d = arrayList.indexOf(hx3Var2);
            }
        } else {
            this.d = arrayList.indexOf(hx3Var);
        }
        uo9 uo9Var = this.b;
        if (uo9Var != null) {
            vp9 N = uo9Var.N(this.usageProgressRow);
            if (N != null) {
                View view = N.a;
                if (view instanceof l6b) {
                    z0((l6b) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0(d5c d5cVar, d5c[] d5cVarArr, int i, xz6[] xz6VarArr, g5c[] g5cVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            d5cVar.setChecked(!d5cVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 < d5cVarArr.length) {
                    if (d5cVarArr[i2].b.h) {
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
            if (i == this.videosRow && xz6VarArr[0].isEnabled() != z) {
                ArrayList arrayList = new ArrayList();
                xz6VarArr[0].a(arrayList, z);
                if (xz6VarArr[0].getSize() > 2097152) {
                    g5cVarArr[0].e(arrayList, z);
                }
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[0] = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSetArr[0] = animatorSet2;
                animatorSet2.playTogether(arrayList);
                animatorSetArr[0].addListener(new zi2(animatorSetArr, (byte) 8));
                animatorSetArr[0].setDuration(150L);
                animatorSetArr[0].start();
            }
        }
    }

    public final void x0(d5c[] d5cVarArr, int i, xz6[] xz6VarArr, int i2, g5c[] g5cVarArr, int i3, String str, String str2, fxd fxdVar, View view) {
        int i4 = this.e;
        hx3 hx3Var = this.K;
        if (i4 != 3) {
            if (i4 == 0) {
                hx3Var.c(this.H);
            } else if (i4 == 1) {
                hx3Var.c(this.I);
            } else if (i4 == 2) {
                hx3Var.c(this.J);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (d5cVarArr[i5].b.h) {
                int[] iArr = hx3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = hx3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        xz6 xz6Var = xz6VarArr[0];
        if (xz6Var != null) {
            xz6Var.getSize();
            hx3Var.b[i2] = (int) xz6VarArr[0].getSize();
        }
        g5c g5cVar = g5cVarArr[0];
        if (g5cVar != null) {
            int i6 = this.videosRow;
            Switch r9 = g5cVar.e;
            if (i3 == i6) {
                hx3Var.c = r9.h;
            } else {
                hx3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = pq7.v1(this.currentAccount).d4.edit();
        edit.putString(str, hx3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            ix3.q(i7).T = this.e;
        } else if (i8 == 1) {
            ix3.q(i7).U = this.e;
        } else {
            ix3.q(i7).V = this.e;
        }
        edit.commit();
        ((i01) fxdVar.b).z0.run();
        vp9 J = this.b.J(view);
        if (J != null) {
            this.h = true;
            this.a.t(J, i3);
            this.h = false;
        }
        ix3.q(this.currentAccount).g();
        this.M = true;
        u0();
    }

    public final void y0(float f, int i, final View view) {
        int i2;
        hx3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        vp9 W;
        final g5c[] g5cVarArr;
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
        hx3 hx3Var = this.J;
        hx3 hx3Var2 = this.I;
        hx3 hx3Var3 = this.H;
        int i10 = this.f;
        hx3 hx3Var4 = this.K;
        h8c h8cVar = null;
        if (i8 == i9) {
            int i11 = this.e;
            if (i11 != 3) {
                if (i11 == 0) {
                    hx3Var4.c(hx3Var3);
                } else if (i11 == 1) {
                    hx3Var4.c(hx3Var2);
                } else if (i11 == 2) {
                    hx3Var4.c(hx3Var);
                }
            }
            g5c g5cVar = (g5c) view;
            boolean z8 = g5cVar.e.h;
            if (!z8 && hx3Var4.g) {
                System.arraycopy(this.L.a, 0, hx3Var4.a, 0, 4);
            } else {
                hx3Var4.g = !hx3Var4.g;
            }
            if (hx3Var4.g) {
                i6 = l8c.Z5;
            } else {
                i6 = l8c.Y5;
            }
            view.setTag(Integer.valueOf(i6));
            boolean z9 = !z8;
            if (hx3Var4.g) {
                i7 = l8c.Z5;
            } else {
                i7 = l8c.Y5;
            }
            g5cVar.b(l8c.v0(null, i7, false), z9);
            A0();
            boolean z10 = hx3Var4.g;
            ta2 ta2Var = this.a;
            int i12 = (this.n ? 1 : 0) + 1;
            if (z10) {
                ta2Var.p(i12, 9);
            } else {
                ta2Var.q(i12, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = pq7.v1(this.currentAccount).d4.edit();
            edit.putString(this.N, hx3Var4.toString());
            this.e = 3;
            edit.putInt(this.O, 3);
            int i13 = this.currentAccount;
            if (i10 == 0) {
                ix3.q(i13).T = this.e;
            } else if (i10 == 1) {
                ix3.q(i13).U = this.e;
            } else {
                ix3.q(i13).V = this.e;
            }
            edit.commit();
            g5cVar.setChecked(z9);
            ix3.q(this.currentAccount).g();
            this.M = true;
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
            final int x = ix3.x(i2);
            int i14 = this.currentAccount;
            if (i10 == 0) {
                o = ix3.q(i14).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i10 == 1) {
                o = ix3.q(i14).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = ix3.q(i14).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            u48 u48Var = (u48) view;
            boolean z11 = u48Var.e.h;
            if (i8 != this.storiesRow && ((!xo6.a0 || f > cn.M(76.0f)) && (xo6.a0 || f < view.getMeasuredWidth() - cn.M(76.0f)))) {
                if (getParentActivity() == null) {
                    return;
                }
                final fxd fxdVar = new fxd(getParentActivity(), (h8c) null);
                Object obj = fxdVar.b;
                i01 i01Var = (i01) obj;
                i01Var.w0 = false;
                i01Var.x0 = false;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ((i01) obj).Q = linearLayout;
                xr5 xr5Var = new xr5(getParentActivity(), l8c.h5, 21, 15, false, null);
                if (i8 == this.photosRow) {
                    xr5Var.setText(xo6.M0(2131753769, null));
                } else if (i8 == this.videosRow) {
                    xr5Var.setText(xo6.M0(2131753758, null));
                } else {
                    xr5Var.setText(xo6.M0(2131753790, null));
                }
                linearLayout.addView(xr5Var, mgf.c(-2.0f, -1));
                xz6[] xz6VarArr = new xz6[1];
                g5c[] g5cVarArr2 = new g5c[1];
                AnimatorSet[] animatorSetArr = new AnimatorSet[1];
                int i15 = 4;
                d5c[] d5cVarArr = new d5c[4];
                int i16 = 0;
                while (i16 < i15) {
                    Activity parentActivity = getParentActivity();
                    ?? frameLayout = new FrameLayout(parentActivity);
                    boolean z12 = xo6.a0;
                    TextView textView = new TextView(parentActivity);
                    frameLayout.a = textView;
                    xz6[] xz6VarArr2 = xz6VarArr;
                    n9c.X(textView, l8c.d5, h8cVar);
                    j19.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    if (xo6.a0) {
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
                    frameLayout.addView(textView, mgf.d(-1, -1.0f, i17, f2, 0.0f, f3, 0.0f));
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
                    frameLayout.addView(checkBoxSquare, mgf.d(18, 18.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                    d5cVarArr[i16] = frameLayout;
                    if (i16 == 0) {
                        String M0 = xo6.M0(2131753730, null);
                        if ((o.a[0] & i2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        frameLayout.a(M0, z7, true);
                    } else if (i16 == 1) {
                        String M02 = xo6.M0(2131753728, null);
                        if ((o.a[1] & i2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        frameLayout.a(M02, z6, true);
                    } else if (i16 == 2) {
                        String M03 = xo6.M0(2131753729, null);
                        if ((o.a[2] & i2) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        frameLayout.a(M03, z5, true);
                    } else {
                        String M04 = xo6.M0(2131753731, null);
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
                    d5cVarArr[i16].setBackgroundDrawable(l8c.L0(false));
                    a42 a42Var = d5cVarArr[i16];
                    hx3 hx3Var5 = o;
                    int i18 = i8;
                    d5c[] d5cVarArr2 = d5cVarArr;
                    qb3 qb3Var = new qb3(this, (d5c) frameLayout, d5cVarArr2, i18, xz6VarArr2, g5cVarArr2, animatorSetArr);
                    i8 = i18;
                    a42Var.setOnClickListener(qb3Var);
                    linearLayout.addView(d5cVarArr2[i16], mgf.c(50.0f, -1));
                    i16++;
                    o = hx3Var5;
                    d5cVarArr = d5cVarArr2;
                    xz6VarArr = xz6VarArr2;
                    i15 = 4;
                    h8cVar = null;
                }
                hx3 hx3Var6 = o;
                final xz6[] xz6VarArr3 = xz6VarArr;
                final d5c[] d5cVarArr3 = d5cVarArr;
                if (i8 != this.photosRow) {
                    s5c s5cVar = new s5c(getParentActivity());
                    sb3 sb3Var = new sb3(this, getParentActivity(), i8, s5cVar, g5cVarArr2, animatorSetArr);
                    g5c[] g5cVarArr3 = g5cVarArr2;
                    xz6VarArr3[0] = sb3Var;
                    sb3Var.setSize(hx3Var6.b[x]);
                    linearLayout.addView(xz6VarArr3[0], mgf.o(-1, 50));
                    View g5cVar2 = new g5c(21, null, getParentActivity(), true);
                    g5cVarArr3[0] = g5cVar2;
                    linearLayout.addView(g5cVar2, mgf.o(-1, 48));
                    g5cVarArr3[0].setOnClickListener(new z91(g5cVarArr3, (byte) 27));
                    n9c.h(l8c.U6, null, s5cVar);
                    linearLayout.addView(s5cVar, mgf.o(-1, -2));
                    i8 = i;
                    if (i8 == this.videosRow) {
                        xz6VarArr3[0].setText(xo6.M0(2131753785, null));
                        g5cVarArr3[0].f(xo6.M0(2131753765, null), hx3Var6.c, false);
                        s5cVar.setText(xo6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, cn.j0(hx3Var6.b[x], false, false)));
                        hx3Var6 = hx3Var6;
                        g5cVarArr = g5cVarArr3;
                    } else {
                        xz6VarArr3[0].setText(xo6.M0(2131753786, null));
                        g5cVarArr3[0].f(xo6.M0(2131753767, null), hx3Var6.d, false);
                        s5cVar.setText(xo6.M0(2131753766, null));
                        g5cVarArr = g5cVarArr3;
                    }
                } else {
                    xz6VarArr3[0] = null;
                    g5cVarArr2[0] = null;
                    View view2 = new View(getParentActivity());
                    n9c.h(l8c.X6, null, view2);
                    linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                    g5cVarArr = g5cVarArr2;
                }
                if (i8 == this.videosRow) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < 4) {
                            if (d5cVarArr3[i19].b.h) {
                                arrayList = null;
                                r12 = 0;
                                break;
                            }
                            i19++;
                        } else {
                            r12 = 0;
                            arrayList = null;
                            xz6VarArr3[0].a(null, false);
                            g5cVarArr[0].e(null, false);
                            break;
                        }
                    }
                    if (hx3Var6.b[x] <= 2097152) {
                        g5cVarArr[r12].e(arrayList, r12);
                    }
                }
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                frameLayout2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                linearLayout.addView(frameLayout2, mgf.o(-1, 52));
                TextView textView2 = new TextView(getParentActivity());
                textView2.setTextSize(1, 14.0f);
                int i20 = l8c.h5;
                n9c.X(textView2, i20, null);
                textView2.setGravity(17);
                textView2.setTypeface(cn.o());
                textView2.setText(xo6.M0(2131752532, null).toUpperCase());
                textView2.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
                frameLayout2.addView(textView2, mgf.e(-2, 36, 51));
                textView2.setOnClickListener(new z91(fxdVar, (byte) 28));
                TextView textView3 = new TextView(getParentActivity());
                textView3.setTextSize(1, 14.0f);
                n9c.X(textView3, i20, null);
                textView3.setGravity(17);
                textView3.setTypeface(cn.o());
                textView3.setText(xo6.M0(2131745505, null).toUpperCase());
                textView3.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
                frameLayout2.addView(textView3, mgf.e(-2, 36, 53));
                final int i21 = i8;
                final int i22 = i2;
                final String str3 = str;
                final String str4 = str2;
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view3) {
                        DataAutoDownloadActivity.this.x0(d5cVarArr3, i22, xz6VarArr3, x, g5cVarArr, i21, str3, str4, fxdVar, view);
                    }
                });
                showDialog((i01) obj);
                return;
            }
            hx3 hx3Var7 = o;
            int i23 = i2;
            String str5 = str;
            String str6 = str2;
            int i24 = this.e;
            if (i24 != 3) {
                if (i24 == 0) {
                    hx3Var4.c(hx3Var3);
                } else if (i24 == 1) {
                    hx3Var4.c(hx3Var2);
                } else if (i24 == 2) {
                    hx3Var4.c(hx3Var);
                }
            }
            if (i8 == this.storiesRow) {
                hx3Var4.e = !z11;
            } else {
                int i25 = 0;
                while (true) {
                    if (i25 < hx3Var4.a.length) {
                        if ((hx3Var7.a[i25] & i23) != 0) {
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
                    int[] iArr = hx3Var4.a;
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
            SharedPreferences.Editor edit2 = pq7.v1(this.currentAccount).d4.edit();
            edit2.putString(str5, hx3Var4.toString());
            this.e = 3;
            edit2.putInt(str6, 3);
            int i27 = this.currentAccount;
            if (i10 == 0) {
                ix3.q(i27).T = this.e;
                z2 = true;
            } else {
                z2 = true;
                if (i10 == 1) {
                    ix3.q(i27).U = this.e;
                } else {
                    ix3.q(i27).V = this.e;
                }
            }
            edit2.commit();
            u48Var.setChecked(z11 ^ z2);
            uo9 uo9Var = this.b;
            View I = uo9Var.I(view);
            if (I == null) {
                W = null;
            } else {
                W = uo9Var.W(I);
            }
            if (W != null) {
                this.a.t(W, i8);
            }
            ix3.q(this.currentAccount).g();
            this.M = true;
            u0();
        }
    }

    public final void z0(l6b l6bVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            hx3 hx3Var = (hx3) arrayList.get(i);
            if (hx3Var == this.H) {
                strArr[i] = xo6.M0(2131753787, null);
            } else if (hx3Var == this.I) {
                strArr[i] = xo6.M0(2131753783, null);
            } else if (hx3Var == this.J) {
                strArr[i] = xo6.M0(2131753788, null);
            } else {
                strArr[i] = xo6.M0(2131753794, null);
            }
        }
        l6bVar.b(this.d, null, strArr);
    }
}
