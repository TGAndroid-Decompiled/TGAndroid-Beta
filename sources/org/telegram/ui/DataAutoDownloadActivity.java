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
    public final ns3 E;
    public final ns3 F;
    public final ns3 G;
    public final ns3 H;
    public final ns3 I;
    public boolean J;
    public final String K;
    public final String L;
    public q30 a;
    private int autoDownloadRow;
    public td9 b;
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
        ns3 ns3Var = os3.q(this.currentAccount).K;
        this.E = ns3Var;
        ns3 ns3Var2 = os3.q(this.currentAccount).L;
        this.F = ns3Var2;
        ns3 ns3Var3 = os3.q(this.currentAccount).M;
        this.G = ns3Var3;
        if (i == 0) {
            this.e = os3.q(this.currentAccount).Q;
            this.H = os3.q(this.currentAccount).N;
            this.I = ns3Var2;
            this.K = "mobilePreset";
            this.L = "currentMobilePreset";
            return;
        }
        int i2 = this.currentAccount;
        if (i == 1) {
            this.e = os3.q(i2).R;
            this.H = os3.q(this.currentAccount).O;
            this.I = ns3Var3;
            this.K = "wifiPreset";
            this.L = "currentWifiPreset";
            return;
        }
        this.e = os3.q(i2).S;
        this.H = os3.q(this.currentAccount).P;
        this.I = ns3Var;
        this.K = "roamingPreset";
        this.L = "currentRoamingPreset";
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.N6));
        hashSet.add(Integer.valueOf(lvb.M6));
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.g6));
        hashSet.add(Integer.valueOf(lvb.e6));
        hashSet.add(Integer.valueOf(lvb.f6));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        int i = this.f;
        if (i == 0) {
            this.simpleActionBar.setTitle(ag6.M0(2131753809, null));
        } else if (i == 1) {
            this.simpleActionBar.setTitle(ag6.M0(2131753804, null));
        } else if (i == 2) {
            this.simpleActionBar.setTitle(ag6.M0(2131753807, null));
        }
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 8));
        this.a = new q30(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        td9 td9Var = new td9(context, null);
        this.b = td9Var;
        td9Var.x1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setSectionsDrawBackground(true);
        ((yd3) this.b.getItemAnimator()).C = false;
        this.b.setLayoutManager(new g96(1, false));
        frameLayout.addView(this.b, j0f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new dv2(this, (byte) 13));
        return this.fragmentView;
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.b, 16, new Class[]{pj5.class, cv7.class, eua.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
        arrayList.add(new lwb(this.b, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.O6));
        arrayList.add(new lwb(this.b, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.P6));
        arrayList.add(new lwb(this.b, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.Q6));
        arrayList.add(new lwb(this.b, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.R6));
        arrayList.add(new lwb(this.b, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.S6));
        arrayList.add(new lwb(this.b, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.T6));
        arrayList.add(new lwb(this.b, 0, new Class[]{cv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.M6));
        arrayList.add(new lwb(this.b, 0, new Class[]{cv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.N6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ns3 ns3Var = this.E;
        arrayList.add(ns3Var);
        ns3 ns3Var2 = this.F;
        arrayList.add(ns3Var2);
        ns3 ns3Var3 = this.G;
        arrayList.add(ns3Var3);
        ns3 ns3Var4 = this.H;
        if (!ns3Var4.a(ns3Var) && !ns3Var4.a(ns3Var2) && !ns3Var4.a(ns3Var3)) {
            arrayList.add(ns3Var4);
        }
        Collections.sort(arrayList, new b23((byte) 2));
        int i = this.e;
        if (i != 0 && (i != 3 || !ns3Var4.a(ns3Var))) {
            int i2 = this.e;
            if (i2 != 1 && (i2 != 3 || !ns3Var4.a(ns3Var2))) {
                int i3 = this.e;
                if (i3 != 2 && (i3 != 3 || !ns3Var4.a(ns3Var3))) {
                    this.d = arrayList.indexOf(ns3Var4);
                } else {
                    this.d = arrayList.indexOf(ns3Var3);
                }
            } else {
                this.d = arrayList.indexOf(ns3Var2);
            }
        } else {
            this.d = arrayList.indexOf(ns3Var);
        }
        td9 td9Var = this.b;
        if (td9Var != null) {
            ue9 L = td9Var.L(this.usageProgressRow);
            if (L != null) {
                View view = L.a;
                if (view instanceof eua) {
                    r0((eua) view);
                    return;
                }
            }
            this.a.g(this.usageProgressRow);
        }
    }

    public final void o0(esb esbVar, esb[] esbVarArr, int i, gq6[] gq6VarArr, hsb[] hsbVarArr, AnimatorSet[] animatorSetArr, View view) {
        if (view.isEnabled()) {
            boolean z = true;
            esbVar.setChecked(!esbVar.b.h);
            int i2 = 0;
            while (true) {
                if (i2 < esbVarArr.length) {
                    if (esbVarArr[i2].b.h) {
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    break;
                }
            }
            if (i == this.videosRow && gq6VarArr[0].isEnabled() != z) {
                ArrayList arrayList = new ArrayList();
                gq6VarArr[0].a(arrayList, z);
                if (gq6VarArr[0].getSize() > 2097152) {
                    hsbVarArr[0].e(arrayList, z);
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
            os3.q(this.currentAccount).w(this.f);
            this.J = false;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        q30 q30Var = this.a;
        if (q30Var != null) {
            q30Var.f();
        }
    }

    public final void p0(esb[] esbVarArr, int i, gq6[] gq6VarArr, int i2, hsb[] hsbVarArr, int i3, String str, String str2, ghd ghdVar, View view) {
        int i4 = this.e;
        ns3 ns3Var = this.H;
        if (i4 != 3) {
            if (i4 == 0) {
                ns3Var.c(this.E);
            } else if (i4 == 1) {
                ns3Var.c(this.F);
            } else if (i4 == 2) {
                ns3Var.c(this.G);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            if (esbVarArr[i5].b.h) {
                int[] iArr = ns3Var.a;
                iArr[i5] = iArr[i5] | i;
            } else {
                int[] iArr2 = ns3Var.a;
                iArr2[i5] = iArr2[i5] & (~i);
            }
        }
        gq6 gq6Var = gq6VarArr[0];
        if (gq6Var != null) {
            gq6Var.getSize();
            ns3Var.b[i2] = (int) gq6VarArr[0].getSize();
        }
        hsb hsbVar = hsbVarArr[0];
        if (hsbVar != null) {
            int i6 = this.videosRow;
            Switch r9 = hsbVar.e;
            if (i3 == i6) {
                ns3Var.c = r9.h;
            } else {
                ns3Var.d = r9.h;
            }
        }
        SharedPreferences.Editor edit = kh7.s1(this.currentAccount).a4.edit();
        edit.putString(str, ns3Var.toString());
        this.e = 3;
        edit.putInt(str2, 3);
        int i7 = this.currentAccount;
        int i8 = this.f;
        if (i8 == 0) {
            os3.q(i7).Q = this.e;
        } else if (i8 == 1) {
            os3.q(i7).R = this.e;
        } else {
            os3.q(i7).S = this.e;
        }
        edit.commit();
        ((ly0) ghdVar.a).w0.run();
        ue9 H = this.b.H(view);
        if (H != null) {
            this.h = true;
            this.a.t(H, i3);
            this.h = false;
        }
        os3.q(this.currentAccount).g();
        this.J = true;
        n0();
    }

    public final void q0(float f, int i, final View view) {
        int i2;
        ns3 o;
        String str;
        String str2;
        boolean z;
        boolean z2;
        ue9 U;
        ghd ghdVar;
        final hsb[] hsbVarArr;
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
        ns3 ns3Var = this.G;
        ns3 ns3Var2 = this.F;
        ns3 ns3Var3 = this.E;
        int i10 = this.f;
        ns3 ns3Var4 = this.H;
        hvb hvbVar = null;
        if (i8 == i9) {
            int i11 = this.e;
            if (i11 != 3) {
                if (i11 == 0) {
                    ns3Var4.c(ns3Var3);
                } else if (i11 == 1) {
                    ns3Var4.c(ns3Var2);
                } else if (i11 == 2) {
                    ns3Var4.c(ns3Var);
                }
            }
            hsb hsbVar = (hsb) view;
            boolean z8 = hsbVar.e.h;
            if (!z8 && ns3Var4.g) {
                System.arraycopy(this.I.a, 0, ns3Var4.a, 0, 4);
            } else {
                ns3Var4.g = !ns3Var4.g;
            }
            if (ns3Var4.g) {
                i6 = lvb.f6;
            } else {
                i6 = lvb.e6;
            }
            view.setTag(Integer.valueOf(i6));
            boolean z9 = !z8;
            if (ns3Var4.g) {
                i7 = lvb.f6;
            } else {
                i7 = lvb.e6;
            }
            hsbVar.b(lvb.w0(null, i7, false), z9);
            s0();
            boolean z10 = ns3Var4.g;
            q30 q30Var = this.a;
            int i12 = (this.n ? 1 : 0) + 1;
            if (z10) {
                q30Var.p(i12, 9);
            } else {
                q30Var.q(i12, 9);
            }
            this.a.g(this.n ? 1 : 0);
            SharedPreferences.Editor edit = kh7.s1(this.currentAccount).a4.edit();
            edit.putString(this.K, ns3Var4.toString());
            this.e = 3;
            edit.putInt(this.L, 3);
            int i13 = this.currentAccount;
            if (i10 == 0) {
                os3.q(i13).Q = this.e;
            } else if (i10 == 1) {
                os3.q(i13).R = this.e;
            } else {
                os3.q(i13).S = this.e;
            }
            edit.commit();
            hsbVar.setChecked(z9);
            os3.q(this.currentAccount).g();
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
            final int x = os3.x(i2);
            int i14 = this.currentAccount;
            if (i10 == 0) {
                o = os3.q(i14).n();
                str = "mobilePreset";
                str2 = "currentMobilePreset";
            } else if (i10 == 1) {
                o = os3.q(i14).p();
                str = "wifiPreset";
                str2 = "currentWifiPreset";
            } else {
                o = os3.q(i14).o();
                str = "roamingPreset";
                str2 = "currentRoamingPreset";
            }
            cv7 cv7Var = (cv7) view;
            boolean z11 = cv7Var.e.h;
            if (i8 != this.storiesRow && ((!ag6.a0 || f > pl.M(76.0f)) && (ag6.a0 || f < view.getMeasuredWidth() - pl.M(76.0f)))) {
                if (getParentActivity() == null) {
                    return;
                }
                ghd ghdVar2 = new ghd(getParentActivity(), null);
                ly0 ly0Var = (ly0) ghdVar2.a;
                ly0Var.t0 = false;
                ly0Var.u0 = false;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                ((ly0) ghdVar2.a).N = linearLayout;
                pj5 pj5Var = new pj5(getParentActivity(), lvb.n5, 21, 15, false, null);
                if (i8 == this.photosRow) {
                    pj5Var.setText(ag6.M0(2131753800, null));
                } else if (i8 == this.videosRow) {
                    pj5Var.setText(ag6.M0(2131753789, null));
                } else {
                    pj5Var.setText(ag6.M0(2131753821, null));
                }
                linearLayout.addView(pj5Var, j0f.c(-2.0f, -1));
                gq6[] gq6VarArr = new gq6[1];
                hsb[] hsbVarArr2 = new hsb[1];
                AnimatorSet[] animatorSetArr = new AnimatorSet[1];
                int i15 = 4;
                esb[] esbVarArr = new esb[4];
                int i16 = 0;
                while (i16 < i15) {
                    Activity parentActivity = getParentActivity();
                    ?? frameLayout = new FrameLayout(parentActivity);
                    boolean z12 = ag6.a0;
                    TextView textView = new TextView(parentActivity);
                    frameLayout.a = textView;
                    jwb.X(textView, lvb.j5, hvbVar);
                    xq8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    if (ag6.a0) {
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
                    frameLayout.addView(textView, j0f.d(-1, -1.0f, i17, f2, 0.0f, f3, 0.0f));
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
                    frameLayout.addView(checkBoxSquare, j0f.d(18, 18.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
                    esbVarArr[i16] = frameLayout;
                    if (i16 == 0) {
                        String M0 = ag6.M0(2131753761, null);
                        if ((o.a[0] & i2) != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        frameLayout.a(M0, z7, true);
                    } else if (i16 == 1) {
                        String M02 = ag6.M0(2131753759, null);
                        if ((o.a[1] & i2) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        frameLayout.a(M02, z6, true);
                    } else if (i16 == 2) {
                        String M03 = ag6.M0(2131753760, null);
                        if ((o.a[2] & i2) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        frameLayout.a(M03, z5, true);
                    } else {
                        String M04 = ag6.M0(2131753762, null);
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
                    esbVarArr[i16].setBackgroundDrawable(lvb.L0(false));
                    a36 a36Var = esbVarArr[i16];
                    ns3 ns3Var5 = o;
                    gq6[] gq6VarArr2 = gq6VarArr;
                    int i18 = i8;
                    esb[] esbVarArr2 = esbVarArr;
                    k83 k83Var = new k83(this, (esb) frameLayout, esbVarArr2, i18, gq6VarArr2, hsbVarArr2, animatorSetArr);
                    i8 = i18;
                    a36Var.setOnClickListener(k83Var);
                    linearLayout.addView(esbVarArr2[i16], j0f.c(50.0f, -1));
                    i16++;
                    gq6VarArr = gq6VarArr2;
                    esbVarArr = esbVarArr2;
                    i15 = 4;
                    hvbVar = null;
                    animatorSetArr = animatorSetArr;
                    o = ns3Var5;
                }
                ns3 ns3Var6 = o;
                final esb[] esbVarArr3 = esbVarArr;
                AnimatorSet[] animatorSetArr2 = animatorSetArr;
                final gq6[] gq6VarArr3 = gq6VarArr;
                if (i8 != this.photosRow) {
                    tsb tsbVar = new tsb(getParentActivity());
                    m83 m83Var = new m83(this, getParentActivity(), i8, tsbVar, hsbVarArr2, animatorSetArr2);
                    hsb[] hsbVarArr3 = hsbVarArr2;
                    gq6VarArr3[0] = m83Var;
                    m83Var.setSize(ns3Var6.b[x]);
                    linearLayout.addView(gq6VarArr3[0], j0f.o(-1, 50));
                    View hsbVar2 = new hsb(21, null, getParentActivity(), true);
                    hsbVarArr3[0] = hsbVar2;
                    linearLayout.addView(hsbVar2, j0f.o(-1, 48));
                    hsbVarArr3[0].setOnClickListener(new s91(hsbVarArr3, (byte) 25));
                    jwb.h(lvb.a7, null, tsbVar);
                    linearLayout.addView(tsbVar, j0f.o(-1, -2));
                    i8 = i;
                    if (i8 == this.videosRow) {
                        gq6VarArr3[0].setText(ag6.M0(2131753816, null));
                        hsbVarArr3[0].f(ag6.M0(2131753796, null), ns3Var6.c, false);
                        ghdVar = ghdVar2;
                        tsbVar.setText(ag6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, pl.j0(ns3Var6.b[x], false, false)));
                        hsbVarArr = hsbVarArr3;
                    } else {
                        ghdVar = ghdVar2;
                        gq6VarArr3[0].setText(ag6.M0(2131753817, null));
                        hsbVarArr3[0].f(ag6.M0(2131753798, null), ns3Var6.d, false);
                        tsbVar.setText(ag6.M0(2131753797, null));
                        hsbVarArr = hsbVarArr3;
                    }
                } else {
                    ghdVar = ghdVar2;
                    gq6VarArr3[0] = null;
                    hsbVarArr2[0] = null;
                    View view2 = new View(getParentActivity());
                    jwb.h(lvb.d7, null, view2);
                    linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, 1));
                    hsbVarArr = hsbVarArr2;
                }
                if (i8 == this.videosRow) {
                    int i19 = 0;
                    while (true) {
                        if (i19 < 4) {
                            if (esbVarArr3[i19].b.h) {
                                arrayList = null;
                                r15 = 0;
                                break;
                            }
                            i19++;
                        } else {
                            r15 = 0;
                            arrayList = null;
                            gq6VarArr3[0].a(null, false);
                            hsbVarArr[0].e(null, false);
                            break;
                        }
                    }
                    if (ns3Var6.b[x] <= 2097152) {
                        hsbVarArr[r15].e(arrayList, r15);
                    }
                }
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                frameLayout2.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
                linearLayout.addView(frameLayout2, j0f.o(-1, 52));
                TextView textView2 = new TextView(getParentActivity());
                textView2.setTextSize(1, 14.0f);
                int i20 = lvb.n5;
                jwb.X(textView2, i20, null);
                textView2.setGravity(17);
                textView2.setTypeface(pl.o());
                textView2.setText(ag6.M0(2131752562, null).toUpperCase());
                textView2.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
                frameLayout2.addView(textView2, j0f.e(-2, 36, 51));
                final ghd ghdVar3 = ghdVar;
                textView2.setOnClickListener(new s91(ghdVar3, (byte) 26));
                TextView textView3 = new TextView(getParentActivity());
                textView3.setTextSize(1, 14.0f);
                jwb.X(textView3, i20, null);
                textView3.setGravity(17);
                textView3.setTypeface(pl.o());
                textView3.setText(ag6.M0(2131745618, null).toUpperCase());
                textView3.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
                frameLayout2.addView(textView3, j0f.e(-2, 36, 53));
                final String str3 = str;
                final String str4 = str2;
                final int i21 = i8;
                final int i22 = i2;
                textView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view3) {
                        DataAutoDownloadActivity.this.p0(esbVarArr3, i22, gq6VarArr3, x, hsbVarArr, i21, str3, str4, ghdVar3, view);
                    }
                });
                showDialog((ly0) ghdVar3.a);
                return;
            }
            ns3 ns3Var7 = o;
            int i23 = i2;
            String str5 = str;
            String str6 = str2;
            int i24 = this.e;
            if (i24 != 3) {
                if (i24 == 0) {
                    ns3Var4.c(ns3Var3);
                } else if (i24 == 1) {
                    ns3Var4.c(ns3Var2);
                } else if (i24 == 2) {
                    ns3Var4.c(ns3Var);
                }
            }
            if (i8 == this.storiesRow) {
                ns3Var4.e = !z11;
            } else {
                int i25 = 0;
                while (true) {
                    if (i25 < ns3Var4.a.length) {
                        if ((ns3Var7.a[i25] & i23) != 0) {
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
                    int[] iArr = ns3Var4.a;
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
            SharedPreferences.Editor edit2 = kh7.s1(this.currentAccount).a4.edit();
            edit2.putString(str5, ns3Var4.toString());
            this.e = 3;
            edit2.putInt(str6, 3);
            int i27 = this.currentAccount;
            if (i10 == 0) {
                os3.q(i27).Q = this.e;
                z2 = true;
            } else {
                z2 = true;
                if (i10 == 1) {
                    os3.q(i27).R = this.e;
                } else {
                    os3.q(i27).S = this.e;
                }
            }
            edit2.commit();
            cv7Var.setChecked(z11 ^ z2);
            td9 td9Var = this.b;
            View G = td9Var.G(view);
            if (G == null) {
                U = null;
            } else {
                U = td9Var.U(G);
            }
            if (U != null) {
                this.a.t(U, i8);
            }
            os3.q(this.currentAccount).g();
            this.J = true;
            n0();
        }
    }

    public final void r0(eua euaVar) {
        ArrayList arrayList = this.c;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            ns3 ns3Var = (ns3) arrayList.get(i);
            if (ns3Var == this.E) {
                strArr[i] = ag6.M0(2131753818, null);
            } else if (ns3Var == this.F) {
                strArr[i] = ag6.M0(2131753814, null);
            } else if (ns3Var == this.G) {
                strArr[i] = ag6.M0(2131753819, null);
            } else {
                strArr[i] = ag6.M0(2131753825, null);
            }
        }
        euaVar.b(this.d, null, strArr);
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
