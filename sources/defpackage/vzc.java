package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class vzc extends qec {
    public String E;
    public int F;
    public TextView G;
    public FrameLayout H;
    public TextView I;
    public int K;
    public Runnable L;
    public boolean M;
    public hdb N;
    public l7 O;
    public TextView P;
    public ImageView Q;
    public ClipboardManager U;
    public FrameLayout W;
    public ImageView X;
    public ShapeDrawable Y;
    public int Z;
    public o51 a0;
    public int b0;
    public int c0;
    public int d0;
    public TL_wallet.nftItem e;
    public a49 e0;
    public String f;
    public boolean h;
    public ql4 n;
    public boolean r;
    public l0a x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final rw2 J = new rw2(this, (byte) 6);
    public boolean R = true;
    public boolean S = true;
    public boolean T = true;
    public final c29 V = new c29(this, (byte) 1);

    public static void c0(View view, boolean z, boolean z2) {
        float f;
        float f2;
        view.animate().cancel();
        view.setEnabled(z);
        if (z) {
            f2 = 1.0f;
            f = 1.0f;
        } else {
            f = 0.0f;
            f2 = 0.5f;
        }
        int i = 0;
        if (!z2) {
            view.setAlpha(f);
            view.setScaleX(f2);
            view.setScaleY(f2);
            if (!z) {
                i = 8;
            }
            view.setVisibility(i);
            return;
        }
        view.setVisibility(0);
        view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(q53.h).withEndAction(new a88((byte) 29, view, z)).start();
    }

    public static boolean d0(TLRPC.User user) {
        if (user != null && !user.bot && !user.self && !ogc.z(user) && !ogc.C(user.id)) {
            return true;
        }
        return false;
    }

    public static String k0(String str) {
        Uri m1 = cwc.m1(str);
        if ("ton".equalsIgnoreCase(m1.getScheme())) {
            if ("transfer".equalsIgnoreCase(m1.getAuthority()) && m1.getPathSegments().size() == 1) {
                String str2 = m1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        } else if (!cwc.w0(m1)) {
            return null;
        } else {
            String n1 = cwc.n1(m1);
            if (n1 != null) {
                return "@".concat(n1);
            }
            String queryParameter = m1.getQueryParameter("to");
            if (TextUtils.isEmpty(queryParameter)) {
                return null;
            }
            if (!queryParameter.startsWith("@") && !queryParameter.matches("[a-zA-Z0-9_]{1,32}")) {
                if (!WalletEngine2.isValidRecipientAddress(queryParameter)) {
                    return null;
                }
                return queryParameter;
            }
            if (queryParameter.startsWith("@")) {
                queryParameter = queryParameter.substring(1);
            }
            if (TextUtils.isEmpty(queryParameter)) {
                return null;
            }
            return "@".concat(queryParameter);
        }
    }

    @Override
    public final void Y(ArrayList arrayList, oec oecVar) {
        float f;
        ArrayList arrayList2;
        int i;
        int i2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        if (this.N != null) {
            arrayList.add(fdc.E(gl.M(4.0f)));
            oecVar.V();
            arrayList.add(fdc.v(ve6.M0(2131742663, null)));
            hdb hdbVar = this.N;
            fdc fdcVar = new fdc(-1);
            fdcVar.c = hdbVar;
            fdcVar.A = 50;
            arrayList.add(fdcVar);
            oecVar.U();
            String trim = this.O.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f8 = 12.0f;
            if (this.y != null) {
                if (this.H == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(ctb.f0(getThemedColor(ctb.i6), 2, -1));
                    boolean z = ve6.a0;
                    if (z) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    ImageView imageView = new ImageView(getParentActivity());
                    this.X = imageView;
                    ShapeDrawable K = ctb.K(gl.M(46.0f), getThemedColor(ctb.Fi));
                    this.Y = K;
                    imageView.setImageDrawable(new co2(K, getParentActivity().getResources().getDrawable(2131231836).mutate()));
                    int i3 = i2 | 16;
                    if (z) {
                        f2 = 0.0f;
                    } else {
                        f2 = 11.0f;
                    }
                    if (z) {
                        f3 = 11.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    frameLayout.addView(imageView, uxe.d(46, 46.0f, i3, f2, 0.0f, f3, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.G = textView;
                    of4.v(16.0f, 2131742741, 1, textView, null);
                    aub.X(textView, ctb.G6, getResourceProvider());
                    textView.setTypeface(gl.o());
                    textView.setSingleLine();
                    textView.setGravity(i2);
                    if (z) {
                        f4 = 16.0f;
                    } else {
                        f4 = 72.0f;
                    }
                    if (z) {
                        f5 = 72.0f;
                    } else {
                        f5 = 16.0f;
                    }
                    frameLayout.addView(textView, uxe.d(-1, 24.0f, 48, f4, 8.0f, f5, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.I = textView2;
                    textView2.setTextSize(1, 14.0f);
                    aub.X(this.I, ctb.y6, getResourceProvider());
                    this.I.setSingleLine();
                    this.I.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    this.I.setGravity(i2);
                    TextView textView3 = this.I;
                    if (z) {
                        f6 = 16.0f;
                    } else {
                        f6 = 72.0f;
                    }
                    if (z) {
                        f7 = 72.0f;
                    } else {
                        f7 = 16.0f;
                    }
                    frameLayout.addView(textView3, uxe.d(-1, 22.0f, 48, f6, 32.0f, f7, 0.0f));
                    frameLayout.setOnClickListener(new qzc(this, (byte) 0));
                    this.H = frameLayout;
                }
                TextView textView4 = this.G;
                String str = this.E;
                if (str == null) {
                    str = ve6.M0(2131742741, null);
                }
                textView4.setText(str);
                this.I.setText(this.y);
                arrayList.add(fdc.E(gl.M(12.0f)));
                oecVar.V();
                FrameLayout frameLayout2 = this.H;
                fdc fdcVar2 = new fdc(-1);
                fdcVar2.c = frameLayout2;
                fdcVar2.A = 60;
                arrayList.add(fdcVar2);
                oecVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = ov6.d0(this.currentAccount).j1;
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList3.get(i4);
                    i4++;
                    float f9 = f8;
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.TL_topPeer) obj).peer.user_id));
                    if (d0(X1) && hashSet.add(Long.valueOf(X1.id))) {
                        arrayList2.add(X1);
                    }
                    f8 = f9;
                }
                f = f8;
                ArrayList arrayList4 = this.s;
                int size2 = arrayList4.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList4.get(i5);
                    i5++;
                    TLRPC.User user = (TLRPC.User) obj2;
                    if (hashSet.add(Long.valueOf(user.id))) {
                        arrayList2.add(user);
                    }
                }
            } else {
                f = 12.0f;
                arrayList2 = this.w;
            }
            int size3 = arrayList2.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size3) {
                Object obj3 = arrayList2.get(i7);
                i7++;
                TLRPC.User user2 = (TLRPC.User) obj3;
                if (i6 == 0) {
                    arrayList.add(fdc.E(gl.M(f)));
                    oecVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        pp1.o(2131746089, null, arrayList);
                    }
                }
                fdc x = fdc.x(user2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    x.m = gl.s0(user2.first_name, user2.last_name, trim);
                    String p = ogc.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = gl.s0(m00.i("@", p), null, "@".concat(trim));
                    }
                    x.G = new lq7(user2, x.m, x.n);
                }
                arrayList.add(x);
                i6++;
            }
            if (this.M) {
                if (i6 == 0) {
                    arrayList.add(fdc.E(gl.M(f)));
                    oecVar.V();
                }
                if (this.E != null) {
                    i = 1;
                } else {
                    i = 3;
                }
                for (int i8 = 0; i8 < i; i8++) {
                    arrayList.add(fdc.q((-1) - i8, 18));
                }
            }
            if (i6 > 0 || this.M) {
                oecVar.U();
            }
            if (!this.M && i6 <= 0 && !TextUtils.isEmpty(lowerCase)) {
                arrayList.add(r22.i(ve6.a0(null, null, 2131742648, lowerCase), ve6.M0(2131745521, null)));
            }
        }
    }

    @Override
    public final CharSequence Z() {
        int i;
        if (this.e == null) {
            i = 2131742643;
        } else {
            i = 2131742544;
        }
        return ve6.M0(i, null);
    }

    @Override
    public final void a0(fdc fdcVar, View view) {
        Object obj = fdcVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            vi7.a0(i).a.c(new lm0(i, user.id, (byte) 2));
            gl.u1(this.O);
            l0(null, user);
        }
    }

    @Override
    public final boolean b0(fdc fdcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.x1();
        this.a.setPadding(0, 0, 0, gl.M(68.0f));
        this.a.setClipToPadding(false);
        va vaVar = this.a;
        vaVar.g3.r = false;
        vaVar.j(new w5b(this, (byte) 13));
        hdb hdbVar = new hdb((byte) 9, context, this);
        this.U = (ClipboardManager) context.getSystemService("clipboard");
        l7 l7Var = new l7(context);
        this.O = l7Var;
        aub.X(l7Var, ctb.G6, getResourceProvider());
        l7 l7Var2 = this.O;
        wtb K = aub.K(0.72f, ctb.H6);
        aub.n(l7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        boolean z = true;
        this.O.setTextSize(1, 16.0f);
        this.O.setHint(ve6.M0(2131742840, null));
        this.O.setSingleLine(true);
        this.O.setBackground(null);
        this.O.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        this.O.setClipToPadding(true);
        this.O.setCursorWidth(1.5f);
        this.O.setGravity(16);
        this.O.setInputType(524289);
        this.O.setImeOptions(33554437);
        hdbVar.addView(this.O, uxe.d(-1, -1.0f, 119, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setText(ve6.M0(2131742678, null));
        TextView textView2 = this.P;
        int i = ctb.n6;
        aub.X(textView2, i, getResourceProvider());
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(gl.o());
        this.P.setGravity(17);
        int p1 = ctb.p1(0.1f, getThemedColor(i));
        TextView textView3 = this.P;
        int M = gl.M(16.0f);
        int p12 = ctb.p1(0.18f, getThemedColor(i));
        aub.R(textView3, ctb.i0(M, M, M, M, p1, p12, p12), aub.K(0.1f, i), aub.K(0.18f, i), getResourceProvider());
        this.P.setOnClickListener(new qzc(this, (byte) 2));
        f4f.b(this.P, 0.04f, 1.2f);
        hdbVar.addView(this.P, uxe.d(58, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.O.addTextChangedListener(new vk6(this, (byte) 27));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.Q.setImageResource(2131232697);
        aub.s(this.Q, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        aub.R(this.Q, ctb.f0(ctb.p1(0.12f, getThemedColor(i)), 1, -1), null, aub.K(0.12f, i), getResourceProvider());
        this.Q.setContentDescription(ve6.M0(2131742650, null));
        this.Q.setOnClickListener(new qzc(this, (byte) 3));
        hdbVar.addView(this.Q, uxe.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        j0(false);
        this.N = hdbVar;
        l0a l0aVar = new l0a(true);
        this.x = l0aVar;
        l0aVar.a = new qu8(this, (byte) 22);
        getNotificationCenter().b(this.J, nr7.S0);
        ov6.d0(this.currentAccount).P0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        vi7.a0(i2).a.c(new zs(i2, 0, new tzc(this), (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setPadding(gl.M(14.0f), gl.M(10.0f), gl.M(14.0f), gl.M(10.0f));
        int themedColor = getThemedColor(ctb.a7);
        this.W.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ctb.p1(0.0f, themedColor), themedColor, themedColor}));
        o51 o51Var = new o51(getResourceProvider(), context, true);
        o51Var.setRoundRadius(24);
        this.a0 = o51Var;
        o51Var.setText(ve6.M0(2131742797, null));
        this.a0.setEnabled(false);
        this.a0.setOnClickListener(new qzc(this, (byte) 1));
        o51 o51Var2 = this.a0;
        if (o51Var2 != null) {
            if (this.y == null) {
                z = false;
            }
            o51Var2.setEnabled(z);
        }
        this.W.addView(this.a0, uxe.e(-1, 48, 119));
        ((FrameLayout) this.fragmentView).addView(this.W, uxe.e(-1, 68, 87));
        n0();
        this.a.g3.O(false);
        return this.fragmentView;
    }

    public final void e0(String str) {
        String k0 = k0(str);
        if (!this.isFinished && this.O != null && k0 != null) {
            if (k0.startsWith("@")) {
                int i = this.currentAccount;
                fg7.s1(i).a2().a(k0.substring(1), null, new uq0(i, new rzc(this, (byte) 1), (byte) 6));
                return;
            }
            this.O.setText(k0);
            l7 l7Var = this.O;
            l7Var.setSelection(l7Var.length());
            gl.u1(this.O);
            l0(k0, null);
        }
    }

    public final void f0(int i, String str) {
        this.L = null;
        int i2 = this.currentAccount;
        uq0 uq0Var = new uq0(this, i, (byte) 7);
        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
        performapirequest.endpoint = "/api/v3/dns/records";
        performapirequest.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.F = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new hc((byte) 0), new tf2(str, uq0Var, (byte) 21), fg7.s1(i2).s3, 0);
    }

    public final void g0(c cVar, TLRPC.User user, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
        this.n = null;
        if (this.r) {
            return;
        }
        this.a0.setLoading(false);
        if (wallettransaction != null && c.b(this.f, cVar.y())) {
            if (user != null) {
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
                wallettransactionpeeruser.user_id = user.id;
                wallettransactionpeeruser.address = str;
                wallettransaction.peer = wallettransactionpeeruser;
            }
            cwc.K0(getParentActivity(), this.currentAccount, wallettransaction, new qw1(this, cVar, user, str, (byte) 2), new g9b(this, (byte) 14), null, null, getResourceProvider());
            return;
        }
        this.h = false;
        p31 b0 = p31.b0(this);
        if (str2 == null) {
            str2 = ve6.M0(2131742815, null);
        }
        b0.f0(str2, false);
    }

    public final void h0() {
        if (getParentActivity() != null && this.e0 == null && this.Q != null) {
            gl.u1(this.O);
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.e0 = a49.k(this, this.Q, new rb((byte) 15), new rzc(this, (byte) 0), new szc(this, (byte) 0));
            }
        }
    }

    public final void i0(String str) {
        String r;
        String p;
        ArrayList arrayList = this.w;
        arrayList.clear();
        if (!TextUtils.isEmpty(str) && this.y == null && this.E == null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = getMessagesController().K;
            int size = arrayList2.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                if (dialog != null && dialog.id > 0) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(dialog.id));
                    if (d0(X1) && (((r = ogc.r(X1)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = ogc.p(X1)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
                        if (hashSet.add(Long.valueOf(X1.id))) {
                            arrayList.add(X1);
                        }
                    }
                }
            }
            ArrayList arrayList3 = this.x.e;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                TLObject tLObject = (TLObject) obj2;
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (d0(user) && hashSet.add(Long.valueOf(user.id))) {
                        arrayList.add(user);
                    }
                }
            }
            va vaVar = this.a;
            if (vaVar != null) {
                vaVar.g3.O(true);
                return;
            }
            return;
        }
        va vaVar2 = this.a;
        if (vaVar2 != null) {
            vaVar2.g3.O(true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        if (!this.r && this.O != null && this.Q != null) {
            ClipboardManager clipboardManager = this.U;
            if (clipboardManager != null) {
                this.T = clipboardManager.hasPrimaryClip();
            } else {
                this.T = false;
            }
            o0(z);
        }
    }

    public final void l0(String str, TLRPC.User user) {
        String str2;
        nzc nzcVar;
        if (this.e == null) {
            if (user != null) {
                nzcVar = new nzc(user);
            } else {
                nzc nzcVar2 = new nzc(str);
                if (TextUtils.equals(str, this.y)) {
                    str2 = this.E;
                } else {
                    str2 = null;
                }
                nzcVar2.z0(str2);
                nzcVar = nzcVar2;
            }
            presentFragment(nzcVar);
        } else if (this.h) {
        } else {
            this.h = true;
            this.a0.setLoading(true);
            c D = c.D(this.currentAccount);
            lq7 lq7Var = new lq7(this, D, user, false, (byte) 17);
            if (user != null) {
                D.n0(user, new td7(this, lq7Var, (byte) 20));
            } else {
                lq7Var.a(str);
            }
        }
    }

    public final void m0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.D(this.currentAccount).y();
    }

    public final void n0() {
        int max = Math.max(0, this.c0 - this.b0);
        va vaVar = this.a;
        if (vaVar != null) {
            vaVar.setPadding(0, 0, 0, gl.M(68.0f) + this.b0 + max);
            this.a.setClipToPadding(false);
        }
        FrameLayout frameLayout = this.W;
        if (frameLayout != null) {
            frameLayout.setPadding(gl.M(14.0f), gl.M(10.0f), gl.M(14.0f), gl.M(10.0f) + this.b0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.W.getLayoutParams();
            layoutParams.height = gl.M(68.0f) + this.b0;
            this.W.setLayoutParams(layoutParams);
            if (this.d0 != max) {
                this.W.animate().cancel();
                this.W.animate().translationY(-max).setDuration(320L).setInterpolator(q53.h).start();
                this.d0 = max;
            }
        }
    }

    public final void o0(boolean z) {
        boolean z2;
        float f;
        if (this.Q != null) {
            boolean z3 = false;
            if (this.O.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && this.T) {
                z3 = true;
            }
            if (this.R != z3 || !z) {
                this.R = z3;
                c0(this.P, z3, z);
            }
            if (this.S != z2 || !z) {
                this.S = z2;
                c0(this.Q, z2, z);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O.getLayoutParams();
            if (this.R) {
                f = 128.0f;
            } else if (this.S) {
                f = 60.0f;
            } else {
                f = 8.0f;
            }
            int M = gl.M(f);
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.O.setLayoutParams(layoutParams);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        a49 a49Var = this.e0;
        if (a49Var != null) {
            if (z) {
                a49Var.e();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onFragmentDestroy() {
        this.r = true;
        a49 a49Var = this.e0;
        if (a49Var != null) {
            a49Var.g();
            gl.C2(this.e0);
            this.e0 = null;
        }
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.V);
        }
        TextView textView = this.P;
        if (textView != null) {
            textView.animate().cancel();
        }
        ImageView imageView = this.Q;
        if (imageView != null) {
            imageView.animate().cancel();
        }
        if (this.F != 0) {
            getConnectionsManager().cancelRequest(this.F, true);
        }
        FrameLayout frameLayout = this.W;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
        }
        getNotificationCenter().n(this.J, nr7.S0);
        Runnable runnable = this.L;
        if (runnable != null) {
            gl.r(runnable);
        }
        ql4 ql4Var = this.n;
        if (ql4Var != null) {
            ql4Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.b0 = i4;
        n0();
    }

    @Override
    public final e8d onInsetsInternal(View view, e8d e8dVar) {
        this.c0 = e8dVar.a.f(8).d;
        return super.onInsetsInternal(view, e8dVar);
    }

    @Override
    public final void onPause() {
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.V);
        }
        a49 a49Var = this.e0;
        if (a49Var != null) {
            a49Var.g();
            gl.C2(this.e0);
            this.e0 = null;
        }
        super.onPause();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResultFragment(i, strArr, iArr);
        if (i == 44 && getParentActivity() != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                h0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = gl.T2(ve6.M0(2131746222, null));
            alertDialog$Builder.j(ve6.M0(2131747019, null), new tzc(this));
            alertDialog$Builder.g(ve6.M0(2131751729, null), null);
            int i2 = ctb.L5;
            alertDialog$Builder.l(2131624119, 72, ctb.w0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            c29 c29Var = this.V;
            clipboardManager.removePrimaryClipChangedListener(c29Var);
            this.U.addPrimaryClipChangedListener(c29Var);
        }
        j0(true);
    }

    @Override
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.W;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(ctb.a7)) != this.Z) {
                this.Z = themedColor;
                ((GradientDrawable) this.W.getBackground()).setColors(new int[]{ctb.p1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.Y;
            if (shapeDrawable != null) {
                ctb.A1(getThemedColor(ctb.Fi), shapeDrawable);
                ImageView imageView = this.X;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
