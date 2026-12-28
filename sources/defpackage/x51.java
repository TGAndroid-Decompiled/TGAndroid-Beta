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
public final class x51 extends q4f implements uv7 {
    public String H;
    public h3c I;
    public boolean J;
    public String K;
    public String L;
    public long M;
    public boolean N;
    public boolean O;
    public w51 P;
    public pta f;
    public t51 h;
    public s51 n;
    public o2a r;
    public v51 s;
    public v51 w;
    public TLRPC.Document y;
    public final q51 e = new q51(this, (byte) 1);
    public boolean x = true;

    public x51() {
        sy6 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.C0;
        mediaDataController.q1();
        this.y = document;
        this.O = q0();
    }

    public static int l0(x51 x51Var) {
        return x51Var.classGuid;
    }

    public static int m0(x51 x51Var) {
        return x51Var.classGuid;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        nm.a3(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new sb2(context, this.currentAccount, this.y, getResourceProvider());
        t51 t51Var = new t51(this, context);
        this.h = t51Var;
        t51Var.setWillNotDraw(false);
        this.r = aje.f0(nm.M(16.0f), this.n, this.h, getResourceProvider());
        u51 u51Var = new u51(context, (byte) 0);
        u51Var.setScaleType(ImageView.ScaleType.MATRIX);
        u51Var.setImageDrawable(av8.d(null, this.currentAccount, getUserConfig().e(), aje.I.o()));
        this.h.addView(u51Var, nqh.e(-1, -1, 119));
        this.h.addView(this.n, nqh.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        v51 v51Var = new v51(this, context, ki6.M0(2131752661, null), getMessagesController().r4.A2.f(), this.resourceProvider, (byte) 0);
        this.s = v51Var;
        v51Var.r = true;
        v51Var.setShowLimitOnFocus(true);
        v51 v51Var2 = this.s;
        int i = aje.X5;
        cke.h(i, getResourceProvider(), v51Var2);
        this.s.setDivider(true);
        v51 v51Var3 = this.s;
        v51Var3.getClass();
        v51Var3.d(new x82(v51Var3, (byte) 1));
        v51 v51Var4 = new v51(this, context, ki6.M0(2131752665, null), getMessagesController().r4.B2.f(), this.resourceProvider, (byte) 1);
        this.w = v51Var4;
        v51Var4.setShowLimitOnFocus(true);
        cke.h(i, getResourceProvider(), this.w);
        this.w.setDivider(true);
        v51 v51Var5 = this.w;
        v51Var5.getClass();
        v51Var5.d(new x82(v51Var5, (byte) 1));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        this.a.j3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 13));
        this.f = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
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
        new n46(this.fragmentView, false, new mg2(this, (byte) 9));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.G0) {
            t0();
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, o4f o4fVar) {
        arrayList.add(d3f.k(this.h));
        arrayList.add(d3f.v(ki6.M0(2131752667, null)));
        arrayList.add(d3f.k(this.s));
        arrayList.add(d3f.k(this.w));
        if (this.x) {
            arrayList.add(d3f.f(ki6.M0(2131752663, null), ki6.M0(2131752662, null), 1));
        } else if (this.H != null) {
            String M0 = ki6.M0(2131752663, null);
            String str = this.H;
            d3f d3fVar = new d3f(3);
            d3fVar.d = 1;
            d3fVar.m = M0;
            d3fVar.H = str;
            arrayList.add(d3fVar);
        } else {
            String M02 = ki6.M0(2131752663, null);
            TLRPC.Document document = this.y;
            d3f d3fVar2 = new d3f(3);
            d3fVar2.d = 1;
            d3fVar2.m = M02;
            d3fVar2.H = document;
            arrayList.add(d3fVar2);
        }
        arrayList.add(d3f.E(ki6.M0(2131752666, null)));
        boolean q0 = q0();
        this.O = !q0;
        if (!q0) {
            arrayList.add(d3f.E(null));
            d3f e = d3f.e(2, ki6.M0(2131752664, null));
            e.s = true;
            arrayList.add(e);
        }
        d3f d3fVar3 = new d3f(8);
        d3fVar3.m = null;
        arrayList.add(d3fVar3);
    }

    @Override
    public final CharSequence i0() {
        return ki6.M0(2131752668, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(d3f d3fVar, View view) {
        View[] viewPages;
        int i = d3fVar.d;
        if (i == 1) {
            v04 v04Var = new v04(getResourceProvider(), getParentActivity(), true, true);
            v04Var.x1 = new y11(this, view, (byte) 1);
            v04Var.y1 = new q51(this, (byte) 0);
            for (View view2 : v04Var.o1.getViewPages()) {
                if (view2 instanceof k04) {
                    j04 j04Var = ((k04) view2).c;
                    if (j04Var.L == null) {
                        j04Var.D(null);
                    }
                }
            }
            showDialog(v04Var);
        } else if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            nm.x1(this.s.d);
            nm.x1(this.w.d);
            this.x = true;
            this.n.c("", "");
            s51 s51Var = this.n;
            sy6 e0 = sy6.e0(this.currentAccount);
            TLRPC.Document document = e0.C0;
            e0.q1();
            this.y = document;
            s51Var.setSticker(document);
            q51 q51Var = this.e;
            nm.r(q51Var);
            nm.i3(q51Var, 5000L);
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
                String M0 = ki6.M0(2131743284, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131752660, null);
                alertDialog$Builder.j(ki6.M0(2131754169, null), new re(this) {
                    public final x51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(ze zeVar2, int i) {
                        byte b = r2;
                        x51 x51Var = this.b;
                        switch (b) {
                            case 0:
                                x51Var.s0();
                                return;
                            default:
                                x51Var.finishFragment();
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(ki6.M0(2131747145, null), new re(this) {
                    public final x51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(ze zeVar2, int i) {
                        byte b = r2;
                        x51 x51Var = this.b;
                        switch (b) {
                            case 0:
                                x51Var.s0();
                                return;
                            default:
                                x51Var.finishFragment();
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
        getNotificationCenter().b(this, yv7.G0);
        sy6.e0(this.currentAccount).E(0);
        sy6.e0(this.currentAccount).Z0(false, true, false, 0);
        sy6.e0(this.currentAccount).Z0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.G0);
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
        v51 v51Var = this.s;
        if (v51Var != null && this.w != null) {
            if (!TextUtils.isEmpty(v51Var.getText()) || !TextUtils.isEmpty(this.w.getText()) || !this.x) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void r0() {
        x51 x51Var;
        my2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() != null && getParentActivity() != null && this.P == null) {
            x51Var = this;
            w51 w51Var = new w51(x51Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            x51Var.P = w51Var;
            w51Var.g3 = new i75(x51Var, (byte) 15);
        } else {
            x51Var = this;
        }
        x51Var.P.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        x51Var.P.X0(1, false);
        w51 w51Var2 = x51Var.P;
        w51Var2.b3 = true;
        w51Var2.b0(new d(x51Var, (byte) 20));
        x51Var.P.v0();
        w51 w51Var3 = x51Var.P;
        w51Var3.C0 = null;
        if (x51Var.visibleDialog != null) {
            w51Var3.show();
        } else {
            x51Var.showDialog(w51Var3);
        }
    }

    public final void s0() {
        TLRPC.Document document;
        pta ptaVar = this.f;
        if (ptaVar.y.f) {
            return;
        }
        ptaVar.b(true);
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        ?? tLMethod = new TLMethod();
        i3c i3cVar = null;
        if (!q0()) {
            ?? tLObject = new TLObject();
            tLMethod.intro = tLObject;
            tLObject.title = this.s.getText().toString();
            tLMethod.intro.description = this.w.getText().toString();
            if (!this.x && (this.y != null || this.I != null)) {
                f2c f2cVar = tLMethod.intro;
                f2cVar.flags |= 1;
                h3c h3cVar = this.I;
                if (h3cVar != null) {
                    f2cVar.sticker = h3cVar;
                } else {
                    gj7 messagesController = getMessagesController();
                    TLRPC.Document document2 = this.y;
                    messagesController.getClass();
                    if (document2 != null) {
                        i3cVar = new i3c((byte) 0);
                        i3cVar.id = document2.id;
                        i3cVar.access_hash = document2.access_hash;
                        byte[] bArr = document2.file_reference;
                        i3cVar.file_reference = bArr;
                        if (bArr == null) {
                            i3cVar.file_reference = new byte[0];
                        }
                    }
                    f2cVar.sticker = i3cVar;
                }
            }
            if (c2 != null) {
                c2.flags2 |= 16;
                ?? tLObject2 = new TLObject();
                c2.business_intro = tLObject2;
                f2c f2cVar2 = tLMethod.intro;
                tLObject2.title = f2cVar2.title;
                tLObject2.description = f2cVar2.description;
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
        getMessagesStorage().q2(c2, false);
    }

    public final void t0() {
        TLRPC.Document document;
        long j;
        boolean z;
        o4f o4fVar;
        if (this.N) {
            return;
        }
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        yrb yrbVar = c2.business_intro;
        v51 v51Var = this.s;
        if (yrbVar != null) {
            String str = yrbVar.title;
            this.K = str;
            v51Var.setText(str);
            v51 v51Var2 = this.w;
            String str2 = c2.business_intro.description;
            this.L = str2;
            v51Var2.setText(str2);
            document = c2.business_intro.sticker;
            this.y = document;
        } else {
            this.K = "";
            v51Var.setText("");
            v51 v51Var3 = this.w;
            this.L = "";
            v51Var3.setText("");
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
        s51 s51Var = this.n;
        if (s51Var != null) {
            s51Var.c(this.s.getText().toString(), this.w.getText().toString());
            s51 s51Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                sy6 e0 = sy6.e0(this.currentAccount);
                TLRPC.Document document3 = e0.C0;
                e0.q1();
                document2 = document3;
            }
            s51Var2.setSticker(document2);
        }
        if (this.x) {
            q51 q51Var = this.e;
            nm.r(q51Var);
            nm.i3(q51Var, 5000L);
        }
        xa xaVar = this.a;
        if (xaVar != null && (o4fVar = xaVar.j3) != null) {
            o4fVar.O(true);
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
        s51 s51Var = this.n;
        if (s51Var != null && s51Var.isAttachedToWindow() && this.x) {
            s51 s51Var2 = this.n;
            sy6 e0 = sy6.e0(this.currentAccount);
            TLRPC.Document document = e0.C0;
            e0.q1();
            q51 q51Var = new q51(this, (byte) 2);
            if (document == null) {
                s51Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = s51Var2.J;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            s51Var2.n.getImageReceiver().k1 = new qb2(s51Var2, q51Var);
            lob f = at3.f(document, aje.Wc, 1.0f, null);
            if (f != null) {
                s51Var2.n.q(yt5.b(document), sb2.a(document), f, document);
            } else {
                s51Var2.n.i(yt5.b(document), sb2.a(document), yt5.c(og4.y(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            s51Var2.n.setOnClickListener(new gd1(s51Var2, document, (byte) 18));
        }
    }
}
