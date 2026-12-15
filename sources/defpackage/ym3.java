package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class ym3 extends cg9 implements gi3 {
    public boolean E;
    public boolean F;
    public final int G;
    public boolean H;
    public boolean I;
    public long J;
    public boolean K;
    public km3 L;
    public sk3 M;
    public Drawable P;
    public final vm3 Q;
    public boolean R;
    public final om3 S;
    public boolean T;
    public final TLRPC.RequestPeerType U;
    public boolean V;
    public final long W;
    public boolean a0;
    public final Context c;
    public ArrayList d;
    public boolean e;
    public int f;
    public int h;
    public boolean n;
    public final int r;
    public long s;
    public int w;
    public final boolean x;
    public final ArrayList y;
    public ArrayList N = new ArrayList();
    public ArrayList O = new ArrayList();
    public int X = 10;
    public final LongSparseIntArray Y = new LongSparseIntArray();
    public final HashMap Z = new HashMap();
    public int b0 = -1;

    static {
        boolean z = o21.a;
    }

    public ym3(om3 om3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        boolean z2;
        this.c = context;
        this.S = om3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        if (i2 == 0 && i == 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.E = z2;
        this.y = arrayList;
        this.G = i3;
        this.W = om3Var.a3;
        if (i2 == 0) {
            ?? obj = new Object();
            obj.a = new HashSet();
            obj.b = new HashSet();
            obj.c = new HashSet();
            obj.d = new ArrayList();
            obj.e = new vc(obj, (byte) 29);
            this.Q = obj;
        }
        this.U = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                ezb.x(view, drawable, cyb.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                bg4.g(e, true);
                return;
            }
        }
        int i = cyb.U6;
        yc3 yc3Var = new yc3((byte) 19);
        yc3 yc3Var2 = new yc3((byte) 20);
        int P = ezb.P(i, -1, 0, 0.0f, null);
        yc3Var2.e(P, view);
        yyb w = ezb.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = yc3Var;
        w.o = yc3Var2;
        w.m = false;
        w.g = P;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i != 1 && i != 5 && i != 3 && i != 8 && i != 7 && i != 10 && i != 11 && i != 13 && i != 15 && i != 16 && i != 18 && i != 19 && i != 20) {
            return true;
        }
        return false;
    }

    public final int F() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym3.F():int");
    }

    public final int G(long j) {
        for (int i = 0; i < this.N.size(); i++) {
            if (((wm3) this.N.get(i)).c != null && ((wm3) this.N.get(i)).c.id == j) {
                return i;
            }
        }
        return -1;
    }

    public final int H(int i) {
        if (this.F) {
            i--;
        }
        if (this.E) {
            i = zu2.i(2, i, lj7.s1(this.G).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        if (i2 != 11 && i2 != 13) {
            if (i2 == 12) {
                return i - 1;
            }
            return i;
        }
        return i - 2;
    }

    public final qi7 I() {
        int i = this.h;
        if (i != 7 && i != 8) {
            return null;
        }
        return lj7.s1(this.G).N[this.h - 7];
    }

    public final Object J(int i) {
        if (i >= 0 && i < this.N.size()) {
            wm3 wm3Var = (wm3) this.N.get(i);
            String str = wm3Var.l;
            TLRPC.TL_contact tL_contact = wm3Var.e;
            if (str != null) {
                return str;
            }
            TLRPC.Chat chat = wm3Var.m;
            if (chat != null) {
                return chat;
            }
            TLRPC.User user = wm3Var.n;
            if (user != null) {
                return user;
            }
            TLRPC.Dialog dialog = wm3Var.c;
            if (dialog != null) {
                return dialog;
            }
            if (tL_contact != null) {
                return lj7.s1(this.G).X1(Long.valueOf(tL_contact.user_id));
            }
            TLRPC.RecentMeUrl recentMeUrl = wm3Var.d;
            if (recentMeUrl != null) {
                return recentMeUrl;
            }
            return null;
        }
        return null;
    }

    public final void N(dg9 dg9Var, boolean z) {
        this.K = z;
        for (int i = 0; i < dg9Var.getChildCount(); i++) {
            if (dg9Var.getChildAt(i) instanceof ki3) {
                ((ki3) dg9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < dg9Var.getCachedChildCount(); i2++) {
            if (dg9Var.R(i2) instanceof ki3) {
                ((ki3) dg9Var.R(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < dg9Var.getHiddenChildCount(); i3++) {
            if (dg9Var.Y(i3) instanceof ki3) {
                ((ki3) dg9Var.Y(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < dg9Var.getAttachedScrapChildCount(); i4++) {
            if (dg9Var.Q(i4) instanceof ki3) {
                ((ki3) dg9Var.Q(i4)).e = z;
            }
        }
    }

    public boolean O() {
        return false;
    }

    public final void P(boolean z) {
        int i = this.G;
        if (this.d != null) {
            if (!z || SystemClock.elapsedRealtime() - this.J >= 2000) {
                this.J = SystemClock.elapsedRealtime();
                try {
                    int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                    Collections.sort(this.d, new ex2(lj7.s1(i), currentTime, (byte) 1));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        boolean z;
        if (this.r == 0 && this.h == 0 && !this.x && !lj7.s1(this.G).s.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.E = z;
    }

    public final void R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym3.R():void");
    }

    public final void S(ok3 ok3Var) {
        if (this.a0) {
            return;
        }
        this.a0 = true;
        ArrayList arrayList = new ArrayList();
        this.O = arrayList;
        arrayList.addAll(this.N);
        R();
        ArrayList arrayList2 = new ArrayList(this.N);
        ArrayList arrayList3 = this.O;
        this.N = arrayList3;
        z62 z62Var = new z62(this, arrayList2, (byte) 1);
        arrayList3.size();
        mp2 a = q68.a(z62Var, true);
        this.a0 = false;
        if (ok3Var != null) {
            ok3Var.run();
        }
        this.N = arrayList2;
        a.c(this);
    }

    @Override
    public final int b() {
        int size = this.N.size();
        this.w = size;
        return size;
    }

    @Override
    public final long c(int i) {
        return ((wm3) this.N.get(i)).k;
    }

    @Override
    public final int d(int i) {
        return ((wm3) this.N.get(i)).a;
    }

    @Override
    public void f() {
        if (this.a0) {
            this.N = new ArrayList();
        }
        this.a0 = false;
        R();
        super.f();
    }

    @Override
    public final void k(ki3 ki3Var) {
        int i = this.G;
        lj7.s1(i);
        if (lj7.s1(i).O1().J(ki3Var.getDialogId())) {
            om3 om3Var = this.S;
            om3Var.getOrCreateStoryViewer().getClass();
            om3Var.getOrCreateStoryViewer().H(om3Var.getParentActivity(), ki3Var.getDialogId(), jgb.a((dg9) ki3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override
    public final void r() {
        boolean z;
        bgb O1 = lj7.s1(this.G).O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (O1.D(0, si3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = si3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.S.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new jgb(this.L, true), false);
    }

    @Override
    public final void t(defpackage.eh9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym3.t(eh9, int):void");
    }

    @Override
    public final void v(ki3 ki3Var) {
        this.S.d5(ki3Var);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        int i2;
        yxb yxbVar;
        ?? r2;
        int i3;
        ki3 ki3Var;
        int i4;
        int i5 = 7;
        om3 om3Var = this.S;
        long j = this.W;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i6 = this.h;
                if (i6 != 2 && i6 != 15) {
                    i2 = 15;
                    yxbVar = null;
                    ki3 ki3Var2 = new ki3(om3Var, this.c, false, this.G, null);
                    if (O()) {
                        bi3 bi3Var = new bi3(this, (byte) 1);
                        ki3Var2.J1 = true;
                        ki3Var2.K1 = bi3Var;
                    }
                    ki3Var2.setArchivedPullAnimation(this.M);
                    ki3Var2.setPreloader(this.Q);
                    ki3Var2.setDialogCellDelegate(this);
                    ki3Var2.setIsTransitionSupport(this.T);
                    if (i == 21) {
                        ki3Var2.G = new vna(ki3Var2.getContext(), ki3Var2, false, 2131231214, ki3Var2.J4);
                        ki3Var2.F = true;
                    }
                    if (j != 0) {
                        ki3Var2.O0 = true;
                    }
                    r2 = ki3Var2;
                } else {
                    i2 = 15;
                    yxbVar = null;
                    r2 = new g49(context, null);
                }
                if (this.h == i2) {
                    ezb.h(cyb.X5, yxbVar, r2);
                    break;
                }
                break;
            case 1:
            case 13:
                r2 = new qo4(context, null);
                r2.setIsSingleCell(true);
                if (i == 13) {
                    i5 = 18;
                }
                r2.setViewType(i5);
                if (i5 == 18) {
                    r2.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    r2.setItemsCount((int) ((bm.q.y * 0.5f) / bm.M(64.0f)));
                    break;
                }
                break;
            case 2:
                ?? vl5Var = new vl5(context);
                vl5Var.setText(hi6.M0(2131746002, null));
                TextView textView = new TextView(context);
                zu2.r(textView, 1, 15.0f);
                ct8.y(textView, cyb.F6, null, null, 2131746001);
                int i7 = 3;
                if (hi6.a0) {
                    i3 = 3;
                } else {
                    i3 = 5;
                }
                textView.setGravity(i3 | 16);
                if (!hi6.a0) {
                    i7 = 5;
                }
                vl5Var.addView(textView, h3f.d(-1, -1.0f, i7 | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new vh3(this, (byte) 2));
                ki3Var = vl5Var;
                r2 = ki3Var;
                break;
            case 3:
                r2 = new b6(context, (byte) 11);
                ezb.h(cyb.U6, null, r2);
                View view = new View(context);
                ezb.Z(view, context, 2131231235, cyb.V6);
                r2.addView(view, h3f.c(-1.0f, -1));
                break;
            case 4:
                r2 = new rg0(context);
                ImageReceiver imageReceiver = new ImageReceiver(r2);
                r2.f = imageReceiver;
                r2.h = new ad0((yxb) null);
                r2.w = bm.M(40.0f);
                r2.F = bm.M(10.0f);
                r2.H = dlc.t0;
                cyb.P(context);
                imageReceiver.q0(bm.M(26.0f));
                break;
            case 5:
                r2 = new ln3(context);
                break;
            case 6:
                r2 = new alc(context, 8, 0, false);
                break;
            case 7:
                r2 = new vl5(context);
                if (!om3Var.O0) {
                    r2.setPadding(0, 0, 0, bm.M(12.0f));
                    break;
                }
                break;
            case 8:
                r2 = new zla(context, (ps9) null);
                Drawable W0 = cyb.W0(context, 2131231235, cyb.V6);
                lp2 lp2Var = new lp2(new ColorDrawable(cyb.v0(null, cyb.U6, false)), W0);
                lp2Var.x = true;
                r2.setBackgroundDrawable(lp2Var);
                E(r2, W0);
                break;
            case 9:
            case 12:
            default:
                r2 = new wub(context);
                if (this.h == 15) {
                    ezb.h(cyb.X5, null, r2);
                    break;
                }
                break;
            case 10:
                r2 = new xm3(this, context);
                break;
            case 11:
                r2 = new um3(this, context);
                Drawable W02 = cyb.W0(context, 2131231235, cyb.V6);
                lp2 lp2Var2 = new lp2(new ColorDrawable(cyb.v0(null, cyb.U6, false)), W02);
                lp2Var2.x = true;
                r2.setBackgroundDrawable(lp2Var2);
                E(r2, W02);
                break;
            case 14:
                r2 = new vl5(this.c, cyb.Z6, 16, 0, false, null);
                r2.setHeight(32);
                r2.setClickable(false);
                break;
            case 15:
                r2 = new LinearLayout(context);
                r2.b = new ArrayList();
                r2.setOrientation(1);
                ezb.h(cyb.U6, null, r2);
                break;
            case 16:
                r2 = new tm3(this, context);
                break;
            case 17:
                r2 = new mn3(context);
                break;
            case 18:
                r2 = new n82(context, (byte) 7);
                break;
            case 19:
                r2 = new xm3(this, context);
                r2.addView(new xs(this.c, this.G, null, new sm3(this, (byte) 1), null), h3f.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                break;
            case 20:
                r2 = new ub5(context, null);
                break;
            case 22:
                r2 = new vl5(context);
                break;
            case 23:
                ki3 ki3Var3 = new ki3(om3Var, this.c, false, this.G, null);
                ki3Var = ki3Var3;
                if (j != 0) {
                    ki3Var3.O0 = true;
                    ki3Var3.P0 = true;
                    ki3Var = ki3Var3;
                }
                r2 = ki3Var;
                break;
        }
        if (i != 5 && i != 19) {
            i4 = -2;
        } else {
            i4 = -1;
        }
        r2.setLayoutParams(new qg9(-1, i4));
        return new eh9(r2);
    }

    @Override
    public final void y(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof ki3) {
            ki3 ki3Var = (ki3) view;
            ki3Var.a0(this.I, false);
            ki3Var.c0(this.y.contains(Long.valueOf(ki3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(TLRPC.User user) {
    }

    public void o(ki3 ki3Var) {
    }

    public void w(ki3 ki3Var) {
    }
}
