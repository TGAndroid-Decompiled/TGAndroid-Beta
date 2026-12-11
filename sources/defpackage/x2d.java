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
public final class x2d extends thc {
    public String E;
    public int F;
    public TextView G;
    public FrameLayout H;
    public TextView I;
    public int K;
    public Runnable L;
    public boolean M;
    public pgb N;
    public n7 O;
    public TextView P;
    public ImageView Q;
    public ClipboardManager U;
    public FrameLayout W;
    public ImageView X;
    public ShapeDrawable Y;
    public int Z;
    public l61 a0;
    public int b0;
    public int c0;
    public int d0;
    public TL_wallet.nftItem e;
    public i79 e0;
    public String f;
    public boolean h;
    public wk4 n;
    public boolean r;
    public g3a x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final rx2 J = new rx2(this, (byte) 6);
    public boolean R = true;
    public boolean S = true;
    public boolean T = true;
    public final l59 V = new l59(this, (byte) 1);

    public static void e0(View view, boolean z, boolean z2) {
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
        view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(r63.h).withEndAction(new cb8((byte) 26, view, z)).start();
    }

    public static boolean f0(TLRPC.User user) {
        if (user != null && !user.bot && !user.self && !rjc.z(user) && !rjc.C(user.id)) {
            return true;
        }
        return false;
    }

    public static String m0(String str) {
        Uri o1 = hzc.o1(str);
        if ("ton".equalsIgnoreCase(o1.getScheme())) {
            if ("transfer".equalsIgnoreCase(o1.getAuthority()) && o1.getPathSegments().size() == 1) {
                String str2 = o1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        } else if (!hzc.y0(o1)) {
            return null;
        } else {
            String p1 = hzc.p1(o1);
            if (p1 != null) {
                return "@".concat(p1);
            }
            String queryParameter = o1.getQueryParameter("to");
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
    public final void a0(ArrayList arrayList, rhc rhcVar) {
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
            arrayList.add(ggc.E(am.M(4.0f)));
            rhcVar.V();
            arrayList.add(ggc.v(jh6.M0(2131742590, null)));
            pgb pgbVar = this.N;
            ggc ggcVar = new ggc(-1);
            ggcVar.c = pgbVar;
            ggcVar.A = 50;
            arrayList.add(ggcVar);
            rhcVar.U();
            String trim = this.O.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f8 = 12.0f;
            if (this.y != null) {
                if (this.H == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(jwb.f0(getThemedColor(jwb.i6), 2, -1));
                    boolean z = jh6.a0;
                    if (z) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    ImageView imageView = new ImageView(getParentActivity());
                    this.X = imageView;
                    ShapeDrawable K = jwb.K(am.M(46.0f), getThemedColor(jwb.Di));
                    this.Y = K;
                    imageView.setImageDrawable(new zo2(K, getParentActivity().getResources().getDrawable(2131231837).mutate()));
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
                    frameLayout.addView(imageView, b1f.d(46, 46.0f, i3, f2, 0.0f, f3, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.G = textView;
                    ah4.u(16.0f, 2131742668, 1, textView, null);
                    hxb.X(textView, jwb.G6, getResourceProvider());
                    textView.setTypeface(am.o());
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
                    frameLayout.addView(textView, b1f.d(-1, 24.0f, 48, f4, 8.0f, f5, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.I = textView2;
                    textView2.setTextSize(1, 14.0f);
                    hxb.X(this.I, jwb.y6, getResourceProvider());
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
                    frameLayout.addView(textView3, b1f.d(-1, 22.0f, 48, f6, 32.0f, f7, 0.0f));
                    frameLayout.setOnClickListener(new s2d(this, (byte) 0));
                    this.H = frameLayout;
                }
                TextView textView4 = this.G;
                String str = this.E;
                if (str == null) {
                    str = jh6.M0(2131742668, null);
                }
                textView4.setText(str);
                this.I.setText(this.y);
                arrayList.add(ggc.E(am.M(12.0f)));
                rhcVar.V();
                FrameLayout frameLayout2 = this.H;
                ggc ggcVar2 = new ggc(-1);
                ggcVar2.c = frameLayout2;
                ggcVar2.A = 60;
                arrayList.add(ggcVar2);
                rhcVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = rx6.d0(this.currentAccount).j1;
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList3.get(i4);
                    i4++;
                    float f9 = f8;
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.TL_topPeer) obj).peer.user_id));
                    if (f0(X1) && hashSet.add(Long.valueOf(X1.id))) {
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
                    arrayList.add(ggc.E(am.M(f)));
                    rhcVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        arrayList.add(ggc.v(jh6.M0(2131746028, null)));
                    }
                }
                ggc x = ggc.x(user2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    x.m = am.s0(user2.first_name, user2.last_name, trim);
                    String p = rjc.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = am.s0(j10.i("@", p), null, "@".concat(trim));
                    }
                    x.G = new xs7(user2, x.m, x.n);
                }
                arrayList.add(x);
                i6++;
            }
            if (this.M) {
                if (i6 == 0) {
                    arrayList.add(ggc.E(am.M(f)));
                    rhcVar.V();
                }
                if (this.E != null) {
                    i = 1;
                } else {
                    i = 3;
                }
                for (int i8 = 0; i8 < i; i8++) {
                    arrayList.add(ggc.q((-1) - i8, 18));
                }
            }
            if (i6 > 0 || this.M) {
                rhcVar.U();
            }
            if (!this.M && i6 <= 0 && !TextUtils.isEmpty(lowerCase)) {
                arrayList.add(j32.i(jh6.a0(null, null, 2131742575, lowerCase), jh6.M0(2131745457, null)));
            }
        }
    }

    @Override
    public final CharSequence b0() {
        int i;
        if (this.e == null) {
            i = 2131742570;
        } else {
            i = 2131742471;
        }
        return jh6.M0(i, null);
    }

    @Override
    public final void c0(ggc ggcVar, View view) {
        Object obj = ggcVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            zk7.a0(i).a.b(new kn0(i, user.id, (byte) 2));
            am.w1(this.O);
            n0(null, user);
        }
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setPadding(0, 0, 0, am.M(68.0f));
        this.a.setClipToPadding(false);
        ya yaVar = this.a;
        yaVar.h3.r = false;
        yaVar.j(new y6b(this, (byte) 15));
        pgb pgbVar = new pgb((byte) 9, context, this);
        this.U = (ClipboardManager) context.getSystemService("clipboard");
        n7 n7Var = new n7(context);
        this.O = n7Var;
        hxb.X(n7Var, jwb.G6, getResourceProvider());
        n7 n7Var2 = this.O;
        dxb K = hxb.K(0.72f, jwb.H6);
        hxb.n(n7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        boolean z = true;
        this.O.setTextSize(1, 16.0f);
        this.O.setHint(jh6.M0(2131742767, null));
        this.O.setSingleLine(true);
        this.O.setBackground(null);
        this.O.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        this.O.setClipToPadding(true);
        this.O.setCursorWidth(1.5f);
        this.O.setGravity(16);
        this.O.setInputType(524289);
        this.O.setImeOptions(33554437);
        pgbVar.addView(this.O, b1f.d(-1, -1.0f, 119, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setText(jh6.M0(2131742605, null));
        TextView textView2 = this.P;
        int i = jwb.n6;
        hxb.X(textView2, i, getResourceProvider());
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(am.o());
        this.P.setGravity(17);
        int r1 = jwb.r1(0.1f, getThemedColor(i));
        TextView textView3 = this.P;
        int M = am.M(16.0f);
        int r12 = jwb.r1(0.18f, getThemedColor(i));
        hxb.R(textView3, jwb.i0(M, M, M, M, r1, r12, r12), hxb.K(0.1f, i), hxb.K(0.18f, i), getResourceProvider());
        this.P.setOnClickListener(new s2d(this, (byte) 2));
        n7f.b(this.P, 0.04f, 1.2f);
        pgbVar.addView(this.P, b1f.d(58, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.O.addTextChangedListener(new rl6(this, (byte) 29));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.Q.setImageResource(2131232704);
        hxb.s(this.Q, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        hxb.R(this.Q, jwb.f0(jwb.r1(0.12f, getThemedColor(i)), 1, -1), null, hxb.K(0.12f, i), getResourceProvider());
        this.Q.setContentDescription(jh6.M0(2131742577, null));
        this.Q.setOnClickListener(new s2d(this, (byte) 3));
        pgbVar.addView(this.Q, b1f.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        l0(false);
        this.N = pgbVar;
        g3a g3aVar = new g3a(true);
        this.x = g3aVar;
        g3aVar.a = new fu8(this, (byte) 24);
        getNotificationCenter().b(this.J, ru7.U0);
        rx6.d0(this.currentAccount).P0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        zk7.a0(i2).a.b(new zt(i2, 0, new v2d(this), (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setPadding(am.M(14.0f), am.M(10.0f), am.M(14.0f), am.M(10.0f));
        int themedColor = getThemedColor(jwb.a7);
        this.W.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{jwb.r1(0.0f, themedColor), themedColor, themedColor}));
        l61 l61Var = new l61(getResourceProvider(), context, true);
        l61Var.setRoundRadius(24);
        this.a0 = l61Var;
        l61Var.setText(jh6.M0(2131742724, null));
        this.a0.setEnabled(false);
        this.a0.setOnClickListener(new s2d(this, (byte) 1));
        l61 l61Var2 = this.a0;
        if (l61Var2 != null) {
            if (this.y == null) {
                z = false;
            }
            l61Var2.setEnabled(z);
        }
        this.W.addView(this.a0, b1f.e(-1, 48, 119));
        ((FrameLayout) this.fragmentView).addView(this.W, b1f.e(-1, 68, 87));
        p0();
        this.a.h3.O(false);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(ggc ggcVar, View view) {
        return false;
    }

    public final void g0(String str) {
        String m0 = m0(str);
        if (!this.isFinished && this.O != null && m0 != null) {
            if (m0.startsWith("@")) {
                int i = this.currentAccount;
                li7.s1(i).a2().a(m0.substring(1), null, new sr0(i, new t2d(this, (byte) 1), (byte) 7));
                return;
            }
            this.O.setText(m0);
            n7 n7Var = this.O;
            n7Var.setSelection(n7Var.length());
            am.w1(this.O);
            n0(m0, null);
        }
    }

    public final void h0(int i, String str) {
        this.L = null;
        int i2 = this.currentAccount;
        sr0 sr0Var = new sr0(this, i, (byte) 8);
        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
        performapirequest.endpoint = "/api/v3/dns/records";
        performapirequest.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.F = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new sc((byte) 0), new og2(str, sr0Var, (byte) 21), li7.s1(i2).u3, 0);
    }

    public final void i0(c cVar, TLRPC.User user, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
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
            hzc.M0(getParentActivity(), this.currentAccount, wallettransaction, new ix1(this, cVar, user, str, (byte) 2), new p7b(this, (byte) 15), null, null, getResourceProvider());
            return;
        }
        this.h = false;
        m41 b0 = m41.b0(this);
        if (str2 == null) {
            str2 = jh6.M0(2131742742, null);
        }
        b0.f0(str2, false);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (getParentActivity() != null && this.e0 == null && this.Q != null) {
            am.w1(this.O);
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
            } else {
                this.e0 = i79.k(this, this.Q, new ub((byte) 15), new t2d(this, (byte) 0), new u2d(this, (byte) 0));
            }
        }
    }

    public final void k0(String str) {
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
                    if (f0(X1) && (((r = rjc.r(X1)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = rjc.p(X1)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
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
                    if (f0(user) && hashSet.add(Long.valueOf(user.id))) {
                        arrayList.add(user);
                    }
                }
            }
            ya yaVar = this.a;
            if (yaVar != null) {
                yaVar.h3.O(true);
                return;
            }
            return;
        }
        ya yaVar2 = this.a;
        if (yaVar2 != null) {
            yaVar2.h3.O(true);
        }
    }

    public final void l0(boolean z) {
        if (!this.r && this.O != null && this.Q != null) {
            ClipboardManager clipboardManager = this.U;
            if (clipboardManager != null) {
                this.T = clipboardManager.hasPrimaryClip();
            } else {
                this.T = false;
            }
            q0(z);
        }
    }

    public final void n0(String str, TLRPC.User user) {
        String str2;
        p2d p2dVar;
        if (this.e == null) {
            if (user != null) {
                p2dVar = new p2d(user);
            } else {
                p2d p2dVar2 = new p2d(str);
                if (TextUtils.equals(str, this.y)) {
                    str2 = this.E;
                } else {
                    str2 = null;
                }
                p2dVar2.B0(str2);
                p2dVar = p2dVar2;
            }
            presentFragment(p2dVar);
        } else if (this.h) {
        } else {
            this.h = true;
            this.a0.setLoading(true);
            c D = c.D(this.currentAccount);
            xs7 xs7Var = new xs7(this, D, user, false, (byte) 17);
            if (user != null) {
                D.n0(user, new yf7(this, xs7Var, (byte) 20));
            } else {
                xs7Var.a(str);
            }
        }
    }

    public final void o0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.D(this.currentAccount).y();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        i79 i79Var = this.e0;
        if (i79Var != null) {
            if (z) {
                i79Var.e();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onFragmentDestroy() {
        this.r = true;
        i79 i79Var = this.e0;
        if (i79Var != null) {
            i79Var.g();
            am.E2(this.e0);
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
        getNotificationCenter().n(this.J, ru7.U0);
        Runnable runnable = this.L;
        if (runnable != null) {
            am.r(runnable);
        }
        wk4 wk4Var = this.n;
        if (wk4Var != null) {
            wk4Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.b0 = i4;
        p0();
    }

    @Override
    public final kbd onInsetsInternal(View view, kbd kbdVar) {
        this.c0 = kbdVar.a.f(8).d;
        return super.onInsetsInternal(view, kbdVar);
    }

    @Override
    public final void onPause() {
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.V);
        }
        i79 i79Var = this.e0;
        if (i79Var != null) {
            i79Var.g();
            am.E2(this.e0);
            this.e0 = null;
        }
        super.onPause();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResultFragment(i, strArr, iArr);
        if (i == 44 && getParentActivity() != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                j0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.a.U = am.V2(jh6.M0(2131746161, null));
            alertDialog$Builder.j(jh6.M0(2131746958, null), new v2d(this));
            alertDialog$Builder.g(jh6.M0(2131751731, null), null);
            int i2 = jwb.L5;
            alertDialog$Builder.l(2131624120, 72, jwb.x0(null, i2, false), null);
            alertDialog$Builder.m(i2, null);
            alertDialog$Builder.o();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            l59 l59Var = this.V;
            clipboardManager.removePrimaryClipChangedListener(l59Var);
            this.U.addPrimaryClipChangedListener(l59Var);
        }
        l0(true);
    }

    @Override
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.W;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(jwb.a7)) != this.Z) {
                this.Z = themedColor;
                ((GradientDrawable) this.W.getBackground()).setColors(new int[]{jwb.r1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.Y;
            if (shapeDrawable != null) {
                jwb.C1(getThemedColor(jwb.Di), shapeDrawable);
                ImageView imageView = this.X;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void p0() {
        int max = Math.max(0, this.c0 - this.b0);
        ya yaVar = this.a;
        if (yaVar != null) {
            yaVar.setPadding(0, 0, 0, am.M(68.0f) + this.b0 + max);
            this.a.setClipToPadding(false);
        }
        FrameLayout frameLayout = this.W;
        if (frameLayout != null) {
            frameLayout.setPadding(am.M(14.0f), am.M(10.0f), am.M(14.0f), am.M(10.0f) + this.b0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.W.getLayoutParams();
            layoutParams.height = am.M(68.0f) + this.b0;
            this.W.setLayoutParams(layoutParams);
            if (this.d0 != max) {
                this.W.animate().cancel();
                this.W.animate().translationY(-max).setDuration(320L).setInterpolator(r63.h).start();
                this.d0 = max;
            }
        }
    }

    public final void q0(boolean z) {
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
                e0(this.P, z3, z);
            }
            if (this.S != z2 || !z) {
                this.S = z2;
                e0(this.Q, z2, z);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O.getLayoutParams();
            if (this.R) {
                f = 128.0f;
            } else if (this.S) {
                f = 60.0f;
            } else {
                f = 8.0f;
            }
            int M = am.M(f);
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.O.setLayoutParams(layoutParams);
            }
        }
    }
}
