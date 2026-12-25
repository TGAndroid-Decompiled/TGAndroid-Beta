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
    public final fx3 H;
    public final fx3 I;
    public final fx3 J;
    public final fx3 K;
    public final fx3 L;
    public boolean M;
    public final String N;
    public final String O;
    public ra2 a;
    private int autoDownloadRow;
    public un9 b;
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
        fx3 fx3Var = gx3.q(this.currentAccount).N;
        this.H = fx3Var;
        fx3 fx3Var2 = gx3.q(this.currentAccount).O;
        this.I = fx3Var2;
        fx3 fx3Var3 = gx3.q(this.currentAccount).P;
        this.J = fx3Var3;
        if (i == 0) {
            this.e = gx3.q(this.currentAccount).T;
            this.K = gx3.q(this.currentAccount).Q;
            this.L = fx3Var2;
            this.N = "mobilePreset";
            this.O = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = gx3.q(i2).U;
            this.K = gx3.q(this.currentAccount).R;
            this.L = fx3Var3;
            this.N = "wifiPreset";
            this.O = "currentWifiPreset";
            return;
        }
        this.e = gx3.q(i2).V;
        this.K = gx3.q(this.currentAccount).S;
        this.L = fx3Var;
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
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.H6));
        hashSet.add(Integer.valueOf(d7c.G6));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.a6));
        hashSet.add(Integer.valueOf(d7c.Y5));
        hashSet.add(Integer.valueOf(d7c.Z5));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(uo6.M0(2131753778, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(uo6.M0(2131753773, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(uo6.M0(2131753776, null));
        }
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 9));
        this.a = new ra2(this, context, (byte) 1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((rh3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new bi6(1, false));
        frameLayout.addView(this.b, eff.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new uq2(this, (byte) 14));
        return this.fragmentView;
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.b, 16, new Class[]{tr5.class, g48.class, m5b.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.I6));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.J6));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.K6));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.L6));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.M6));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.N6));
        arrayList.add(new h8c(this.b, 0, new Class[]{g48.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.G6));
        arrayList.add(new h8c(this.b, 0, new Class[]{g48.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.H6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        v0();
        A0();
        return true;
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.M) {
            gx3.q(this.currentAccount).w(this.f);
            this.M = false;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ra2 ra2Var = this.a;
        if (ra2Var != null) {
            ra2Var.f();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        fx3 fx3Var = this.H;
        arrayList.add(fx3Var);
        fx3 fx3Var2 = this.I;
        arrayList.add(fx3Var2);
        fx3 fx3Var3 = this.J;
        arrayList.add(fx3Var3);
        fx3 fx3Var4 = this.K;
        if (!fx3Var4.a(fx3Var) && !fx3Var4.a(fx3Var2) && !fx3Var4.a(fx3Var3)) {
            arrayList.add(fx3Var4);
        }
        Collections.sort(arrayList, new b53((byte) 2));
        int i = this.e;
        if (i != 0 && (i != 3 || !fx3Var4.a(fx3Var))) {
            int i2 = this.e;
            if (i2 != 1 && (i2 != 3 || !fx3Var4.a(fx3Var2))) {
                int i3 = this.e;
                if (i3 != 2 && (i3 != 3 || !fx3Var4.a(fx3Var3))) {
                    this.d = arrayList.indexOf(fx3Var4);
                } else {
                    this.d = arrayList.indexOf(fx3Var3);
                }
            } else {
                this.d = arrayList.indexOf(fx3Var2);
            }
        } else {
            this.d = arrayList.indexOf(fx3Var);
        }
        un9 un9Var = this.b;
        if (un9Var != null) {
            vo9 N = un9Var.N(this.usageProgressRow);
            if (N != null) {
                View view = N.a;
                if (view instanceof m5b) {
                    z0((m5b) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void w0(x3c x3cVar, x3c[] x3cVarArr, int i, iz6[] iz6VarArr, a4c[] a4cVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            x3cVar.setChecked(!x3cVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 < x3cVarArr.length) {
                    if (x3cVarArr[i2].b.h) {
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
            if (i == this.videosRow && iz6VarArr[0].isEnabled() != z) {
                ArrayList arrayList = new ArrayList();
                iz6VarArr[0].a(arrayList, z);
                if (iz6VarArr[0].getSize() > 2097152) {
                    a4cVarArr[0].e(arrayList, z);
                }
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[0] = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSetArr[0] = animatorSet2;
                animatorSet2.playTogether(arrayList);
                animatorSetArr[0].addListener(new xi2(animatorSetArr, (byte) 8));
                animatorSetArr[0].setDuration(150L);
                animatorSetArr[0].start();
            }
        }
    }

    public final void x0(x3c[] x3cVarArr, int i, iz6[] iz6VarArr, int i2, a4c[] a4cVarArr, int i3, String str, String str2, wvd wvdVar, View view) {
        int i4 = this.e;
        fx3 fx3Var = this.K;
        if (i4 != 3) {
            if (i4 == 0) {
                fx3Var.c(this.H);
            } else if (i4 == 1) {
                fx3Var.c(this.I);
            } else if (i4 == 2) {
                fx3Var.c(this.J);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (x3cVarArr[i5].b.h) {
                int[] iArr = fx3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = fx3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        iz6 iz6Var = iz6VarArr[0];
        if (iz6Var != null) {
            iz6Var.getSize();
            fx3Var.b[i2] = (int) iz6VarArr[0].getSize();
        }
        a4c a4cVar = a4cVarArr[0];
        if (a4cVar != null) {
            int i6 = this.videosRow;
            Switch r9 = a4cVar.e;
            if (i3 == i6) {
                fx3Var.c = r9.h;
            } else {
                fx3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = cq7.w1(this.currentAccount).d4.edit();
        edit.putString(str, fx3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            gx3.q(i7).T = this.e;
        } else if (i8 == 1) {
            gx3.q(i7).U = this.e;
        } else {
            gx3.q(i7).V = this.e;
        }
        edit.commit();
        ((h01) wvdVar.b).z0.run();
        vo9 J = this.b.J(view);
        if (J != null) {
            this.h = true;
            this.a.t(J, i3);
            this.h = false;
        }
        gx3.q(this.currentAccount).g();
        this.M = true;
        v0();
    }

    public final void y0(float f, int i, final View view) {
        int i2;
        fx3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        vo9 W;
        final a4c[] a4cVarArr;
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
        fx3 fx3Var = this.J;
        fx3 fx3Var2 = this.I;
        fx3 fx3Var3 = this.H;
        int i10 = this.f;
        fx3 fx3Var4 = this.K;
        z6c z6cVar = null;
        if (i8 == i9) {
            int i11 = this.e;
            if (i11 != 3) {
                if (i11 == 0) {
                    fx3Var4.c(fx3Var3);
                } else if (i11 == 1) {
                    fx3Var4.c(fx3Var2);
                } else if (i11 == 2) {
                    fx3Var4.c(fx3Var);
                }
            }
            a4c a4cVar = (a4c) view;
            boolean z8 = a4cVar.e.h;
            if (!z8 && fx3Var4.g) {
                System.arraycopy(this.L.a, 0, fx3Var4.a, 0, 4);
            } else {
                fx3Var4.g = !fx3Var4.g;
            }
            if (fx3Var4.g) {
                i6 = d7c.Z5;
            } else {
                i6 = d7c.Y5;
            }
            view.setTag(Integer.valueOf(i6));
            boolean z9 = !z8;
            if (fx3Var4.g) {
                i7 = d7c.Z5;
            } else {
                i7 = d7c.Y5;
            }
            a4cVar.b(d7c.v0(null, i7, false), z9);
            A0();
            boolean z10 = fx3Var4.g;
            ra2 ra2Var = this.a;
            int i12 = (this.n ? 1 : 0) + 1;
            if (z10) {
                ra2Var.p(i12, 9);
            } else {
                ra2Var.q(i12, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = cq7.w1(this.currentAccount).d4.edit();
            edit.putString(this.N, fx3Var4.toString());
            this.e = 3;
            edit.putInt(this.O, 3);
            int i13 = this.currentAccount;
            if (i10 == 0) {
                gx3.q(i13).T = this.e;
            } else if (i10 == 1) {
                gx3.q(i13).U = this.e;
            } else {
                gx3.q(i13).V = this.e;
            }
            edit.commit();
            a4cVar.setChecked(z9);
            gx3.q(this.currentAccount).g();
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
            final int x = gx3.x(i2);
            int i14 = this.currentAccount;
            if (i10 == 0) {
                o = gx3.q(i14).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i10 == 1) {
                o = gx3.q(i14).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = gx3.q(i14).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            g48 g48Var = (g48) view;
            boolean z11 = g48Var.e.h;
            if (i8 != this.storiesRow && ((!uo6.a0 || f > cn.M(76.0f)) && (uo6.a0 || f < view.getMeasuredWidth() - cn.M(76.0f)))) {
                if (getParentActivity() == null) {
                    return;
                }
                final wvd wvdVar = new wvd(getParentActivity(), (z6c) null);
                Object obj = wvdVar.b;
                h01 h01Var = (h01) obj;
                h01Var.w0 = false;
                h01Var.x0 = false;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ((h01) obj).Q = linearLayout;
                tr5 tr5Var = new tr5(getParentActivity(), d7c.h5, 21, 15, false, null);
                if (i8 == this.photosRow) {
                    tr5Var.setText(uo6.M0(2131753769, null));
                } else if (i8 == this.videosRow) {
                    tr5Var.setText(uo6.M0(2131753758, null));
                } else {
                    tr5Var.setText(uo6.M0(2131753790, null));
                }
                linearLayout.addView(tr5Var, eff.c(-2.0f, -1));
                iz6[] iz6VarArr = new iz6[1];
                a4c[] a4cVarArr2 = new a4c[1];
                AnimatorSet[] animatorSetArr = new AnimatorSet[1];
                int i15 = 4;
                x3c[] x3cVarArr = new x3c[4];
                int i16 = 0;
                while (i16 < i15) {
                    Activity parentActivity = getParentActivity();
                    ?? frameLayout = new FrameLayout(parentActivity);
                    boolean z12 = uo6.a0;
                    TextView textView = new TextView(parentActivity);
                    frameLayout.a = textView;
                    iz6[] iz6VarArr2 = iz6VarArr;
                    f8c.X(textView, d7c.d5, z6cVar);
                    k09.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    if (uo6.a0) {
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
                    frameLayout.addView(textView, eff.d(-1, -1.0f, i17, f2, 0.0f, f3, 0.0f));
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
                    frameLayout.addView(checkBoxSquare, eff.d(18, 18.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                    x3cVarArr[i16] = frameLayout;
                    if (i16 == 0) {
                        String M0 = uo6.M0(2131753730, null);
                        if ((o.a[0] & i2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        frameLayout.a(M0, z7, true);
                    } else if (i16 == 1) {
                        String M02 = uo6.M0(2131753728, null);
                        if ((o.a[1] & i2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        frameLayout.a(M02, z6, true);
                    } else if (i16 == 2) {
                        String M03 = uo6.M0(2131753729, null);
                        if ((o.a[2] & i2) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        frameLayout.a(M03, z5, true);
                    } else {
                        String M04 = uo6.M0(2131753731, null);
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
                    x3cVarArr[i16].setBackgroundDrawable(d7c.L0(false));
                    a4d a4dVar = x3cVarArr[i16];
                    fx3 fx3Var5 = o;
                    int i18 = i8;
                    x3c[] x3cVarArr2 = x3cVarArr;
                    ob3 ob3Var = new ob3(this, (x3c) frameLayout, x3cVarArr2, i18, iz6VarArr2, a4cVarArr2, animatorSetArr);
                    i8 = i18;
                    a4dVar.setOnClickListener(ob3Var);
                    linearLayout.addView(x3cVarArr2[i16], eff.c(50.0f, -1));
                    i16++;
                    o = fx3Var5;
                    x3cVarArr = x3cVarArr2;
                    iz6VarArr = iz6VarArr2;
                    i15 = 4;
                    z6cVar = null;
                }
                fx3 fx3Var6 = o;
                final iz6[] iz6VarArr3 = iz6VarArr;
                final x3c[] x3cVarArr3 = x3cVarArr;
                if (i8 != this.photosRow) {
                    m4c m4cVar = new m4c(getParentActivity());
                    qb3 qb3Var = new qb3(this, getParentActivity(), i8, m4cVar, a4cVarArr2, animatorSetArr);
                    a4c[] a4cVarArr3 = a4cVarArr2;
                    iz6VarArr3[0] = qb3Var;
                    qb3Var.setSize(fx3Var6.b[x]);
                    linearLayout.addView(iz6VarArr3[0], eff.o(-1, 50));
                    View a4cVar2 = new a4c(21, null, getParentActivity(), true);
                    a4cVarArr3[0] = a4cVar2;
                    linearLayout.addView(a4cVar2, eff.o(-1, 48));
                    a4cVarArr3[0].setOnClickListener(new x91(a4cVarArr3, (byte) 27));
                    f8c.h(d7c.U6, null, m4cVar);
                    linearLayout.addView(m4cVar, eff.o(-1, -2));
                    i8 = i;
                    if (i8 == this.videosRow) {
                        iz6VarArr3[0].setText(uo6.M0(2131753785, null));
                        a4cVarArr3[0].f(uo6.M0(2131753765, null), fx3Var6.c, false);
                        m4cVar.setText(uo6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, cn.j0(fx3Var6.b[x], false, false)));
                        fx3Var6 = fx3Var6;
                        a4cVarArr = a4cVarArr3;
                    } else {
                        iz6VarArr3[0].setText(uo6.M0(2131753786, null));
                        a4cVarArr3[0].f(uo6.M0(2131753767, null), fx3Var6.d, false);
                        m4cVar.setText(uo6.M0(2131753766, null));
                        a4cVarArr = a4cVarArr3;
                    }
                } else {
                    iz6VarArr3[0] = null;
                    a4cVarArr2[0] = null;
                    View view2 = new View(getParentActivity());
                    f8c.h(d7c.X6, null, view2);
                    linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                    a4cVarArr = a4cVarArr2;
                }
                if (i8 == this.videosRow) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < 4) {
                            if (x3cVarArr3[i19].b.h) {
                                arrayList = null;
                                r12 = 0;
                                break;
                            }
                            i19++;
                        } else {
                            r12 = 0;
                            arrayList = null;
                            iz6VarArr3[0].a(null, false);
                            a4cVarArr[0].e(null, false);
                            break;
                        }
                    }
                    if (fx3Var6.b[x] <= 2097152) {
                        a4cVarArr[r12].e(arrayList, r12);
                    }
                }
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                frameLayout2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                linearLayout.addView(frameLayout2, eff.o(-1, 52));
                TextView textView2 = new TextView(getParentActivity());
                textView2.setTextSize(1, 14.0f);
                int i20 = d7c.h5;
                f8c.X(textView2, i20, null);
                textView2.setGravity(17);
                textView2.setTypeface(cn.o());
                textView2.setText(uo6.M0(2131752532, null).toUpperCase());
                textView2.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
                frameLayout2.addView(textView2, eff.e(-2, 36, 51));
                textView2.setOnClickListener(new x91(wvdVar, (byte) 28));
                TextView textView3 = new TextView(getParentActivity());
                textView3.setTextSize(1, 14.0f);
                f8c.X(textView3, i20, null);
                textView3.setGravity(17);
                textView3.setTypeface(cn.o());
                textView3.setText(uo6.M0(2131745508, null).toUpperCase());
                textView3.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
                frameLayout2.addView(textView3, eff.e(-2, 36, 53));
                final int i21 = i8;
                final int i22 = i2;
                final String str3 = str;
                final String str4 = str2;
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view3) {
                        DataAutoDownloadActivity.this.x0(x3cVarArr3, i22, iz6VarArr3, x, a4cVarArr, i21, str3, str4, wvdVar, view);
                    }
                });
                showDialog((h01) obj);
                return;
            }
            fx3 fx3Var7 = o;
            int i23 = i2;
            String str5 = str;
            String str6 = str2;
            int i24 = this.e;
            if (i24 != 3) {
                if (i24 == 0) {
                    fx3Var4.c(fx3Var3);
                } else if (i24 == 1) {
                    fx3Var4.c(fx3Var2);
                } else if (i24 == 2) {
                    fx3Var4.c(fx3Var);
                }
            }
            if (i8 == this.storiesRow) {
                fx3Var4.e = !z11;
            } else {
                int i25 = 0;
                while (true) {
                    if (i25 < fx3Var4.a.length) {
                        if ((fx3Var7.a[i25] & i23) != 0) {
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
                    int[] iArr = fx3Var4.a;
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
            SharedPreferences.Editor edit2 = cq7.w1(this.currentAccount).d4.edit();
            edit2.putString(str5, fx3Var4.toString());
            this.e = 3;
            edit2.putInt(str6, 3);
            int i27 = this.currentAccount;
            if (i10 == 0) {
                gx3.q(i27).T = this.e;
                z2 = true;
            } else {
                z2 = true;
                if (i10 == 1) {
                    gx3.q(i27).U = this.e;
                } else {
                    gx3.q(i27).V = this.e;
                }
            }
            edit2.commit();
            g48Var.setChecked(z11 ^ z2);
            un9 un9Var = this.b;
            View I = un9Var.I(view);
            if (I == null) {
                W = null;
            } else {
                W = un9Var.W(I);
            }
            if (W != null) {
                this.a.t(W, i8);
            }
            gx3.q(this.currentAccount).g();
            this.M = true;
            v0();
        }
    }

    public final void z0(m5b m5bVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            fx3 fx3Var = (fx3) arrayList.get(i);
            if (fx3Var == this.H) {
                strArr[i] = uo6.M0(2131753787, null);
            } else if (fx3Var == this.I) {
                strArr[i] = uo6.M0(2131753783, null);
            } else if (fx3Var == this.J) {
                strArr[i] = uo6.M0(2131753788, null);
            } else {
                strArr[i] = uo6.M0(2131753794, null);
            }
        }
        m5bVar.b(this.d, null, strArr);
    }
}
