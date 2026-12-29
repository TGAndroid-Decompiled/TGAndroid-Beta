package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class y51 extends i8f implements ax7 {
    public String H;
    public y5c I;
    public boolean J;
    public String K;
    public String L;
    public long M;
    public boolean N;
    public boolean O;
    public x51 P;
    public jva f;
    public u51 h;
    public t51 n;
    public j4a r;
    public w51 s;
    public w51 w;
    public TLRPC.Document y;
    public final r51 e = new r51(this, (byte) 1);
    public boolean x = true;

    public y51() {
        zz6 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.C0;
        mediaDataController.q1();
        this.y = document;
        this.O = q0();
    }

    public static int l0(y51 y51Var) {
        return y51Var.classGuid;
    }

    public static int m0(y51 y51Var) {
        return y51Var.classGuid;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        nm.a3(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new tb2(context, this.currentAccount, this.y, getResourceProvider());
        u51 u51Var = new u51(this, context);
        this.h = u51Var;
        u51Var.setWillNotDraw(false);
        this.r = yle.f0(nm.M(16.0f), this.n, this.h, getResourceProvider());
        v51 v51Var = new v51(context, (byte) 0);
        v51Var.setScaleType(ImageView.ScaleType.MATRIX);
        v51Var.setImageDrawable(tw8.d(null, this.currentAccount, getUserConfig().e(), yle.I.o()));
        this.h.addView(v51Var, euh.e(-1, -1, 119));
        this.h.addView(this.n, euh.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        w51 w51Var = new w51(this, context, fj6.M0(2131752661, null), getMessagesController().r4.C2.f(), this.resourceProvider, (byte) 0);
        this.s = w51Var;
        w51Var.r = true;
        w51Var.setShowLimitOnFocus(true);
        w51 w51Var2 = this.s;
        int i = yle.X5;
        ane.h(i, getResourceProvider(), w51Var2);
        this.s.setDivider(true);
        w51 w51Var3 = this.s;
        w51Var3.getClass();
        w51Var3.d(new y82(w51Var3, (byte) 1));
        w51 w51Var4 = new w51(this, context, fj6.M0(2131752665, null), getMessagesController().r4.D2.f(), this.resourceProvider, (byte) 1);
        this.w = w51Var4;
        w51Var4.setShowLimitOnFocus(true);
        ane.h(i, getResourceProvider(), this.w);
        this.w.setDivider(true);
        w51 w51Var5 = this.w;
        w51Var5.getClass();
        w51Var5.d(new y82(w51Var5, (byte) 1));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        this.a.j3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 13));
        this.f = this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        o0(false);
        this.a.addOnLayoutChangeListener(new zx0(this, (byte) 1));
        this.a.l(new x(this, (byte) 11));
        xa xaVar = this.a;
        xaVar.l3 = true;
        xaVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        t0();
        new o46(this.fragmentView, false, new ng2(this, (byte) 9));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.G0) {
            t0();
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, f8f f8fVar) {
        arrayList.add(v6f.k(this.h));
        arrayList.add(v6f.v(fj6.M0(2131752667, null)));
        arrayList.add(v6f.k(this.s));
        arrayList.add(v6f.k(this.w));
        if (this.x) {
            arrayList.add(v6f.f(fj6.M0(2131752663, null), fj6.M0(2131752662, null), 1));
        } else if (this.H != null) {
            String M0 = fj6.M0(2131752663, null);
            String str = this.H;
            v6f v6fVar = new v6f(3);
            v6fVar.d = 1;
            v6fVar.m = M0;
            v6fVar.H = str;
            arrayList.add(v6fVar);
        } else {
            String M02 = fj6.M0(2131752663, null);
            TLRPC.Document document = this.y;
            v6f v6fVar2 = new v6f(3);
            v6fVar2.d = 1;
            v6fVar2.m = M02;
            v6fVar2.H = document;
            arrayList.add(v6fVar2);
        }
        arrayList.add(v6f.E(fj6.M0(2131752666, null)));
        boolean q0 = q0();
        this.O = !q0;
        if (!q0) {
            arrayList.add(v6f.E(null));
            v6f e = v6f.e(2, fj6.M0(2131752664, null));
            e.s = true;
            arrayList.add(e);
        }
        v6f v6fVar3 = new v6f(8);
        v6fVar3.m = null;
        arrayList.add(v6fVar3);
    }

    @Override
    public final CharSequence i0() {
        return fj6.M0(2131752668, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(v6f v6fVar, View view) {
        View[] viewPages;
        int i = v6fVar.d;
        if (i == 1) {
            w04 w04Var = new w04(getResourceProvider(), getParentActivity(), true, true);
            w04Var.x1 = new z11(this, view, (byte) 1);
            w04Var.y1 = new r51(this, (byte) 0);
            for (View view2 : w04Var.o1.getViewPages()) {
                if (view2 instanceof l04) {
                    k04 k04Var = ((l04) view2).c;
                    if (k04Var.L == null) {
                        k04Var.D(null);
                    }
                }
            }
            showDialog(w04Var);
        } else if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            nm.x1(this.s.d);
            nm.x1(this.w.d);
            this.x = true;
            this.n.c("", "");
            t51 t51Var = this.n;
            zz6 e0 = zz6.e0(this.currentAccount);
            TLRPC.Document document = e0.C0;
            e0.q1();
            this.y = document;
            t51Var.setSticker(document);
            r51 r51Var = this.e;
            nm.r(r51Var);
            nm.i3(r51Var, 5000L);
            o0(true);
        }
    }

    public final void o0(boolean z) {
        if (this.f != null) {
            this.f.a(p0(), z);
            xa xaVar = this.a;
            if (xaVar != null && xaVar.j3 != null && this.O != (!q0())) {
                xa xaVar2 = this.a;
                if (xaVar2 != null && xaVar2.getChildCount() > 0) {
                    View view = null;
                    int i = Integer.MAX_VALUE;
                    int i2 = -1;
                    for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
                        int U = RecyclerView.U(this.a.getChildAt(i3));
                        View childAt = this.a.getChildAt(i3);
                        if (U != -1 && childAt.getTop() < i) {
                            i = childAt.getTop();
                            i2 = U;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        this.c = i2;
                        int top = view.getTop();
                        this.d = top;
                        if (this.c == 0 && top > nm.M(88.0f)) {
                            this.d = nm.M(88.0f);
                        }
                        this.a.i3.g1(i2, view.getTop() - this.a.getPaddingTop());
                    }
                }
                this.a.j3.O(true);
                int i4 = this.c;
                if (i4 >= 0) {
                    xa xaVar3 = this.a;
                    xaVar3.i3.g1(i4, this.d - xaVar3.getPaddingTop());
                }
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (p0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fj6.M0(2131743250, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131752660, null);
                alertDialog$Builder.j(fj6.M0(2131754169, null), new re(this) {
                    public final y51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(ze zeVar2, int i) {
                        byte b = r2;
                        y51 y51Var = this.b;
                        switch (b) {
                            case 0:
                                y51Var.s0();
                                return;
                            default:
                                y51Var.finishFragment();
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(fj6.M0(2131747112, null), new re(this) {
                    public final y51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(ze zeVar2, int i) {
                        byte b = r2;
                        y51 y51Var = this.b;
                        switch (b) {
                            case 0:
                                y51Var.s0();
                                return;
                            default:
                                y51Var.finishFragment();
                                return;
                        }
                    }
                });
                showDialog(zeVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ex7.G0);
        zz6.e0(this.currentAccount).E(0);
        zz6.e0(this.currentAccount).Z0(false, true, false, 0);
        zz6.e0(this.currentAccount).Z0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ex7.G0);
        super.onFragmentDestroy();
    }

    public final boolean p0() {
        long j;
        TLRPC.Document document;
        String charSequence = this.s.getText().toString();
        String str = this.K;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (TextUtils.equals(charSequence, str)) {
            String charSequence2 = this.w.getText().toString();
            String str3 = this.L;
            if (str3 != null) {
                str2 = str3;
            }
            if (TextUtils.equals(charSequence2, str2)) {
                boolean z = this.x;
                if (!z && (document = this.y) != null) {
                    j = document.id;
                } else {
                    j = 0;
                }
                if (j == this.M) {
                    if (z || this.I == null) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean q0() {
        w51 w51Var = this.s;
        if (w51Var != null && this.w != null) {
            if (!TextUtils.isEmpty(w51Var.getText()) || !TextUtils.isEmpty(this.w.getText()) || !this.x) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void r0() {
        y51 y51Var;
        oy2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() != null && getParentActivity() != null && this.P == null) {
            y51Var = this;
            x51 x51Var = new x51(y51Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            y51Var.P = x51Var;
            x51Var.g3 = new j75(y51Var, (byte) 15);
        } else {
            y51Var = this;
        }
        y51Var.P.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        y51Var.P.X0(1, false);
        x51 x51Var2 = y51Var.P;
        x51Var2.b3 = true;
        x51Var2.b0(new d(y51Var, (byte) 20));
        y51Var.P.v0();
        x51 x51Var3 = y51Var.P;
        x51Var3.C0 = null;
        if (y51Var.visibleDialog != null) {
            x51Var3.show();
        } else {
            y51Var.showDialog(x51Var3);
        }
    }

    public final void s0() {
        TLRPC.Document document;
        jva jvaVar = this.f;
        if (jvaVar.y.f) {
            return;
        }
        jvaVar.b(true);
        l2d c2 = getMessagesController().c2(getUserConfig().e());
        ?? tLMethod = new TLMethod();
        z5c z5cVar = null;
        if (!q0()) {
            ?? tLObject = new TLObject();
            tLMethod.intro = tLObject;
            tLObject.title = this.s.getText().toString();
            tLMethod.intro.description = this.w.getText().toString();
            if (!this.x && (this.y != null || this.I != null)) {
                w4c w4cVar = tLMethod.intro;
                w4cVar.flags |= 1;
                y5c y5cVar = this.I;
                if (y5cVar != null) {
                    w4cVar.sticker = y5cVar;
                } else {
                    mk7 messagesController = getMessagesController();
                    TLRPC.Document document2 = this.y;
                    messagesController.getClass();
                    if (document2 != null) {
                        z5cVar = new z5c((byte) 0);
                        z5cVar.id = document2.id;
                        z5cVar.access_hash = document2.access_hash;
                        byte[] bArr = document2.file_reference;
                        z5cVar.file_reference = bArr;
                        if (bArr == null) {
                            z5cVar.file_reference = new byte[0];
                        }
                    }
                    w4cVar.sticker = z5cVar;
                }
            }
            if (c2 != null) {
                c2.flags2 |= 16;
                ?? tLObject2 = new TLObject();
                c2.business_intro = tLObject2;
                w4c w4cVar2 = tLMethod.intro;
                tLObject2.title = w4cVar2.title;
                tLObject2.description = w4cVar2.description;
                if (!this.x && (document = this.y) != null) {
                    tLObject2.flags |= 1;
                    tLObject2.sticker = document;
                }
            }
        } else if (c2 != null) {
            c2.flags2 &= -17;
            c2.business_intro = null;
        }
        getConnectionsManager().sendRequest(tLMethod, new fg(this, (byte) 9));
        getMessagesStorage().r2(c2, false);
    }

    public final void t0() {
        TLRPC.Document document;
        long j;
        boolean z;
        f8f f8fVar;
        if (this.N) {
            return;
        }
        l2d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        gub gubVar = c2.business_intro;
        w51 w51Var = this.s;
        if (gubVar != null) {
            String str = gubVar.title;
            this.K = str;
            w51Var.setText(str);
            w51 w51Var2 = this.w;
            String str2 = c2.business_intro.description;
            this.L = str2;
            w51Var2.setText(str2);
            document = c2.business_intro.sticker;
            this.y = document;
        } else {
            this.K = "";
            w51Var.setText("");
            w51 w51Var3 = this.w;
            this.L = "";
            w51Var3.setText("");
            document = null;
            this.I = null;
            this.y = null;
        }
        if (document == null) {
            j = 0;
        } else {
            j = document.id;
        }
        this.M = j;
        if (document == null) {
            z = true;
        } else {
            z = false;
        }
        this.x = z;
        t51 t51Var = this.n;
        if (t51Var != null) {
            t51Var.c(this.s.getText().toString(), this.w.getText().toString());
            t51 t51Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                zz6 e0 = zz6.e0(this.currentAccount);
                TLRPC.Document document3 = e0.C0;
                e0.q1();
                document2 = document3;
            }
            t51Var2.setSticker(document2);
        }
        if (this.x) {
            r51 r51Var = this.e;
            nm.r(r51Var);
            nm.i3(r51Var, 5000L);
        }
        xa xaVar = this.a;
        if (xaVar != null && (f8fVar = xaVar.j3) != null) {
            f8fVar.O(true);
        }
        this.N = true;
    }

    public final void u0() {
        if (!(this.h.getParent() instanceof View)) {
            return;
        }
        int top = ((View) this.h.getParent()).getTop();
        int measuredHeight = this.h.getMeasuredHeight() - nm.M(36.0f);
        float i = Utilities.i((top + measuredHeight) / measuredHeight, 1.0f, 0.65f);
        this.n.setScaleX(i);
        this.n.setScaleY(i);
        this.n.setAlpha(Utilities.i(i * 2.0f, 1.0f, 0.0f));
        this.h.invalidate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        t51 t51Var = this.n;
        if (t51Var != null && t51Var.isAttachedToWindow() && this.x) {
            t51 t51Var2 = this.n;
            zz6 e0 = zz6.e0(this.currentAccount);
            TLRPC.Document document = e0.C0;
            e0.q1();
            r51 r51Var = new r51(this, (byte) 2);
            if (document == null) {
                t51Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = t51Var2.J;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            t51Var2.n.getImageReceiver().k1 = new rb2(t51Var2, r51Var);
            tqb f = bt3.f(document, yle.Wc, 1.0f, null);
            if (f != null) {
                t51Var2.n.q(au5.b(document), tb2.a(document), f, document);
            } else {
                t51Var2.n.i(au5.b(document), tb2.a(document), au5.c(pg4.y(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            t51Var2.n.setOnClickListener(new hd1(t51Var2, document, (byte) 18));
        }
    }
}
