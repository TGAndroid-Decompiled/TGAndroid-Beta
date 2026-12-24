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
import org.telegram.tlgen.TLMethod_account_getAuthorizations;
import org.telegram.tlgen.TLMethod_account_getWebAuthorizations;
import org.telegram.tlgen.TLMethod_account_resetAuthorization;
import org.telegram.tlgen.TLMethod_account_resetWebAuthorization;
import org.telegram.tlgen.TLMethod_account_resetWebAuthorizations;
import org.telegram.tlgen.TLMethod_account_updateConnectedBot;
import org.telegram.tlgen.TLMethod_auth_resetAuthorizations;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements tw7 {
    public int E;
    public int F;
    public int G;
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
    public boolean W;
    public boolean X;
    public dy8 Y;
    public dma a;
    public r6a b;
    public a64 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public TLRPC.TL_authorization h;
    public boolean n;
    public zla r;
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
        this.V = 0;
        this.w = i;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.qj));
        hashSet.add(Integer.valueOf(p0c.j7));
        hashSet.add(Integer.valueOf(p0c.oj));
        hashSet.add(Integer.valueOf(p0c.u6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        new po4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        dxa dxaVar = this.simpleActionBar;
        boolean z = this.w;
        if (!z) {
            dxaVar.setTitle(wi6.M0(2131751411, null));
        } else {
            dxaVar.setTitle(wi6.M0(2131742285, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 14));
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(2131231249);
        }
        this.a = new dma(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a64 a64Var = new a64(context, null);
        this.c = a64Var;
        a64Var.b();
        r6a r6aVar = new r6a((byte) 3, context, this);
        this.b = r6aVar;
        r6aVar.z1();
        this.b.setLayoutManager(new ys((byte) 16, 1, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        r6a r6aVar2 = this.b;
        r6aVar2.X1 = true;
        r6aVar2.Y1 = false;
        frameLayout.addView(r6aVar2, n6f.c(-1.0f, -1));
        frameLayout.addView(this.c, n6f.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        this.b.setItemAnimator(qe3Var);
        this.b.setOnItemClickListener(new fe9(this, (byte) 8));
        if (!z) {
            zla zlaVar = new zla(this, context);
            this.r = zlaVar;
            frameLayout.addView(zlaVar, n6f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        s0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.w0) {
            q0(true);
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.b, 16, new Class[]{fzb.class, jm5.class, kka.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        arrayList.add(new t1c(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b6));
        int i = p0c.j7;
        arrayList.add(new t1c(this.b, 262148, new Class[]{fzb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.b, 262148, new Class[]{fzb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.k6));
        arrayList.add(new t1c(this.b, 262144, new Class[]{kka.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (s1c) null, p0c.C6));
        arrayList.add(new t1c(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (s1c) null, i));
        return arrayList;
    }

    public final int i0() {
        ArrayList arrayList = this.d;
        if (arrayList.size() == 0 && this.n) {
            return 0;
        }
        return arrayList.size() + (!this.w ? 1 : 0);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_auth_resetAuthorizations(), new ula(this, (byte) 2));
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_resetWebAuthorizations(), new ula(this, (byte) 3));
    }

    public final void k0(int i, boolean[] zArr) {
        TLRPC.TL_authorization tL_authorization;
        if (getParentActivity() != null) {
            de deVar = new de(3, null, getParentActivity());
            deVar.j0 = false;
            deVar.show();
            int i2 = this.K;
            ArrayList arrayList = this.d;
            if (!this.w) {
                if (i >= i2 && i < this.L) {
                    tL_authorization = (TLRPC.TL_authorization) arrayList.get(i - i2);
                } else {
                    tL_authorization = (TLRPC.TL_authorization) this.e.get(i - this.G);
                }
                TLMethod_account_resetAuthorization tLMethod_account_resetAuthorization = new TLMethod_account_resetAuthorization();
                tLMethod_account_resetAuthorization.hash = tL_authorization.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_resetAuthorization, new lc8(this, deVar, tL_authorization, (byte) 16));
                return;
            }
            TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList.get(i - i2);
            TLMethod_account_resetWebAuthorization tLMethod_account_resetWebAuthorization = new TLMethod_account_resetWebAuthorization();
            tLMethod_account_resetWebAuthorization.hash = tL_webAuthorization.hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_resetWebAuthorization, new lc8(this, deVar, tL_webAuthorization, (byte) 17));
            if (zArr[0]) {
                pk7.u1(this.currentAccount).u(tL_webAuthorization.bot_id);
            }
        }
    }

    public final void l0(int i) {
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
                String M02 = wi6.M0(2131745137, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M02;
                String[] strArr = {wi6.G(1, "Weeks", new Object[0]), wi6.G(3, "Months", new Object[0]), wi6.G(6, "Months", new Object[0]), wi6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i8 = 0;
                while (i8 < 4) {
                    kd9 kd9Var = new kd9(getParentActivity(), null);
                    float f2 = f;
                    kd9Var.setPadding(bm.M(f), 0, bm.M(f2), 0);
                    kd9Var.setTag(Integer.valueOf(i8));
                    kd9Var.a(p0c.v0(null, p0c.a7, false), p0c.v0(null, p0c.y5, false));
                    String str2 = strArr[i8];
                    if (i6 == i8) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    kd9Var.b(str2, z3);
                    linearLayout.addView(kd9Var);
                    kd9Var.setBackground(p0c.d0(p0c.v0(null, p0c.c6, false), 2, -1));
                    kd9Var.setOnClickListener(new b09(this, alertDialog$Builder, (byte) 14));
                    i8++;
                    f = f2;
                }
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                showDialog(deVar);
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
                        TLRPC.User Z1 = pk7.u1(this.currentAccount).Z1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                        if (Z1 != null) {
                            String p = moc.p(Z1);
                            if (!TextUtils.isEmpty(p)) {
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                                append.setSpan(new clc(o40.j("https://t.me/", p), (gzb) null), 0, append.length(), 33);
                                spannableStringBuilder.append((CharSequence) append);
                            } else {
                                spannableStringBuilder.append((CharSequence) moc.r(Z1));
                            }
                        }
                    }
                    dk.f0(getParentActivity(), wi6.M0(2131754056, null), wi6.M0(2131754057, null), wi6.V(null, null, 2131754256, spannableStringBuilder), wi6.M0(2131743686, null), new sla(this, (byte) 1), this.resourceProvider, false);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                de deVar2 = alertDialog$Builder2.a;
                if (!z5) {
                    deVar2.U = wi6.M0(2131754057, null);
                    deVar2.S = wi6.M0(2131754056, null);
                    M0 = wi6.M0(2131743686, null);
                } else {
                    deVar2.U = wi6.M0(2131754047, null);
                    deVar2.S = wi6.M0(2131743676, null);
                    M0 = wi6.M0(2131751347, null);
                }
                alertDialog$Builder2.j(M0, new xla(this, (byte) 1));
                alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                showDialog(deVar2);
                TextView textView = (TextView) deVar2.d(-1);
                if (textView != null) {
                    r1c.X(textView, p0c.k7, null);
                }
            }
        } else if (i >= this.M && i < this.N) {
            if (getParentActivity() != null && (arrayList = this.f) != null && !arrayList.isEmpty()) {
                int i11 = i - this.M;
                new ni2(getParentActivity(), (TL_account.TL_connectedBot) this.f.get(i11), new cm7(this, i11, (byte) 21), this.resourceProvider).show();
            }
        } else if (((i >= this.K && i < this.L) || ((i >= this.G && i < this.H) || i == this.y)) && getParentActivity() != null) {
            ArrayList arrayList4 = this.d;
            if (!z5) {
                if (i == this.y) {
                    tL_authorization = this.h;
                    z = true;
                } else {
                    int i12 = this.K;
                    if (i >= i12 && i < this.L) {
                        tL_authorization = (TLRPC.TL_authorization) arrayList4.get(i - i12);
                    } else {
                        tL_authorization = (TLRPC.TL_authorization) this.e.get(i - this.G);
                    }
                    z = false;
                }
                if (tL_authorization != null) {
                    ama amaVar = new ama(this);
                    ?? ry0Var = new ry0(getParentActivity(), false);
                    ry0Var.Q0 = true;
                    Activity parentActivity = getParentActivity();
                    ry0Var.h1 = tL_authorization;
                    ry0Var.i1 = this;
                    ry0Var.F();
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity);
                    linearLayout2.setOrientation(1);
                    linearLayout2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    ?? imageView = new ImageView(parentActivity);
                    ry0Var.j1 = imageView;
                    imageView.setOnClickListener(new bka(ry0Var));
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    linearLayout2.addView((View) imageView, n6f.t(70, 70, 1, 0, 16, 0, 0));
                    TextView textView2 = new TextView(parentActivity);
                    xu2.r(textView2, 2, 20.0f);
                    r1c.X(textView2, p0c.A6, null);
                    textView2.setGravity(17);
                    linearLayout2.addView(textView2, n6f.t(-1, -2, 1, 21, 12, 21, 0));
                    TextView textView3 = new TextView(parentActivity);
                    r1c.X(textView3, p0c.s6, null);
                    textView3.setTextSize(2, 13.0f);
                    textView3.setGravity(17);
                    linearLayout2.addView(textView3, n6f.t(-1, -2, 1, 21, 4, 21, 21));
                    if ((tL_authorization.flags & 1) != 0) {
                        x = wi6.M0(2131747419, null);
                    } else {
                        x = wi6.x(tL_authorization.date_active, true);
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
                        i4 = p0c.O7;
                        i3 = 2131624187;
                    } else if (lowerCase2.contains("edge")) {
                        i4 = p0c.O7;
                        i3 = 2131624008;
                    } else if (lowerCase2.contains("chrome")) {
                        i4 = p0c.O7;
                        i3 = 2131623986;
                    } else if (lowerCase2.contains("firefox")) {
                        i4 = p0c.I7;
                        i3 = 2131624025;
                    } else if (!lowerCase2.contains("opera") && !lowerCase2.contains("firefox") && !lowerCase2.contains("vivaldi")) {
                        if (lowerCase.contains("ubuntu")) {
                            i4 = p0c.N7;
                            i3 = 2131624313;
                        } else if (lowerCase.contains("linux")) {
                            i4 = p0c.N7;
                            i3 = 2131624083;
                        } else if (lowerCase.contains("ios")) {
                            if (lowerCase2.contains("ipad")) {
                                i5 = 2131624074;
                            } else {
                                i5 = 2131624075;
                            }
                            i3 = i5;
                            i4 = p0c.N7;
                        } else {
                            if (lowerCase.contains("windows")) {
                                i4 = p0c.M7;
                            } else if (lowerCase.contains("macos")) {
                                i4 = p0c.M7;
                                i3 = 2131624086;
                            } else if (lowerCase.contains("android")) {
                                i4 = p0c.L7;
                                i3 = 2131623937;
                            } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                                i4 = p0c.M7;
                            } else {
                                i4 = p0c.O7;
                                i3 = 2131623986;
                            }
                            i3 = 2131624363;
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
                        i4 = p0c.O7;
                        z4 = false;
                    }
                    ShapeDrawable I = p0c.I(bm.M(42.0f), p0c.v0(null, i4, false));
                    n1c M3 = r1c.M(i4);
                    imageView.setBackground(I);
                    r1c.j(imageView, I, M3, null, null);
                    if (z4) {
                        imageView.f(i3, 50, 50, new int[]{0, p0c.v0(null, i4, false)});
                    } else {
                        imageView.setImageDrawable(ry0Var.getContext().getDrawable(i3));
                    }
                    c02 c02Var = new c02(parentActivity, false);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(tL_authorization.app_name);
                    sb2.append(" ");
                    sb2.append(tL_authorization.app_version);
                    ((TextView) c02Var.d).setText(sb2);
                    Drawable mutate = parentActivity.getDrawable(2131231799).mutate();
                    View view = c02Var.c;
                    int i13 = p0c.g6;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    r1c.x((ImageView) view, mutate, i13, null, mode);
                    ((ImageView) view).setImageDrawable(mutate);
                    ((TextView) c02Var.e).setText(wi6.M0(2131754207, null));
                    linearLayout2.addView(c02Var);
                    if (tL_authorization.sim_bind_primary) {
                        c02 c02Var2 = new c02(parentActivity, false);
                        ((TextView) c02Var2.d).setText(wi6.M0(2131744888, null));
                        Drawable mutate2 = parentActivity.getDrawable(2131232313).mutate();
                        View view2 = c02Var2.c;
                        r1c.x((ImageView) view2, mutate2, i13, null, mode);
                        ((ImageView) view2).setImageDrawable(mutate2);
                        ((TextView) c02Var2.e).setText(wi6.M0(2131744887, null));
                        linearLayout2.addView(c02Var2);
                        c02Var.b = true;
                        c02Var = c02Var2;
                    }
                    if (tL_authorization.country.length() != 0) {
                        c02 c02Var3 = new c02(parentActivity, false);
                        ((TextView) c02Var3.d).setText(tL_authorization.country);
                        Drawable mutate3 = parentActivity.getDrawable(2131232223).mutate();
                        View view3 = c02Var3.c;
                        r1c.x((ImageView) view3, mutate3, i13, null, mode);
                        ((ImageView) view3).setImageDrawable(mutate3);
                        ((TextView) c02Var3.e).setText(wi6.M0(2131748426, null));
                        c02Var3.setOnClickListener(new cka(ry0Var, tL_authorization));
                        c02Var3.setOnLongClickListener(new dka(ry0Var, tL_authorization));
                        int i14 = p0c.c6;
                        tx9 d0 = p0c.d0(p0c.v0(null, i14, false), 2, -1);
                        n1c M4 = r1c.M(i14);
                        c02Var3.setBackground(d0);
                        r1c.j(c02Var3, d0, null, M4, null);
                        linearLayout2.addView(c02Var3);
                        c02Var.b = true;
                        c02Var = c02Var3;
                    }
                    if (tL_authorization.ip.length() != 0) {
                        c02 c02Var4 = new c02(parentActivity, false);
                        ((TextView) c02Var4.d).setText(tL_authorization.ip);
                        Drawable mutate4 = parentActivity.getDrawable(2131232208).mutate();
                        View view4 = c02Var4.c;
                        r1c.x((ImageView) view4, mutate4, i13, null, mode);
                        ((ImageView) view4).setImageDrawable(mutate4);
                        ((TextView) c02Var4.e).setText(wi6.M0(2131748774, null));
                        c02Var4.setOnClickListener(new eka(ry0Var, tL_authorization));
                        c02Var4.setOnLongClickListener(new fka(ry0Var, tL_authorization));
                        int i15 = p0c.c6;
                        tx9 d02 = p0c.d0(p0c.v0(null, i15, false), 2, -1);
                        n1c M5 = r1c.M(i15);
                        c02Var4.setBackground(d02);
                        r1c.j(c02Var4, d02, null, M5, null);
                        linearLayout2.addView(c02Var4);
                        z2 = true;
                        c02Var.b = true;
                        c02Var = c02Var4;
                    } else {
                        z2 = true;
                    }
                    int i16 = tL_authorization.api_id;
                    if (i16 != 2040 && i16 != 2496) {
                        c02 c02Var5 = new c02(parentActivity, z2);
                        ((TextView) c02Var5.d).setText(wi6.M0(2131754708, null));
                        Drawable mutate5 = parentActivity.getDrawable(2131232369).mutate();
                        View view5 = c02Var5.c;
                        r1c.x((ImageView) view5, mutate5, i13, null, mode);
                        ((ImageView) view5).setImageDrawable(mutate5);
                        ((Switch) c02Var5.f).c(!tL_authorization.encrypted_requests_disabled, false);
                        int i17 = p0c.c6;
                        tx9 d03 = p0c.d0(p0c.v0(null, i17, false), 7, -1);
                        n1c M6 = r1c.M(i17);
                        c02Var5.setBackground(d03);
                        r1c.j(c02Var5, d03, null, M6, null);
                        c02Var5.setOnClickListener(new gka(ry0Var, c02Var5, tL_authorization));
                        c02Var.b = true;
                        ((TextView) c02Var5.e).setText(wi6.M0(2131754707, null));
                        linearLayout2.addView(c02Var5);
                        c02Var = c02Var5;
                    }
                    if (tL_authorization.api_id != 22) {
                        c02 c02Var6 = new c02(parentActivity, true);
                        ((TextView) c02Var6.d).setText(wi6.M0(2131754710, null));
                        Drawable mutate6 = parentActivity.getDrawable(2131232097).mutate();
                        View view6 = c02Var6.c;
                        r1c.x((ImageView) view6, mutate6, i13, null, mode);
                        ((ImageView) view6).setImageDrawable(mutate6);
                        ((Switch) c02Var6.f).c(!tL_authorization.call_requests_disabled, false);
                        int i18 = p0c.c6;
                        tx9 d04 = p0c.d0(p0c.v0(null, i18, false), 7, -1);
                        n1c M7 = r1c.M(i18);
                        c02Var6.setBackground(d04);
                        r1c.j(c02Var6, d04, null, M7, null);
                        c02Var6.setOnClickListener(new hka(ry0Var, c02Var6, tL_authorization));
                        c02Var.b = true;
                        ((TextView) c02Var6.e).setText(wi6.M0(2131754709, null));
                        linearLayout2.addView(c02Var6);
                    }
                    if (!z) {
                        TextView textView4 = new TextView(parentActivity);
                        textView4.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                        textView4.setGravity(17);
                        textView4.setTextSize(1, 14.0f);
                        textView4.setTypeface(bm.o());
                        textView4.setText(wi6.M0(2131743682, null));
                        r1c.X(textView4, p0c.Bi, null);
                        int M8 = bm.M(24.0f);
                        int i19 = p0c.ea;
                        int v0 = p0c.v0(null, i19, false);
                        int i20 = p0c.X5;
                        int p2 = fp2.p(p0c.v0(null, i20, false), 120);
                        tx9 h0 = p0c.h0(M8, M8, M8, M8, v0, p2, p2);
                        n1c M9 = r1c.M(i19);
                        n1c g = r1c.g(i20, 120);
                        textView4.setBackground(h0);
                        r1c.j(textView4, h0, M9, g, null);
                        linearLayout2.addView(textView4, n6f.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                        textView4.setOnClickListener(new ika(ry0Var, amaVar, tL_authorization, this));
                    }
                    ScrollView scrollView = new ScrollView(parentActivity);
                    scrollView.addView(linearLayout2);
                    ry0Var.N = scrollView;
                    ry0Var.show();
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
            boolean[] zArr = new boolean[1];
            de deVar3 = alertDialog$Builder3.a;
            if (!z5) {
                deVar3.U = wi6.M0(2131743681, null);
                deVar3.S = wi6.M0(2131754058, null);
                charSequence = wi6.M0(2131743686, null);
            } else {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList4.get(i - this.K);
                deVar3.U = wi6.a0("TerminateWebSessionText", null, 2131743678, tL_webAuthorization.domain);
                deVar3.S = wi6.M0(2131743677, null);
                CharSequence M03 = wi6.M0(2131751347, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                TLRPC.User Z12 = pk7.u1(this.currentAccount).Z1(Long.valueOf(tL_webAuthorization.bot_id));
                if (Z12 != null) {
                    str = moc.k(Z12, true);
                } else {
                    str = "";
                }
                dj2 dj2Var = new dj2(getParentActivity(), 1);
                dj2Var.setBackgroundDrawable(p0c.L0(false));
                dj2Var.e(wi6.a0("TerminateWebSessionStop", null, 2131743679, str), "", false, false, false);
                if (wi6.a0) {
                    M = bm.M(16.0f);
                } else {
                    M = bm.M(8.0f);
                }
                if (wi6.a0) {
                    M2 = bm.M(8.0f);
                } else {
                    M2 = bm.M(16.0f);
                }
                dj2Var.setPadding(M, 0, M2, 0);
                frameLayout.addView(dj2Var, n6f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                dj2Var.setOnClickListener(new xe(zArr, (byte) 13));
                deVar3.H = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            }
            alertDialog$Builder3.j(charSequence, new wf(this, i, zArr, (byte) 16));
            alertDialog$Builder3.g(wi6.M0(2131752564, null), null);
            showDialog(deVar3);
            TextView textView5 = (TextView) deVar3.d(-1);
            if (textView5 != null) {
                r1c.X(textView5, p0c.k7, null);
            }
        }
    }

    public final void m0() {
        e51.a(this.currentAccount).b();
    }

    public final void n0(Boolean bool) {
        ArrayList arrayList;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            TLMethod_account_updateConnectedBot tLMethod_account_updateConnectedBot = new TLMethod_account_updateConnectedBot();
            tLMethod_account_updateConnectedBot.bot = pk7.u1(this.currentAccount).q1(((TL_account.TL_connectedBot) this.f.get(0)).bot_id);
            tLMethod_account_updateConnectedBot.deleted = true;
            tLMethod_account_updateConnectedBot.recipients = new TL_account.TL_inputBusinessBotRecipients();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_updateConnectedBot, new ula(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_auth_resetAuthorizations(), new ula(this, (byte) 1));
    }

    @Override
    public final void onBecomeFullyHidden() {
        zla zlaVar = this.r;
        if (zlaVar != null) {
            zlaVar.d(0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        s0();
        q0(false);
        if (!this.w) {
            e51.a(this.currentAccount).c(new sla(this, (byte) 0));
        }
        xw7.f(this.currentAccount).b(this, xw7.w0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.f(this.currentAccount).n(this, xw7.w0);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        zla zlaVar = this.r;
        if (zlaVar != null) {
            zlaVar.setTranslationY(-i4);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        zla zlaVar = this.r;
        if (zlaVar != null) {
            zlaVar.d(0, true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() != null && i == 34) {
            if (iArr.length > 0 && iArr[0] == 0) {
                wb1.j0(getParentActivity(), 2, new cma(this));
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = bm.W2(wi6.M0(2131746095, null));
            alertDialog$Builder.j(wi6.M0(2131746893, null), new xla(this, (byte) 0));
            alertDialog$Builder.g(wi6.M0(2131751728, null), null);
            int i2 = p0c.F5;
            alertDialog$Builder.l(2131624121, 72, p0c.v0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        dma dmaVar = this.a;
        if (dmaVar != null) {
            dmaVar.f();
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.X = true;
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt instanceof ema) {
                    ((ema) childAt).b.invalidate();
                }
            }
        }
    }

    public final void p0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.n = false;
        if (tL_error == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            TL_account.webAuthorizations webauthorizations = (TL_account.webAuthorizations) tLObject;
            pk7.u1(this.currentAccount).m4(webauthorizations.users, false);
            arrayList.addAll(webauthorizations.authorizations);
            s0();
        }
        dma dmaVar = this.a;
        if (dmaVar != null) {
            dmaVar.f();
        }
        dy8 dy8Var = this.Y;
        if (dy8Var != null) {
            dy8Var.a();
        }
        int i = this.V;
        if (i > 0) {
            int i2 = i - 1;
            this.V = i2;
            if (i2 > 0) {
                bm.h3(new vla(this, z, (byte) 0), 2500L);
            }
        }
    }

    public final void q0(final boolean z) {
        if (this.n) {
            return;
        }
        if (!z) {
            this.n = true;
        }
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getAuthorizations(), new RequestDelegate(this) {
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
                            bm.g3(new Runnable() {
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
                                                sessionsActivity2.s0();
                                                dy8 dy8Var = sessionsActivity2.Y;
                                                if (dy8Var != null) {
                                                    dy8Var.a();
                                                }
                                            }
                                            dma dmaVar = sessionsActivity2.a;
                                            if (dmaVar != null) {
                                                dmaVar.f();
                                            }
                                            dy8 dy8Var2 = sessionsActivity2.Y;
                                            if (dy8Var2 != null) {
                                                dy8Var2.a();
                                            }
                                            int i2 = sessionsActivity2.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.V = i3;
                                                if (i3 > 0) {
                                                    bm.h3(new vla(sessionsActivity2, z3, (byte) 1), 2500L);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            sessionsActivity2.p0(tLObject2, tL_error2, z3);
                                            return;
                                    }
                                }
                            });
                            return;
                        default:
                            final SessionsActivity sessionsActivity2 = this.b;
                            final boolean z3 = z;
                            bm.g3(new Runnable() {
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
                                                sessionsActivity22.s0();
                                                dy8 dy8Var = sessionsActivity22.Y;
                                                if (dy8Var != null) {
                                                    dy8Var.a();
                                                }
                                            }
                                            dma dmaVar = sessionsActivity22.a;
                                            if (dmaVar != null) {
                                                dmaVar.f();
                                            }
                                            dy8 dy8Var2 = sessionsActivity22.Y;
                                            if (dy8Var2 != null) {
                                                dy8Var2.a();
                                            }
                                            int i2 = sessionsActivity22.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.V = i3;
                                                if (i3 > 0) {
                                                    bm.h3(new vla(sessionsActivity22, z32, (byte) 1), 2500L);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            sessionsActivity22.p0(tLObject2, tL_error2, z32);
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
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getWebAuthorizations(), new RequestDelegate(this) {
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
                        bm.g3(new Runnable() {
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
                                            sessionsActivity22.s0();
                                            dy8 dy8Var = sessionsActivity22.Y;
                                            if (dy8Var != null) {
                                                dy8Var.a();
                                            }
                                        }
                                        dma dmaVar = sessionsActivity22.a;
                                        if (dmaVar != null) {
                                            dmaVar.f();
                                        }
                                        dy8 dy8Var2 = sessionsActivity22.Y;
                                        if (dy8Var2 != null) {
                                            dy8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                bm.h3(new vla(sessionsActivity22, z32, (byte) 1), 2500L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        sessionsActivity22.p0(tLObject2, tL_error2, z32);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        final SessionsActivity sessionsActivity2 = this.b;
                        final boolean z3 = z;
                        bm.g3(new Runnable() {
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
                                            sessionsActivity22.s0();
                                            dy8 dy8Var = sessionsActivity22.Y;
                                            if (dy8Var != null) {
                                                dy8Var.a();
                                            }
                                        }
                                        dma dmaVar = sessionsActivity22.a;
                                        if (dmaVar != null) {
                                            dmaVar.f();
                                        }
                                        dy8 dy8Var2 = sessionsActivity22.Y;
                                        if (dy8Var2 != null) {
                                            dy8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                bm.h3(new vla(sessionsActivity22, z32, (byte) 1), 2500L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        sessionsActivity22.p0(tLObject2, tL_error2, z32);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        }), this.classGuid);
    }

    public final void r0() {
        this.W = true;
    }

    public final void s0() {
        this.S = 0;
        this.x = -1;
        this.y = -1;
        this.terminateAllSessionsRow = -1;
        this.E = -1;
        this.F = -1;
        this.G = -1;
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
        this.T = -1;
        this.ttlRow = -1;
        this.U = -1;
        if (!this.w && getMessagesController().n4.Y0.f) {
            int i = this.S;
            this.Q = i;
            this.S = i + 2;
            this.R = i + 1;
        }
        if (this.n) {
            if (!this.w) {
                int i2 = this.S;
                this.x = i2;
                this.S = i2 + 2;
                this.y = i2 + 1;
                return;
            }
            return;
        }
        if (this.h != null) {
            int i3 = this.S;
            this.x = i3;
            this.S = i3 + 2;
            this.y = i3 + 1;
        }
        if (this.e.isEmpty() && this.d.isEmpty()) {
            this.terminateAllSessionsRow = -1;
            this.E = -1;
            if (!this.w && this.h == null) {
                this.P = -1;
            } else {
                int i4 = this.S;
                this.S = i4 + 1;
                this.P = i4;
            }
        } else {
            int i5 = this.S;
            this.terminateAllSessionsRow = i5;
            this.S = i5 + 2;
            this.E = i5 + 1;
            this.P = -1;
        }
        if (!this.e.isEmpty()) {
            int i6 = this.S;
            int i7 = i6 + 1;
            this.S = i7;
            this.F = i6;
            this.G = i7;
            int size = this.e.size() + i7;
            this.H = size;
            this.S = size + 1;
            this.I = size;
        }
        if (!this.d.isEmpty()) {
            int i8 = this.S;
            this.S = i8 + 1;
            this.J = i8;
            ArrayList arrayList = this.f;
            if (arrayList != null && !arrayList.isEmpty()) {
                int i9 = this.S;
                this.M = i9;
                int size2 = this.f.size() + i9;
                this.S = size2;
                this.N = size2;
            }
            int i10 = this.S;
            this.K = i10;
            this.L = this.d.size() + i10;
            int size3 = this.d.size() + this.S;
            this.S = size3 + 1;
            this.O = size3;
        } else {
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                int i11 = this.S;
                int i12 = i11 + 1;
                this.S = i12;
                this.J = i11;
                this.M = i12;
                int size4 = this.f.size() + i12;
                this.N = size4;
                this.S = size4 + 1;
                this.O = size4;
            }
        }
        if (this.s > 0) {
            int i13 = this.S;
            this.T = i13;
            this.ttlRow = i13 + 1;
            this.S = i13 + 3;
            this.U = i13 + 2;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
