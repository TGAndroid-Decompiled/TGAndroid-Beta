package org.telegram.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements r18 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public boolean Z;
    public csa a;
    public boolean a0;
    public mca b;
    public g39 b0;
    public v84 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public TLRPC.TL_authorization h;
    public boolean n;
    public yra r;
    public int s;
    private int terminateAllSessionsRow;
    private int ttlRow;
    public final boolean w;
    public int x;
    public int y;

    public SessionsActivity(int i) {
        super(null);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.Y = 0;
        this.w = i;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.qj));
        hashSet.add(Integer.valueOf(j6c.j7));
        hashSet.add(Integer.valueOf(j6c.oj));
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        new js4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        z2b z2bVar = this.simpleActionBar;
        boolean z = this.w;
        if (!z) {
            z2bVar.setTitle(on6.M0(2131751414, null));
        } else {
            z2bVar.setTitle(on6.M0(2131742330, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 14));
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(2131231249);
        }
        this.a = new csa(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        v84 v84Var = new v84(context, null);
        this.c = v84Var;
        v84Var.b();
        mca mcaVar = new mca((byte) 3, context, this);
        this.b = mcaVar;
        mcaVar.y1();
        this.b.setLayoutManager(new zs((byte) 16, 1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        mca mcaVar2 = this.b;
        mcaVar2.a2 = true;
        mcaVar2.b2 = false;
        frameLayout.addView(mcaVar2, zdf.c(-1.0f, -1));
        frameLayout.addView(this.c, zdf.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        pg3 pg3Var = new pg3();
        pg3Var.n(350L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        this.b.setItemAnimator(pg3Var);
        this.b.setOnItemClickListener(new fj9(this, (byte) 8));
        if (!z) {
            yra yraVar = new yra(this, context);
            this.r = yraVar;
            frameLayout.addView(yraVar, zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        y0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.w0) {
            w0(true);
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.b, 16, new Class[]{z4c.class, qq5.class, lqa.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        arrayList.add(new o7c(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b6));
        int i = j6c.j7;
        arrayList.add(new o7c(this.b, 262148, new Class[]{z4c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.b, 262148, new Class[]{z4c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.k6));
        arrayList.add(new o7c(this.b, 262144, new Class[]{lqa.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (n7c) null, j6c.C6));
        arrayList.add(new o7c(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (n7c) null, i));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        yra yraVar = this.r;
        if (yraVar != null) {
            yraVar.d(0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        y0();
        w0(false);
        if (!this.w) {
            y51.a(this.currentAccount).c(new rra(this, (byte) 0));
        }
        v18.f(this.currentAccount).b(this, v18.w0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, v18.w0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        yra yraVar = this.r;
        if (yraVar != null) {
            yraVar.setTranslationY(-i4);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        yra yraVar = this.r;
        if (yraVar != null) {
            yraVar.d(0, true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                qc1.q0(getParentActivity(), 2, new bsa(this));
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.X = cm.V2(on6.M0(2131746109, null));
            alertDialog$Builder.j(on6.M0(2131746906, null), new wra(this, (byte) 0));
            alertDialog$Builder.g(on6.M0(2131751731, null), null);
            int i2 = j6c.F5;
            alertDialog$Builder.l(2131624136, 72, j6c.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        csa csaVar = this.a;
        if (csaVar != null) {
            csaVar.f();
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.a0 = true;
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof dsa) {
                    ((dsa) childAt).b.invalidate();
                }
            }
        }
    }

    public final int p0() {
        ArrayList arrayList = this.d;
        if (arrayList.size() == 0 && this.n) {
            return 0;
        }
        return arrayList.size() + (!this.w ? 1 : 0);
    }

    public final void q0() {
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new tra(this, (byte) 2));
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resetWebAuthorizations(), new tra(this, (byte) 3));
    }

    public final void r0(int i, boolean[] zArr) {
        TLRPC.TL_authorization tL_authorization;
        if (getParentActivity() != null) {
            ee eeVar = new ee(3, null, getParentActivity());
            eeVar.m0 = false;
            eeVar.show();
            int i2 = this.N;
            ArrayList arrayList = this.d;
            if (!this.w) {
                if (i >= i2 && i < this.O) {
                    tL_authorization = (TLRPC.TL_authorization) arrayList.get(i - i2);
                } else {
                    tL_authorization = (TLRPC.TL_authorization) this.e.get(i - this.J);
                }
                TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
                resetauthorization.hash = tL_authorization.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetauthorization, new nh8(this, eeVar, tL_authorization, (byte) 16));
                return;
            }
            TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList.get(i - i2);
            TL_account.resetWebAuthorization resetwebauthorization = new TL_account.resetWebAuthorization();
            resetwebauthorization.hash = tL_webAuthorization.hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetwebauthorization, new nh8(this, eeVar, tL_webAuthorization, (byte) 17));
            if (zArr[0]) {
                ep7.s1(this.currentAccount).u(tL_webAuthorization.bot_id);
            }
        }
    }

    public final void s0(int i) {
        String str;
        int M;
        int M2;
        CharSequence charSequence;
        TLRPC.TL_authorization tL_authorization;
        boolean z;
        String x;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z2;
        ArrayList arrayList;
        String M0;
        int i6;
        boolean z3;
        float f = 4.0f;
        boolean z4 = true;
        if (i == this.ttlRow) {
            if (getParentActivity() != null) {
                int i7 = this.s;
                if (i7 <= 7) {
                    i6 = 0;
                } else if (i7 <= 93) {
                    i6 = 1;
                } else if (i7 <= 183) {
                    i6 = 2;
                } else {
                    i6 = 3;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M02 = on6.M0(2131745151, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M02;
                String[] strArr = {on6.G(1, "Weeks", new Object[0]), on6.G(3, "Months", new Object[0]), on6.G(6, "Months", new Object[0]), on6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i8 = 0;
                while (i8 < 4) {
                    ji9 ji9Var = new ji9(getParentActivity(), null);
                    float f2 = f;
                    ji9Var.setPadding(cm.M(f), 0, cm.M(f2), 0);
                    ji9Var.setTag(Integer.valueOf(i8));
                    ji9Var.a(j6c.v0(null, j6c.a7, false), j6c.v0(null, j6c.y5, false));
                    String str2 = strArr[i8];
                    if (i6 == i8) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ji9Var.b(str2, z3);
                    linearLayout.addView(ji9Var);
                    ji9Var.setBackground(j6c.c0(j6c.v0(null, j6c.c6, false), 2, -1));
                    ji9Var.setOnClickListener(new g59(this, alertDialog$Builder, (byte) 14));
                    i8++;
                    f = f2;
                }
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                showDialog(eeVar);
                return;
            }
            return;
        }
        int i9 = this.terminateAllSessionsRow;
        boolean z5 = this.w;
        if (i == i9) {
            if (getParentActivity() != null) {
                ArrayList arrayList2 = this.f;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    ArrayList arrayList3 = this.f;
                    int size = arrayList3.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList3.get(i10);
                        i10++;
                        TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                        if (X1 != null) {
                            String p = muc.p(X1);
                            if (!TextUtils.isEmpty(p)) {
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                                append.setSpan(new drc(y40.i("https://t.me/", p), (a5c) null), 0, append.length(), 33);
                                spannableStringBuilder.append((CharSequence) append);
                            } else {
                                spannableStringBuilder.append((CharSequence) muc.r(X1));
                            }
                        }
                    }
                    ek.f0(getParentActivity(), on6.M0(2131754056, null), on6.M0(2131754057, null), on6.V(null, null, 2131754256, spannableStringBuilder), on6.M0(2131743729, null), new rra(this, (byte) 1), this.resourceProvider, false);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                ee eeVar2 = alertDialog$Builder2.a;
                if (!z5) {
                    eeVar2.X = on6.M0(2131754057, null);
                    eeVar2.V = on6.M0(2131754056, null);
                    M0 = on6.M0(2131743729, null);
                } else {
                    eeVar2.X = on6.M0(2131754047, null);
                    eeVar2.V = on6.M0(2131743719, null);
                    M0 = on6.M0(2131751350, null);
                }
                alertDialog$Builder2.j(M0, new wra(this, (byte) 1));
                alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                showDialog(eeVar2);
                TextView textView = (TextView) eeVar2.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, null);
                }
            }
        } else if (i >= this.P && i < this.Q) {
            if (getParentActivity() != null && (arrayList = this.f) != null && !arrayList.isEmpty()) {
                int i11 = i - this.P;
                new qj2(getParentActivity(), (TL_account.TL_connectedBot) this.f.get(i11), new do7(this, i11, (byte) 21), this.resourceProvider).show();
            }
        } else if (((i >= this.N && i < this.O) || ((i >= this.J && i < this.K) || i == this.y)) && getParentActivity() != null) {
            ArrayList arrayList4 = this.d;
            if (!z5) {
                if (i == this.y) {
                    tL_authorization = this.h;
                    z = true;
                } else {
                    int i12 = this.N;
                    if (i >= i12 && i < this.O) {
                        tL_authorization = (TLRPC.TL_authorization) arrayList4.get(i - i12);
                    } else {
                        tL_authorization = (TLRPC.TL_authorization) this.e.get(i - this.J);
                    }
                    z = false;
                }
                if (tL_authorization != null) {
                    zra zraVar = new zra(this);
                    ?? jz0Var = new jz0(getParentActivity(), false);
                    jz0Var.T0 = true;
                    Activity parentActivity = getParentActivity();
                    jz0Var.k1 = tL_authorization;
                    jz0Var.l1 = this;
                    jz0Var.D();
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity);
                    linearLayout2.setOrientation(1);
                    linearLayout2.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
                    ?? imageView = new ImageView(parentActivity);
                    jz0Var.m1 = imageView;
                    imageView.setOnClickListener(new cqa(jz0Var));
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    linearLayout2.addView((View) imageView, zdf.t(70, 70, 1, 0, 16, 0, 0));
                    TextView textView2 = new TextView(parentActivity);
                    xv2.t(textView2, 2, 20.0f);
                    m7c.X(textView2, j6c.A6, null);
                    textView2.setGravity(17);
                    linearLayout2.addView(textView2, zdf.t(-1, -2, 1, 21, 12, 21, 0));
                    TextView textView3 = new TextView(parentActivity);
                    m7c.X(textView3, j6c.s6, null);
                    textView3.setTextSize(2, 13.0f);
                    textView3.setGravity(17);
                    linearLayout2.addView(textView3, zdf.t(-1, -2, 1, 21, 4, 21, 21));
                    if ((tL_authorization.flags & 1) != 0) {
                        x = on6.M0(2131747432, null);
                    } else {
                        x = on6.x(tL_authorization.date_active, true);
                    }
                    textView3.setText(x);
                    StringBuilder sb = new StringBuilder();
                    if (tL_authorization.device_model.length() != 0) {
                        sb.append(tL_authorization.device_model);
                    }
                    if (sb.length() == 0) {
                        if (tL_authorization.platform.length() != 0) {
                            sb.append(tL_authorization.platform);
                        }
                        if (tL_authorization.system_version.length() != 0) {
                            if (tL_authorization.platform.length() != 0) {
                                sb.append(" ");
                            }
                            sb.append(tL_authorization.system_version);
                        }
                    }
                    textView2.setText(sb);
                    String lowerCase = tL_authorization.platform.toLowerCase();
                    if (lowerCase.isEmpty()) {
                        lowerCase = tL_authorization.system_version.toLowerCase();
                    }
                    String lowerCase2 = tL_authorization.device_model.toLowerCase();
                    if (lowerCase2.contains("safari")) {
                        i4 = j6c.O7;
                        i3 = 2131624199;
                    } else if (lowerCase2.contains("edge")) {
                        i4 = j6c.O7;
                        i3 = 2131624008;
                    } else if (lowerCase2.contains("chrome")) {
                        i4 = j6c.O7;
                        i3 = 2131623986;
                    } else if (lowerCase2.contains("firefox")) {
                        i4 = j6c.I7;
                        i3 = 2131624025;
                    } else if (!lowerCase2.contains("opera") && !lowerCase2.contains("firefox") && !lowerCase2.contains("vivaldi")) {
                        if (lowerCase.contains("ubuntu")) {
                            i4 = j6c.N7;
                            i3 = 2131624325;
                        } else if (lowerCase.contains("linux")) {
                            i4 = j6c.N7;
                            i3 = 2131624098;
                        } else if (lowerCase.contains("ios")) {
                            if (lowerCase2.contains("ipad")) {
                                i5 = 2131624089;
                            } else {
                                i5 = 2131624090;
                            }
                            i3 = i5;
                            i4 = j6c.N7;
                        } else {
                            if (lowerCase.contains("windows")) {
                                i4 = j6c.M7;
                            } else if (lowerCase.contains("macos")) {
                                i4 = j6c.M7;
                                i3 = 2131624101;
                            } else if (lowerCase.contains("android")) {
                                i4 = j6c.L7;
                                i3 = 2131623937;
                            } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                                i4 = j6c.M7;
                            } else {
                                i4 = j6c.O7;
                                i3 = 2131623986;
                            }
                            i3 = 2131624378;
                        }
                        z4 = true;
                    } else {
                        if (lowerCase2.contains("opera")) {
                            i2 = 2131231048;
                        } else if (lowerCase2.contains("firefox")) {
                            i2 = 2131231047;
                        } else {
                            i2 = 2131231049;
                        }
                        i3 = i2;
                        i4 = j6c.O7;
                        z4 = false;
                    }
                    ShapeDrawable H = j6c.H(cm.M(42.0f), j6c.v0(null, i4, false));
                    i7c M3 = m7c.M(i4);
                    imageView.setBackground(H);
                    m7c.j(imageView, H, M3, null, null);
                    if (z4) {
                        imageView.f(i3, 50, 50, new int[]{0, j6c.v0(null, i4, false)});
                    } else {
                        imageView.setImageDrawable(jz0Var.getContext().getDrawable(i3));
                    }
                    k12 k12Var = new k12(parentActivity, false);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(tL_authorization.app_name);
                    sb2.append(" ");
                    sb2.append(tL_authorization.app_version);
                    ((TextView) k12Var.d).setText(sb2);
                    Drawable mutate = parentActivity.getDrawable(2131231799).mutate();
                    View view = k12Var.c;
                    int i13 = j6c.g6;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    m7c.x((ImageView) view, mutate, i13, null, mode);
                    ((ImageView) view).setImageDrawable(mutate);
                    ((TextView) k12Var.e).setText(on6.M0(2131754207, null));
                    linearLayout2.addView(k12Var);
                    if (tL_authorization.country.length() != 0) {
                        k12 k12Var2 = new k12(parentActivity, false);
                        ((TextView) k12Var2.d).setText(tL_authorization.country);
                        Drawable mutate2 = parentActivity.getDrawable(2131232223).mutate();
                        View view2 = k12Var2.c;
                        m7c.x((ImageView) view2, mutate2, i13, null, mode);
                        ((ImageView) view2).setImageDrawable(mutate2);
                        ((TextView) k12Var2.e).setText(on6.M0(2131748439, null));
                        k12Var2.setOnClickListener(new dqa(jz0Var, tL_authorization));
                        k12Var2.setOnLongClickListener(new eqa(jz0Var, tL_authorization));
                        int i14 = j6c.c6;
                        w2a c0 = j6c.c0(j6c.v0(null, i14, false), 2, -1);
                        i7c M4 = m7c.M(i14);
                        k12Var2.setBackground(c0);
                        m7c.j(k12Var2, c0, null, M4, null);
                        linearLayout2.addView(k12Var2);
                        k12Var.b = true;
                        k12Var = k12Var2;
                    }
                    if (tL_authorization.ip.length() != 0) {
                        k12 k12Var3 = new k12(parentActivity, false);
                        ((TextView) k12Var3.d).setText(tL_authorization.ip);
                        Drawable mutate3 = parentActivity.getDrawable(2131232208).mutate();
                        View view3 = k12Var3.c;
                        m7c.x((ImageView) view3, mutate3, i13, null, mode);
                        ((ImageView) view3).setImageDrawable(mutate3);
                        ((TextView) k12Var3.e).setText(on6.M0(2131748787, null));
                        k12Var3.setOnClickListener(new fqa(jz0Var, tL_authorization));
                        k12Var3.setOnLongClickListener(new gqa(jz0Var, tL_authorization));
                        int i15 = j6c.c6;
                        w2a c02 = j6c.c0(j6c.v0(null, i15, false), 2, -1);
                        i7c M5 = m7c.M(i15);
                        k12Var3.setBackground(c02);
                        m7c.j(k12Var3, c02, null, M5, null);
                        linearLayout2.addView(k12Var3);
                        z2 = true;
                        k12Var.b = true;
                        k12Var = k12Var3;
                    } else {
                        z2 = true;
                    }
                    int i16 = tL_authorization.api_id;
                    if (i16 != 2040 && i16 != 2496) {
                        k12 k12Var4 = new k12(parentActivity, z2);
                        ((TextView) k12Var4.d).setText(on6.M0(2131754708, null));
                        Drawable mutate4 = parentActivity.getDrawable(2131232369).mutate();
                        View view4 = k12Var4.c;
                        m7c.x((ImageView) view4, mutate4, i13, null, mode);
                        ((ImageView) view4).setImageDrawable(mutate4);
                        ((Switch) k12Var4.f).c(!tL_authorization.encrypted_requests_disabled, false);
                        int i17 = j6c.c6;
                        w2a c03 = j6c.c0(j6c.v0(null, i17, false), 7, -1);
                        i7c M6 = m7c.M(i17);
                        k12Var4.setBackground(c03);
                        m7c.j(k12Var4, c03, null, M6, null);
                        k12Var4.setOnClickListener(new hqa(jz0Var, k12Var4, tL_authorization));
                        k12Var.b = true;
                        ((TextView) k12Var4.e).setText(on6.M0(2131754707, null));
                        linearLayout2.addView(k12Var4);
                        k12Var = k12Var4;
                    }
                    if (tL_authorization.api_id != 22) {
                        k12 k12Var5 = new k12(parentActivity, true);
                        ((TextView) k12Var5.d).setText(on6.M0(2131754710, null));
                        Drawable mutate5 = parentActivity.getDrawable(2131232097).mutate();
                        View view5 = k12Var5.c;
                        m7c.x((ImageView) view5, mutate5, i13, null, mode);
                        ((ImageView) view5).setImageDrawable(mutate5);
                        ((Switch) k12Var5.f).c(!tL_authorization.call_requests_disabled, false);
                        int i18 = j6c.c6;
                        w2a c04 = j6c.c0(j6c.v0(null, i18, false), 7, -1);
                        i7c M7 = m7c.M(i18);
                        k12Var5.setBackground(c04);
                        m7c.j(k12Var5, c04, null, M7, null);
                        k12Var5.setOnClickListener(new iqa(jz0Var, k12Var5, tL_authorization));
                        k12Var.b = true;
                        ((TextView) k12Var5.e).setText(on6.M0(2131754709, null));
                        linearLayout2.addView(k12Var5);
                    }
                    if (!z) {
                        TextView textView4 = new TextView(parentActivity);
                        textView4.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                        textView4.setGravity(17);
                        textView4.setTextSize(1, 14.0f);
                        textView4.setTypeface(cm.o());
                        textView4.setText(on6.M0(2131743725, null));
                        m7c.X(textView4, j6c.Bi, null);
                        int M8 = cm.M(24.0f);
                        int i19 = j6c.ea;
                        int v0 = j6c.v0(null, i19, false);
                        int i20 = j6c.X5;
                        int o = lq2.o(j6c.v0(null, i20, false), 120);
                        w2a g0 = j6c.g0(M8, M8, M8, M8, v0, o, o);
                        i7c M9 = m7c.M(i19);
                        i7c g = m7c.g(i20, 120);
                        textView4.setBackground(g0);
                        m7c.j(textView4, g0, M9, g, null);
                        linearLayout2.addView(textView4, zdf.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                        textView4.setOnClickListener(new jqa(jz0Var, zraVar, tL_authorization, this));
                    }
                    ScrollView scrollView = new ScrollView(parentActivity);
                    scrollView.addView(linearLayout2);
                    jz0Var.Q = scrollView;
                    jz0Var.show();
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
            boolean[] zArr = new boolean[1];
            ee eeVar3 = alertDialog$Builder3.a;
            if (!z5) {
                eeVar3.X = on6.M0(2131743724, null);
                eeVar3.V = on6.M0(2131754058, null);
                charSequence = on6.M0(2131743729, null);
            } else {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList4.get(i - this.N);
                eeVar3.X = on6.a0("TerminateWebSessionText", null, 2131743721, tL_webAuthorization.domain);
                eeVar3.V = on6.M0(2131743720, null);
                CharSequence M03 = on6.M0(2131751350, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                TLRPC.User X12 = ep7.s1(this.currentAccount).X1(Long.valueOf(tL_webAuthorization.bot_id));
                if (X12 != null) {
                    str = muc.k(X12, true);
                } else {
                    str = "";
                }
                gk2 gk2Var = new gk2(getParentActivity(), 1);
                gk2Var.setBackgroundDrawable(j6c.K0(false));
                gk2Var.e(on6.a0("TerminateWebSessionStop", null, 2131743722, str), "", false, false, false);
                if (on6.a0) {
                    M = cm.M(16.0f);
                } else {
                    M = cm.M(8.0f);
                }
                if (on6.a0) {
                    M2 = cm.M(8.0f);
                } else {
                    M2 = cm.M(16.0f);
                }
                gk2Var.setPadding(M, 0, M2, 0);
                frameLayout.addView(gk2Var, zdf.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                gk2Var.setOnClickListener(new ye(zArr, (byte) 13));
                eeVar3.K = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            }
            alertDialog$Builder3.j(charSequence, new xf(this, i, zArr, (byte) 16));
            alertDialog$Builder3.g(on6.M0(2131752564, null), null);
            showDialog(eeVar3);
            TextView textView5 = (TextView) eeVar3.d(-1);
            if (textView5 != null) {
                m7c.X(textView5, j6c.k7, null);
            }
        }
    }

    public final void t0() {
        y51.a(this.currentAccount).b();
    }

    public final void u0(Boolean bool) {
        ArrayList arrayList;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
            updateconnectedbot.bot = ep7.s1(this.currentAccount).o1(((TL_account.TL_connectedBot) this.f.get(0)).bot_id);
            updateconnectedbot.deleted = true;
            updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateconnectedbot, new tra(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new tra(this, (byte) 1));
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.n = false;
        if (tL_error == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            TL_account.webAuthorizations webauthorizations = (TL_account.webAuthorizations) tLObject;
            ep7.s1(this.currentAccount).k4(webauthorizations.users, false);
            arrayList.addAll(webauthorizations.authorizations);
            y0();
        }
        csa csaVar = this.a;
        if (csaVar != null) {
            csaVar.f();
        }
        g39 g39Var = this.b0;
        if (g39Var != null) {
            g39Var.a();
        }
        int i = this.Y;
        if (i > 0) {
            int i2 = i - 1;
            this.Y = i2;
            if (i2 > 0) {
                cm.g3(new ura(this, z, (byte) 0), 2500L);
            }
        }
    }

    public final void w0(final boolean z) {
        if (this.n) {
            return;
        }
        if (!z) {
            this.n = true;
        }
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getAuthorizations(), new RequestDelegate(this) {
                public final SessionsActivity b;

                {
                    this.b = this;
                }

                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (r3) {
                        case 0:
                            final SessionsActivity sessionsActivity = this.b;
                            final boolean z2 = z;
                            cm.f3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r5;
                                    boolean z3 = z2;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    SessionsActivity sessionsActivity2 = sessionsActivity;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = sessionsActivity2.e;
                                            ArrayList arrayList2 = sessionsActivity2.d;
                                            sessionsActivity2.n = false;
                                            if (tL_error2 == null) {
                                                arrayList2.clear();
                                                arrayList.clear();
                                                TL_account.authorizations authorizationsVar = (TL_account.authorizations) tLObject2;
                                                int size = authorizationsVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    TLRPC.TL_authorization tL_authorization = authorizationsVar.authorizations.get(i);
                                                    if ((tL_authorization.flags & 1) != 0) {
                                                        sessionsActivity2.h = tL_authorization;
                                                    } else if (tL_authorization.password_pending) {
                                                        arrayList.add(tL_authorization);
                                                    } else {
                                                        arrayList2.add(tL_authorization);
                                                    }
                                                }
                                                sessionsActivity2.s = authorizationsVar.authorization_ttl_days;
                                                sessionsActivity2.y0();
                                                g39 g39Var = sessionsActivity2.b0;
                                                if (g39Var != null) {
                                                    g39Var.a();
                                                }
                                            }
                                            csa csaVar = sessionsActivity2.a;
                                            if (csaVar != null) {
                                                csaVar.f();
                                            }
                                            g39 g39Var2 = sessionsActivity2.b0;
                                            if (g39Var2 != null) {
                                                g39Var2.a();
                                            }
                                            int i2 = sessionsActivity2.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.Y = i3;
                                                if (i3 > 0) {
                                                    cm.g3(new ura(sessionsActivity2, z3, (byte) 1), 2500L);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            sessionsActivity2.v0(tLObject2, tL_error2, z3);
                                            return;
                                    }
                                }
                            });
                            return;
                        default:
                            final SessionsActivity sessionsActivity2 = this.b;
                            final boolean z3 = z;
                            cm.f3(new Runnable() {
                                @Override
                                public final void run() {
                                    byte b = r5;
                                    boolean z32 = z3;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    SessionsActivity sessionsActivity22 = sessionsActivity2;
                                    switch (b) {
                                        case 0:
                                            ArrayList arrayList = sessionsActivity22.e;
                                            ArrayList arrayList2 = sessionsActivity22.d;
                                            sessionsActivity22.n = false;
                                            if (tL_error2 == null) {
                                                arrayList2.clear();
                                                arrayList.clear();
                                                TL_account.authorizations authorizationsVar = (TL_account.authorizations) tLObject2;
                                                int size = authorizationsVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    TLRPC.TL_authorization tL_authorization = authorizationsVar.authorizations.get(i);
                                                    if ((tL_authorization.flags & 1) != 0) {
                                                        sessionsActivity22.h = tL_authorization;
                                                    } else if (tL_authorization.password_pending) {
                                                        arrayList.add(tL_authorization);
                                                    } else {
                                                        arrayList2.add(tL_authorization);
                                                    }
                                                }
                                                sessionsActivity22.s = authorizationsVar.authorization_ttl_days;
                                                sessionsActivity22.y0();
                                                g39 g39Var = sessionsActivity22.b0;
                                                if (g39Var != null) {
                                                    g39Var.a();
                                                }
                                            }
                                            csa csaVar = sessionsActivity22.a;
                                            if (csaVar != null) {
                                                csaVar.f();
                                            }
                                            g39 g39Var2 = sessionsActivity22.b0;
                                            if (g39Var2 != null) {
                                                g39Var2.a();
                                            }
                                            int i2 = sessionsActivity22.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.Y = i3;
                                                if (i3 > 0) {
                                                    cm.g3(new ura(sessionsActivity22, z32, (byte) 1), 2500L);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            sessionsActivity22.v0(tLObject2, tL_error2, z32);
                                            return;
                                    }
                                }
                            });
                            return;
                    }
                }
            }), this.classGuid);
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getWebAuthorizations(), new RequestDelegate(this) {
            public final SessionsActivity b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                switch (r3) {
                    case 0:
                        final SessionsActivity sessionsActivity = this.b;
                        final boolean z2 = z;
                        cm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r5;
                                boolean z32 = z2;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                SessionsActivity sessionsActivity22 = sessionsActivity;
                                switch (b) {
                                    case 0:
                                        ArrayList arrayList = sessionsActivity22.e;
                                        ArrayList arrayList2 = sessionsActivity22.d;
                                        sessionsActivity22.n = false;
                                        if (tL_error2 == null) {
                                            arrayList2.clear();
                                            arrayList.clear();
                                            TL_account.authorizations authorizationsVar = (TL_account.authorizations) tLObject2;
                                            int size = authorizationsVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                TLRPC.TL_authorization tL_authorization = authorizationsVar.authorizations.get(i);
                                                if ((tL_authorization.flags & 1) != 0) {
                                                    sessionsActivity22.h = tL_authorization;
                                                } else if (tL_authorization.password_pending) {
                                                    arrayList.add(tL_authorization);
                                                } else {
                                                    arrayList2.add(tL_authorization);
                                                }
                                            }
                                            sessionsActivity22.s = authorizationsVar.authorization_ttl_days;
                                            sessionsActivity22.y0();
                                            g39 g39Var = sessionsActivity22.b0;
                                            if (g39Var != null) {
                                                g39Var.a();
                                            }
                                        }
                                        csa csaVar = sessionsActivity22.a;
                                        if (csaVar != null) {
                                            csaVar.f();
                                        }
                                        g39 g39Var2 = sessionsActivity22.b0;
                                        if (g39Var2 != null) {
                                            g39Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                cm.g3(new ura(sessionsActivity22, z32, (byte) 1), 2500L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        sessionsActivity22.v0(tLObject2, tL_error2, z32);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        final SessionsActivity sessionsActivity2 = this.b;
                        final boolean z3 = z;
                        cm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r5;
                                boolean z32 = z3;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                SessionsActivity sessionsActivity22 = sessionsActivity2;
                                switch (b) {
                                    case 0:
                                        ArrayList arrayList = sessionsActivity22.e;
                                        ArrayList arrayList2 = sessionsActivity22.d;
                                        sessionsActivity22.n = false;
                                        if (tL_error2 == null) {
                                            arrayList2.clear();
                                            arrayList.clear();
                                            TL_account.authorizations authorizationsVar = (TL_account.authorizations) tLObject2;
                                            int size = authorizationsVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                TLRPC.TL_authorization tL_authorization = authorizationsVar.authorizations.get(i);
                                                if ((tL_authorization.flags & 1) != 0) {
                                                    sessionsActivity22.h = tL_authorization;
                                                } else if (tL_authorization.password_pending) {
                                                    arrayList.add(tL_authorization);
                                                } else {
                                                    arrayList2.add(tL_authorization);
                                                }
                                            }
                                            sessionsActivity22.s = authorizationsVar.authorization_ttl_days;
                                            sessionsActivity22.y0();
                                            g39 g39Var = sessionsActivity22.b0;
                                            if (g39Var != null) {
                                                g39Var.a();
                                            }
                                        }
                                        csa csaVar = sessionsActivity22.a;
                                        if (csaVar != null) {
                                            csaVar.f();
                                        }
                                        g39 g39Var2 = sessionsActivity22.b0;
                                        if (g39Var2 != null) {
                                            g39Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                cm.g3(new ura(sessionsActivity22, z32, (byte) 1), 2500L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        sessionsActivity22.v0(tLObject2, tL_error2, z32);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        }), this.classGuid);
    }

    public final void x0() {
        this.Z = true;
    }

    public final void y0() {
        this.V = 0;
        this.x = -1;
        this.y = -1;
        this.terminateAllSessionsRow = -1;
        this.H = -1;
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.W = -1;
        this.ttlRow = -1;
        this.X = -1;
        if (!this.w && getMessagesController().q4.T0.f) {
            int i = this.V;
            this.T = i;
            this.V = i + 2;
            this.U = i + 1;
        }
        if (this.n) {
            if (!this.w) {
                int i2 = this.V;
                this.x = i2;
                this.V = i2 + 2;
                this.y = i2 + 1;
                return;
            }
            return;
        }
        if (this.h != null) {
            int i3 = this.V;
            this.x = i3;
            this.V = i3 + 2;
            this.y = i3 + 1;
        }
        if (this.e.isEmpty() && this.d.isEmpty()) {
            this.terminateAllSessionsRow = -1;
            this.H = -1;
            if (!this.w && this.h == null) {
                this.S = -1;
            } else {
                int i4 = this.V;
                this.V = i4 + 1;
                this.S = i4;
            }
        } else {
            int i5 = this.V;
            this.terminateAllSessionsRow = i5;
            this.V = i5 + 2;
            this.H = i5 + 1;
            this.S = -1;
        }
        if (!this.e.isEmpty()) {
            int i6 = this.V;
            int i7 = i6 + 1;
            this.V = i7;
            this.I = i6;
            this.J = i7;
            int size = this.e.size() + i7;
            this.K = size;
            this.V = size + 1;
            this.L = size;
        }
        if (!this.d.isEmpty()) {
            int i8 = this.V;
            this.V = i8 + 1;
            this.M = i8;
            ArrayList arrayList = this.f;
            if (arrayList != null && !arrayList.isEmpty()) {
                int i9 = this.V;
                this.P = i9;
                int size2 = this.f.size() + i9;
                this.V = size2;
                this.Q = size2;
            }
            int i10 = this.V;
            this.N = i10;
            this.O = this.d.size() + i10;
            int size3 = this.d.size() + this.V;
            this.V = size3 + 1;
            this.R = size3;
        } else {
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                int i11 = this.V;
                int i12 = i11 + 1;
                this.V = i12;
                this.M = i11;
                this.P = i12;
                int size4 = this.f.size() + i12;
                this.Q = size4;
                this.V = size4 + 1;
                this.R = size4;
            }
        }
        if (this.s > 0) {
            int i13 = this.V;
            this.W = i13;
            this.ttlRow = i13 + 1;
            this.V = i13 + 3;
            this.X = i13 + 2;
        }
    }
}
